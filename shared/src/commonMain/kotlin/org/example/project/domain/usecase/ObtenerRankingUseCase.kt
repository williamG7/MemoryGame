package org.example.project.domain.usecase

import org.example.project.data.model.RankingEntity
import org.example.project.domain.repository.RankingRepository

// Obtiene el top 10 de jugadores de Supabase filtrado por dificultad.
// dificultad: "Facil" | "Normal" | "Dificil"
class ObtenerRankingUseCase(
    private val repository: RankingRepository
) {
    suspend operator fun invoke(dificultad: String): List<RankingEntity> {
        return repository.obtenerTopPorDificultad(dificultad)
    }
}
