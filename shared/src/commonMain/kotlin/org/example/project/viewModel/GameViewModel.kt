package org.example.project.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.example.project.data.repository.CardsRepositoryImpl
import org.example.project.domain.model.Carta
import org.example.project.domain.usecase.ObtenerCartasUseCase

class GameViewModel(
    private val dificultad: String,
    private val tematica: String
) : ViewModel() {

    private val obtenerCartas = ObtenerCartasUseCase(CardsRepositoryImpl())

    val numParejas: Int = when (dificultad) {
        "Normal"  -> 10
        "Dificil" -> 14
        else      -> 8
    }

    val tiempoInicial: Int = when (dificultad) {
        "Normal"  -> 45
        "Dificil" -> 30
        else      -> 60
    }

    var cartas by mutableStateOf<List<Carta>>(emptyList())
        private set

    var tiempoRestante by mutableStateOf(tiempoInicial)
        private set

    var parejasEncontradas by mutableStateOf(0)
        private set

    var juegoTerminado by mutableStateOf(false)
        private set

    var isLoading by mutableStateOf(true)
        private set

    private val cartasVolteadasIds = mutableListOf<String>()
    private var bloquearFlip = false
    private var timerJob: Job? = null

    init {
        viewModelScope.launch { cargarCartas() }
    }

    fun reiniciar() {
        timerJob?.cancel()
        cartasVolteadasIds.clear()
        bloquearFlip = false
        cartas = emptyList()
        tiempoRestante = tiempoInicial
        parejasEncontradas = 0
        juegoTerminado = false
        isLoading = true
        viewModelScope.launch { cargarCartas() }
    }

    private suspend fun cargarCartas() {
        isLoading = true
        try {
            cartas = obtenerCartas(tematica, numParejas)
        } finally {
            isLoading = false
            iniciarTimer()
        }
    }

    private fun iniciarTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (tiempoRestante > 0 && !juegoTerminado) {
                delay(1000L)
                tiempoRestante--
            }
            if (!juegoTerminado) {
                juegoTerminado = true
            }
        }
    }

    fun voltearCarta(boardId: String) {
        if (bloquearFlip || cartasVolteadasIds.size >= 2) return
        val carta = cartas.find { it.boardId == boardId } ?: return
        if (carta.isFaceUp || carta.isMatched) return

        cartas = cartas.map { if (it.boardId == boardId) it.copy(isFaceUp = true) else it }
        cartasVolteadasIds.add(boardId)

        if (cartasVolteadasIds.size == 2) comprobarPareja()
    }

    private fun comprobarPareja() {
        bloquearFlip = true
        val id1 = cartasVolteadasIds[0]
        val id2 = cartasVolteadasIds[1]
        val carta1 = cartas.find { it.boardId == id1 }!!
        val carta2 = cartas.find { it.boardId == id2 }!!

        if (carta1.id == carta2.id) {
            cartas = cartas.map {
                if (it.boardId == id1 || it.boardId == id2)
                    it.copy(isMatched = true, isFaceUp = true)
                else it
            }
            parejasEncontradas++
            cartasVolteadasIds.clear()
            bloquearFlip = false
            if (parejasEncontradas == numParejas) {
                juegoTerminado = true
                timerJob?.cancel()
            }
        } else {
            viewModelScope.launch {
                delay(900L)
                cartas = cartas.map {
                    if (it.boardId == id1 || it.boardId == id2)
                        it.copy(isFaceUp = false)
                    else it
                }
                cartasVolteadasIds.clear()
                bloquearFlip = false
            }
        }
    }

    fun calcularPuntuacion(): Int {
        val mult = when (dificultad) {
            "Normal"  -> 2
            "Dificil" -> 3
            else      -> 1
        }
        return (parejasEncontradas * 100 + tiempoRestante * 10) * mult
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
