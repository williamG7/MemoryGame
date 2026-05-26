package org.example.project.domain.usecase

import org.example.project.data.model.RankingEntity
import org.example.project.domain.repository.RankingRepository

// Guarda la puntuación del jugador en Supabase al terminar la partida.
// La puntuación se calcula como: tiempoRestante * multiplicador * 10
// El ViewModel es responsable de calcularla antes de llamar a este use case.
class GuardarPuntuacionUseCase(
    private val repository: RankingRepository
) {
    suspend operator fun invoke(
        username: String,
        puntuacion: Int,
        dificultad: String,
        tematica: String,
        tiempoRestante: Int
    ) {
        val ranking = RankingEntity(
            username = username,
            puntuacion = puntuacion,
            dificultad = dificultad,
            tematica = tematica,
            tiempoRestante = tiempoRestante
        )
        repository.guardarPuntuacion(ranking)
    }
}
