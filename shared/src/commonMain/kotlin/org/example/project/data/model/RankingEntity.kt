package org.example.project.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RankingEntity(
    val username: String,
    val puntuacion: Int,
    val dificultad: String,
    val tematica: String,
    @SerialName("tiempo_restante")
    val tiempoRestante: Int,
    @SerialName("created_at")
    val createdAt: String? = null
)
