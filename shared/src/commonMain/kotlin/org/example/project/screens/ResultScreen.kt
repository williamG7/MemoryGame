package org.example.project.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.example.project.data.model.RankingEntity
import org.example.project.viewModel.ResultViewModel

private val Blue      = Color(0xFF1D4ED8)
private val BlueSoft  = Color(0xFF3B82F6)
private val BlueLight = Color(0xFFEFF6FF)
private val Black     = Color(0xFF0F172A)
private val Gray      = Color(0xFF64748B)
private val Border    = Color(0xFFCBD5E1)
private val White     = Color.White
private val BgPage    = Color(0xFFF0F4FF)

private val ColorFacil   = Color(0xFF16A34A)
private val ColorNormal  = Color(0xFFD97706)
private val ColorDificil = Color(0xFFDC2626)
private val ColorOro     = Color(0xFFF59E0B)
private val ColorPlata   = Color(0xFF94A3B8)
private val ColorBronce  = Color(0xFFB45309)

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
    val tabs        = listOf("Fácil", "Normal", "Difícil")
    val coloresTab  = listOf(ColorFacil, ColorNormal, ColorDificil)
    val colorDif    = when (dificultad) {
        "Facil"  -> ColorFacil
        "Normal" -> ColorNormal
        else     -> ColorDificil
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgPage)
    ) {
        // Barra azul superior
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Blue)
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { navigateBack() }
                    .background(White.copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                    .padding(horizontal = 10.dp, vertical = 5.dp)
            ) {
                Text("← Inicio", color = White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            }
            Text(
                text = "Rankings",
                color = White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        // Tarjeta tu partida
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp)
                .background(White, RoundedCornerShape(16.dp))
                .border(1.dp, Border, RoundedCornerShape(16.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "TU PARTIDA",
                color = Gray,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    // Avatar inicial
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(BlueLight, CircleShape)
                            .border(2.dp, BlueSoft, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = username.take(1).uppercase(),
                            color = Blue,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(text = username, color = Black, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                            DifficultyCapsule(dificultad, colorDif)
                            Text("·", color = Gray, fontSize = 12.sp)
                            Text(text = tematica, color = Gray, fontSize = 12.sp)
                        }
                    }
                }
                Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "$puntuacion pts",
                        color = colorDif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                    Text(text = "${tiempoRestante}s restantes", color = Gray, fontSize = 11.sp)
                }
            }
        }

        // Tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(White)
                .padding(horizontal = 16.dp),
        ) {
            tabs.forEachIndexed { index, titulo ->
                val sel = vm.tabSeleccionado == index
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { vm.seleccionarTab(index) }
                        .padding(vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = titulo,
                        color = if (sel) coloresTab[index] else Gray,
                        fontWeight = if (sel) FontWeight.Bold else FontWeight.Normal,
                        fontSize = 13.sp
                    )
                    if (sel) {
                        Box(
                            modifier = Modifier
                                .width(28.dp)
                                .height(3.dp)
                                .background(coloresTab[index], RoundedCornerShape(2.dp))
                        )
                    } else {
                        Spacer(Modifier.height(3.dp))
                    }
                }
            }
        }
        HorizontalDivider(color = Border)

        // Lista ranking
        when {
            vm.cargando -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        CircularProgressIndicator(color = Blue, strokeWidth = 3.dp)
                        Text("Cargando ranking...", color = Gray, fontSize = 13.sp)
                    }
                }
            }
            vm.error != null -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = vm.error!!, color = ColorDificil, fontSize = 15.sp)
                }
            }
            else -> {
                val lista = when (vm.tabSeleccionado) {
                    0    -> vm.rankingFacil
                    1    -> vm.rankingNormal
                    else -> vm.rankingDificil
                }
                RankingLista(
                    lista = lista,
                    colorAccent = coloresTab[vm.tabSeleccionado],
                    username = username
                )
            }
        }
    }
}

@Composable
private fun DifficultyCapsule(dificultad: String, color: Color) {
    Box(
        modifier = Modifier
            .background(color.copy(alpha = 0.1f), RoundedCornerShape(20.dp))
            .border(1.dp, color.copy(alpha = 0.4f), RoundedCornerShape(20.dp))
            .padding(horizontal = 8.dp, vertical = 2.dp)
    ) {
        Text(text = dificultad, color = color, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun RankingLista(lista: List<RankingEntity>, colorAccent: Color, username: String) {
    if (lista.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Sin puntuaciones aún", color = Gray, fontSize = 15.sp)
            }
        }
        return
    }
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(lista) { index, entry ->
            RankingItem(
                posicion = index + 1,
                entry = entry,
                colorAccent = colorAccent,
                esTuEntrada = entry.username.equals(username, ignoreCase = true)
            )
        }
    }
}

@Composable
private fun RankingItem(posicion: Int, entry: RankingEntity, colorAccent: Color, esTuEntrada: Boolean) {
    val posicionColor = when (posicion) {
        1    -> ColorOro
        2    -> ColorPlata
        3    -> ColorBronce
        else -> Gray
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (esTuEntrada) BlueLight else White,
                RoundedCornerShape(12.dp)
            )
            .border(
                width = if (esTuEntrada) 1.5.dp else 1.dp,
                color = if (esTuEntrada) BlueSoft else Border,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Posición
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(posicionColor.copy(alpha = 0.15f), CircleShape)
                .border(1.5.dp, posicionColor.copy(alpha = 0.6f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "$posicion",
                color = posicionColor,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = entry.username,
                    color = Black,
                    fontWeight = if (esTuEntrada) FontWeight.Bold else FontWeight.SemiBold,
                    fontSize = 14.sp
                )
                if (esTuEntrada) {
                    Box(
                        modifier = Modifier
                            .background(Blue, RoundedCornerShape(4.dp))
                            .padding(horizontal = 5.dp, vertical = 1.dp)
                    ) {
                        Text("tú", color = White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Text(text = entry.tematica, color = Gray, fontSize = 11.sp)
        }

        Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(text = "${entry.puntuacion} pts", color = colorAccent, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(text = "${entry.tiempoRestante}s", color = Gray, fontSize = 11.sp)
        }
    }
}
