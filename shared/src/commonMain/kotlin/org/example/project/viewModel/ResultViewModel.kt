package org.example.project.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import org.example.project.data.model.RankingEntity
import org.example.project.data.repository.RankingRepositoryImpl
import org.example.project.domain.usecase.GuardarPuntuacionUseCase
import org.example.project.domain.usecase.ObtenerRankingUseCase

class ResultViewModel(
    private val username: String,
    private val puntuacion: Int,
    private val dificultad: String,
    private val tematica: String,
    private val tiempoRestante: Int
) : ViewModel() {

    private val repository = RankingRepositoryImpl()
    private val guardarPuntuacion = GuardarPuntuacionUseCase(repository)
    private val obtenerRanking = ObtenerRankingUseCase(repository)

    var tabSeleccionado by mutableStateOf(
        when (dificultad) { "Normal" -> 1; "Dificil" -> 2; else -> 0 }
    )
        private set

    var rankingFacil by mutableStateOf<List<RankingEntity>>(emptyList())
        private set

    var rankingNormal by mutableStateOf<List<RankingEntity>>(emptyList())
        private set

    var rankingDificil by mutableStateOf<List<RankingEntity>>(emptyList())
        private set

    var cargando by mutableStateOf(true)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    init {
        guardarYCargar()
    }

    fun seleccionarTab(index: Int) {
        tabSeleccionado = index
    }

    private fun guardarYCargar() {
        viewModelScope.launch {
            cargando = true
            error = null
            try {
                guardarPuntuacion(username, puntuacion, dificultad, tematica, tiempoRestante)
            } catch (e: Exception) {
                println("Error al guardar puntuación: ${e.message}")
                // Continuamos para mostrar el ranking aunque no se haya podido guardar
            }
            try {
                val facil = async { obtenerRanking("Facil") }
                val normal = async { obtenerRanking("Normal") }
                val dificil = async { obtenerRanking("Dificil") }
                rankingFacil = facil.await()
                rankingNormal = normal.await()
                rankingDificil = dificil.await()
            } catch (e: Exception) {
                error = "Error al cargar el ranking: ${e.message}"
            } finally {
                cargando = false
            }
        }
    }
}
