package org.example.project.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import memorygame.shared.generated.resources.Res
import memorygame.shared.generated.resources.dragonBallFondo
import memorygame.shared.generated.resources.pokemonFondo
import memorygame.shared.generated.resources.rickyMortyFondo
import org.example.project.domain.model.Carta
import org.example.project.viewModel.GameViewModel
import org.jetbrains.compose.resources.painterResource

private const val SPACING = 8
private val Blue         = Color(0xFF1D4ED8)
private val BlueDark     = Color(0xFF1A3FA0)
private val BlueSoft     = Color(0xFF3B82F6)
private val BlueLight    = Color(0xFFEFF6FF)
private val Black        = Color(0xFF0F172A)
private val Gray         = Color(0xFF64748B)
private val Border       = Color(0xFFCBD5E1)
private val White        = Color.White
private val Green        = Color(0xFF16A34A)
private val GreenBg      = Color(0xFFDCFCE7)
private val ColorFacil   = Color(0xFF16A34A)
private val ColorNormal  = Color(0xFFD97706)
private val ColorDificil = Color(0xFFDC2626)

@Composable
fun GameScreen(
    dificultad: String,
    tematica: String,
    navigateToResult: (puntuacion: Int, tiempoRestante: Int) -> Unit
) {
    val vm: GameViewModel = viewModel { GameViewModel(dificultad, tematica) }

    LaunchedEffect(Unit) {
        if (vm.juegoTerminado) vm.reiniciar()
        snapshotFlow { vm.juegoTerminado }.filter { it }.first()
        navigateToResult(vm.calcularPuntuacion(), vm.tiempoRestante)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlueLight)
    ) {
        // Header con gradiente
        val colorDif = when (dificultad) {
            "Normal"  -> ColorNormal
            "Dificil" -> ColorDificil
            else      -> ColorFacil
        }
        val progreso = (vm.tiempoRestante.toFloat() / vm.tiempoInicial.toFloat()).coerceIn(0f, 1f)
        val colorBarra = when {
            progreso > 0.5f  -> Color(0xFF4ADE80)
            progreso > 0.25f -> Color(0xFFFBBF24)
            else             -> Color(0xFFF87171)
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(BlueDark, Blue)))
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                // Fila superior: temática | badge dificultad + contador
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = tematica,
                        color = White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .background(colorDif.copy(alpha = 0.2f), RoundedCornerShape(20.dp))
                                .border(1.dp, colorDif.copy(alpha = 0.7f), RoundedCornerShape(20.dp))
                                .padding(horizontal = 10.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = dificultad,
                                color = colorDif,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "${vm.parejasEncontradas} / ${vm.numParejas}",
                            color = White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                }
                // Fila inferior: barra de tiempo + segundos
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    LinearProgressIndicator(
                        progress = { progreso },
                        modifier = Modifier
                            .weight(1f)
                            .height(6.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = colorBarra,
                        trackColor = White.copy(alpha = 0.2f),
                        strokeCap = StrokeCap.Round
                    )
                    Text(
                        text = "${vm.tiempoRestante}s",
                        color = colorBarra,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        modifier = Modifier.widthIn(min = 32.dp)
                    )
                }
            }
        }

        if (vm.isLoading) {
            Box(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    CircularProgressIndicator(color = Blue, strokeWidth = 3.dp)
                    Text("Cargando cartas...", color = Gray, fontSize = 13.sp)
                }
            }
            return@Column
        }

        // Grid — columnas dinámicas para mantener ~4 filas en cualquier dificultad
        val cols    = when (dificultad) { "Dificil" -> 7; else -> 4 }
        val rows    = (vm.numParejas * 2) / cols
        val spacing = SPACING.dp

        // weight(1f) garantiza maxHeight acotado en web (Column da altura infinita con fillMaxSize)
        BoxWithConstraints(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 4.dp)
        ) {
            val cardWidth   = (maxWidth  - spacing * (cols - 1)) / cols
            val heightBased = (maxHeight - spacing * (rows - 1)) / rows
            val cardHeight  = minOf(heightBased, cardWidth * 1.4f)
            val gridHeight  = cardHeight * rows + spacing * (rows - 1)

            LazyVerticalGrid(
                columns = GridCells.Fixed(cols),
                modifier = Modifier.fillMaxWidth().height(gridHeight),
                verticalArrangement = Arrangement.spacedBy(spacing),
                horizontalArrangement = Arrangement.spacedBy(spacing),
                userScrollEnabled = false
            ) {
                items(vm.cartas, key = { it.boardId }) { carta ->
                    CartaItem(
                        carta = carta,
                        tematica = tematica,
                        cardWidth = cardWidth,
                        cardHeight = cardHeight,
                        onClick = { vm.voltearCarta(carta.boardId) }
                    )
                }
            }
        }
    }
}

@Composable
private fun CartaItem(
    carta: Carta,
    tematica: String,
    cardWidth: Dp,
    cardHeight: Dp,
    onClick: () -> Unit
) {
    val rotacion by animateFloatAsState(
        targetValue = if (carta.isFaceUp || carta.isMatched) 180f else 0f,
        animationSpec = tween(durationMillis = 400),
        label = "flip"
    )
    val mostrarFrente = rotacion > 90f

    Box(
        modifier = Modifier
            .size(cardWidth, cardHeight)
            .graphicsLayer {
                rotationY = rotacion
                cameraDistance = 12f * density
            }
            .clickable(enabled = !carta.isFaceUp && !carta.isMatched) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        if (mostrarFrente) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { rotationY = 180f }
                    .border(
                        width = if (carta.isMatched) 2.dp else 1.dp,
                        color = if (carta.isMatched) Green else Border,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .background(
                        if (carta.isMatched) GreenBg else White,
                        RoundedCornerShape(8.dp)
                    )
            ) {
                AsyncImage(
                    model = carta.imageUrl,
                    contentDescription = carta.name,
                    modifier = Modifier.fillMaxSize().padding(4.dp),
                    contentScale = ContentScale.Fit
                )
                if (carta.isMatched) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopEnd) {
                        Text(
                            "+",
                            color = Green,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(3.dp)
                        )
                    }
                }
            }
        } else {
            val fondoReverso = when (tematica) {
                "DragonBall"   -> Res.drawable.dragonBallFondo
                "RickAndMorty" -> Res.drawable.rickyMortyFondo
                else           -> Res.drawable.pokemonFondo
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .border(1.dp, BlueSoft.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                    .clip(RoundedCornerShape(8.dp))
            ) {
                Image(
                    painter = painterResource(fondoReverso),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}
