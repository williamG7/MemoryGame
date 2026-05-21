package org.example.project.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Route : NavKey {
    @Serializable
    data object Home : Route()
    @Serializable
    data class Game(val dificultad: String, val tematica: String) : Route()
    @Serializable
    data class Result(val username: String) : Route()
}
