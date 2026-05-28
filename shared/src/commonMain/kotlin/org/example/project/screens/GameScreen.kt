package org.example.project.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.graphics.Color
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

private const val COLS = 4
private const val SPACING = 6

@Composable
fun GameScreen(
    dificultad: String,
    tematica: String,
    username: String,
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
            .background(Color(0xFF1A1A2E))
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Black)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = tematica, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = "${vm.parejasEncontradas} / ${vm.numParejas}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = dificultad, color = Color.Gray, fontSize = 14.sp)
        }

        // Barra de progreso del tiempo
        val progreso = (vm.tiempoRestante.toFloat() / vm.tiempoInicial.toFloat()).coerceIn(0f, 1f)
        val colorBarra = when {
            progreso > 0.5f  -> Color(0xFF4CAF50)
            progreso > 0.25f -> Color(0xFFFF9800)
            else             -> Color(0xFFF44336)
        }

        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Tiempo", color = Color.LightGray, fontSize = 12.sp)
                Text(text = "${vm.tiempoRestante}s", color = colorBarra, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
            Spacer(Modifier.height(4.dp))
            LinearProgressIndicator(
                progress = { progreso },
                modifier = Modifier.fillMaxWidth().height(12.dp),
                color = colorBarra,
                trackColor = Color(0xFF2C2C2C)
            )
        }

        if (vm.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color.White)
            }
            return@Column
        }

        // Grid que ocupa el resto de la pantalla sin scroll
        val rows = (vm.numParejas * 2) / COLS
        val spacing = SPACING.dp

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            val cardWidth  = (maxWidth  - spacing * (COLS - 1)) / COLS
            val cardHeight = (maxHeight - spacing * (rows  - 1)) / rows

            LazyVerticalGrid(
                columns = GridCells.Fixed(COLS),
                modifier = Modifier.fillMaxSize(),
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
                    .background(
                        color = if (carta.isMatched) Color(0xFF1B5E20) else Color(0xFF0D47A1),
                        shape = RoundedCornerShape(8.dp)
                    )
            ) {
                AsyncImage(
                    model = carta.imageUrl,
                    contentDescription = carta.name,
                    modifier = Modifier.fillMaxSize().padding(4.dp),
                    contentScale = ContentScale.Fit
                )
                if (carta.isMatched) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0x5500C853), RoundedCornerShape(8.dp))
                    )
                }
            }
        } else {
            val fondoReverso = when (tematica) {
                "DragonBall"   -> Res.drawable.dragonBallFondo
                "RickAndMorty" -> Res.drawable.rickyMortyFondo
                else           -> Res.drawable.pokemonFondo
            }
            Image(
                painter = painterResource(fondoReverso),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
    }
}
