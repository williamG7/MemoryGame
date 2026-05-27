package org.example.project.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.example.project.data.model.RankingEntity
import org.example.project.viewModel.ResultViewModel

private val colorFacil = Color(0xFF4CAF50)
private val colorNormal = Color(0xFFFF9800)
private val colorDificil = Color(0xFFF44336)
private val colorOro = Color(0xFFFFD700)
private val colorPlata = Color(0xFFB0B0B0)
private val colorBronce = Color(0xFFCD7F32)

@Composable
fun ResultScreen(
    username: String,
    puntuacion: Int,
    dificultad: String,
    tematica: String,
    tiempoRestante: Int,
    navigateBack: () -> Unit
) {
    val vm: ResultViewModel = viewModel {
        ResultViewModel(username, puntuacion, dificultad, tematica, tiempoRestante)
    }
    val tabs = listOf("Facil", "Normal", "Dificil")
    val coloresTab = listOf(colorFacil, colorNormal, colorDificil)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        // Header con resultado del jugador
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Black)
                .padding(vertical = 16.dp, horizontal = 16.dp)
        ) {
            TextButton(
                onClick = navigateBack,
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Text("< Volver", color = Color.White, fontWeight = FontWeight.SemiBold)
            }
            Text(
                text = "Rankings",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        // Tarjeta con resultado de la partida actual
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Tu partida",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(Modifier.padding(top = 4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = username,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = "$tematica  •  $dificultad",
                            color = Color.Gray,
                            fontSize = 13.sp
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "$puntuacion pts",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = when (dificultad) {
                                "Facil" -> colorFacil
                                "Normal" -> colorNormal
                                else -> colorDificil
                            }
                        )
                        Text(
                            text = "${tiempoRestante}s restantes",
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        // Tabs de dificultad
        TabRow(
            selectedTabIndex = vm.tabSeleccionado,
            containerColor = Color.Black,
            contentColor = Color.White
        ) {
            tabs.forEachIndexed { index, titulo ->
                Tab(
                    selected = vm.tabSeleccionado == index,
                    onClick = { vm.seleccionarTab(index) },
                    text = {
                        Text(
                            text = titulo,
                            fontWeight = if (vm.tabSeleccionado == index) FontWeight.Bold else FontWeight.Normal,
                            color = if (vm.tabSeleccionado == index) coloresTab[index] else Color.Gray
                        )
                    }
                )
            }
        }

        // Contenido del ranking
        when {
            vm.cargando -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            vm.error != null -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = vm.error!!, color = Color.Red, fontSize = 16.sp)
                }
            }
            else -> {
                val lista = when (vm.tabSeleccionado) {
                    0 -> vm.rankingFacil
                    1 -> vm.rankingNormal
                    else -> vm.rankingDificil
                }
                RankingLista(lista = lista, colorAccent = coloresTab[vm.tabSeleccionado])
            }
        }
    }
}

@Composable
private fun RankingLista(lista: List<RankingEntity>, colorAccent: Color) {
    if (lista.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = "Sin puntuaciones aun", color = Color.Gray, fontSize = 16.sp)
        }
        return
    }
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(lista) { index, entry ->
            RankingItem(posicion = index + 1, entry = entry, colorAccent = colorAccent)
        }
    }
}

@Composable
private fun RankingItem(posicion: Int, entry: RankingEntity, colorAccent: Color) {
    val colorPosicion = when (posicion) {
        1 -> colorOro
        2 -> colorPlata
        3 -> colorBronce
        else -> Color.Gray
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(40.dp)
                    .background(colorPosicion.copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                    .padding(vertical = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "#$posicion",
                    fontWeight = FontWeight.Bold,
                    color = colorPosicion,
                    fontSize = 13.sp
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = entry.username,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Text(
                    text = entry.tematica,
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${entry.puntuacion} pts",
                    fontWeight = FontWeight.Bold,
                    color = colorAccent,
                    fontSize = 15.sp
                )
                Text(
                    text = "${entry.tiempoRestante}s restantes",
                    color = Color.Gray,
                    fontSize = 11.sp
                )
            }
        }
    }
}
