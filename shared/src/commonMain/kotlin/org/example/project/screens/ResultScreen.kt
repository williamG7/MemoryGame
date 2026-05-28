package org.example.project.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.example.project.data.model.RankingEntity
import org.example.project.viewModel.ResultViewModel

private val Blue      = Color(0xFF1D4ED8)
private val BlueDark  = Color(0xFF1A3FA0)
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
    val vm: ResultViewModel = viewModel(
        key = "${username}_${puntuacion}_${dificultad}_${tematica}_${tiempoRestante}"
    ) {
        ResultViewModel(username, puntuacion, dificultad, tematica, tiempoRestante)
    }
    val tabs       = listOf("Fácil", "Normal", "Difícil")
    val coloresTab = listOf(ColorFacil, ColorNormal, ColorDificil)
    val colorDif   = when (dificultad) {
        "Facil"  -> ColorFacil
        "Normal" -> ColorNormal
        else     -> ColorDificil
    }

    Box(
        modifier = Modifier.fillMaxSize().background(BgPage),
        contentAlignment = Alignment.TopCenter
    ) {
    Column(
        modifier = Modifier
            .widthIn(max = 700.dp)
            .fillMaxSize()
    ) {
        // Barra superior con gradiente
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(BlueDark, Blue)))
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { navigateBack() }
                    .background(White.copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                    .padding(horizontal = 10.dp, vertical = 5.dp)
            ) {
                Text("Volver al inicio", color = White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
            Text(
                text = "Rankings",
                color = White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        // Tarjeta "Tu Partida" compacta
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .background(White, RoundedCornerShape(14.dp))
                .border(1.dp, colorDif.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(BlueLight, CircleShape)
                        .border(2.dp, BlueSoft, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = username.take(1).uppercase(),
                        color = Blue,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(text = username, color = Black, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        DifficultyCapsule(dificultad, colorDif)
                        Text("·", color = Gray, fontSize = 11.sp)
                        Text(text = tematica, color = Gray, fontSize = 11.sp)
                    }
                }
            }
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = "$puntuacion pts",
                    color = colorDif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
                Text(text = "${tiempoRestante}s restantes", color = Gray, fontSize = 11.sp)
            }
        }

        // Tabs tipo píldora
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tabs.forEachIndexed { index, titulo ->
                val sel = vm.tabSeleccionado == index
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(
                            if (sel) coloresTab[index] else Color.Transparent,
                            RoundedCornerShape(20.dp)
                        )
                        .border(
                            width = 1.dp,
                            color = coloresTab[index],
                            shape = RoundedCornerShape(20.dp)
                        )
                        .clickable { vm.seleccionarTab(index) }
                        .padding(vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = titulo,
                        color = if (sel) White else coloresTab[index],
                        fontWeight = if (sel) FontWeight.Bold else FontWeight.SemiBold,
                        fontSize = 13.sp
                    )
                }
            }
        }

        // Lista de ranking
        when {
            vm.cargando -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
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
    } // Box centrador
}

@Composable
private fun DifficultyCapsule(dificultad: String, color: Color) {
    Box(
        modifier = Modifier
            .background(color.copy(alpha = 0.1f), RoundedCornerShape(20.dp))
            .border(1.dp, color.copy(alpha = 0.4f), RoundedCornerShape(20.dp))
            .padding(horizontal = 7.dp, vertical = 2.dp)
    ) {
        Text(text = dificultad, color = color, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun RankingLista(lista: List<RankingEntity>, colorAccent: Color, username: String) {
    if (lista.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Sin puntuaciones aún", color = Gray, fontSize = 15.sp)
                Text("Sé el primero en jugar", color = Border, fontSize = 12.sp)
            }
        }
        return
    }
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp)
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
    val bgColor = when {
        esTuEntrada -> BlueLight
        posicion == 1 -> Color(0xFFFFFBEB)
        posicion == 2 -> Color(0xFFF8FAFC)
        posicion == 3 -> Color(0xFFFFF7ED)
        else -> White
    }
    val borderColor = when {
        esTuEntrada -> BlueSoft
        posicion <= 3 -> posicionColor.copy(alpha = 0.35f)
        else -> Border
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(bgColor, RoundedCornerShape(12.dp))
            .border(
                width = if (esTuEntrada || posicion <= 3) 1.5.dp else 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Posición
        Box(
            modifier = Modifier
                .size(if (posicion <= 3) 34.dp else 28.dp)
                .background(posicionColor.copy(alpha = 0.15f), CircleShape)
                .border(1.5.dp, posicionColor.copy(alpha = 0.6f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "$posicion",
                color = posicionColor,
                fontSize = if (posicion <= 3) 13.sp else 11.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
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
            Text(
                text = "${entry.puntuacion} pts",
                color = colorAccent,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
            Text(text = "${entry.tiempoRestante}s", color = Gray, fontSize = 10.sp)
        }
    }
}
