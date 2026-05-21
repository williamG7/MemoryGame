package org.example.project.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import org.example.project.domain.model.Carta

class GameViewModel: ViewModel() {

    var cartas by mutableStateOf<List<Carta>>(emptyList())
        private set

    var cartasVolteadas by mutableStateOf<List<Carta>>(emptyList())
        private set

    var parejasEncontradas by mutableStateOf(0)
        private set

    var tiempoRestante by mutableStateOf(60)
        private set

    var juegoTerminado by mutableStateOf(false)
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun tiempoInical(dificultad: String) {
        tiempoRestante = when(dificultad) {
            "Facil" -> 60
            "Normal" -> 45
            "Dificil" -> 30
            else -> 60

        }
    }

}