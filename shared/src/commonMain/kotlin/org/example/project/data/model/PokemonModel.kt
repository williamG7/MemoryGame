package org.example.project.data.model

import kotlinx.serialization.Serializable

@Serializable
data class PokemonResponse(
    val results: List<PokemonItem>
)

@Serializable
data class PokemonItem(
    val name: String,
    val url: String
)