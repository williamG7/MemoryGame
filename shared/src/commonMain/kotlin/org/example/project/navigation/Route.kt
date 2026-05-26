package org.example.project.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Route : NavKey {
    @Serializable
    data object Home : Route()

    @Serializable
    data class Game(
        val dificultad: String,
        val tematica: String,
        val username: String
    ) : Route()

    @Serializable
    data class Result(
        val username: String,
        val puntuacion: Int,
        val dificultad: String,
        val tematica: String,
        val tiempoRestante: Int
    ) : Route()
}
