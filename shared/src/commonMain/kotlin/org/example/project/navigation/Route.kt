package org.example.project.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Route : NavKey {
    @Serializable
    data object Home : Route()

    @Serializable
    data object Game : Route()

    @Serializable
    data class Result(
        val puntuacion: Int,
        val tiempoRestante: Int
    ) : Route()
}
