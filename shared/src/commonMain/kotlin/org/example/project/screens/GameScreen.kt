package org.example.project.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GameScreen(
    dificultad: String,
    tematica: String,
    username: String,
    navigateToResult: (puntuacion: Int, tiempoRestante: Int) -> Unit,
    navigateBack: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Game - $tematica ($dificultad)", style = MaterialTheme.typography.headlineMedium)
        Text("Jugador: $username", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(24.dp))
        Button(onClick = { navigateToResult(100, 30) }) { Text("Ir a resultado (test)") }
        Spacer(Modifier.height(8.dp))
        Button(onClick = navigateBack) { Text("Volver") }
    }
}
