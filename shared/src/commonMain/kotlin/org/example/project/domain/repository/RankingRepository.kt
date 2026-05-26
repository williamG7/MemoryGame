package org.example.project.domain.repository

import org.example.project.data.model.RankingEntity

interface RankingRepository {
    suspend fun guardarPuntuacion(ranking: RankingEntity)
    suspend fun obtenerTopPorDificultad(dificultad: String): List<RankingEntity>
}
