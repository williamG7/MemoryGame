package org.example.project.data.model

import kotlinx.serialization.Serializable

@Serializable
data class RickAndMortyResponse(
    val results: List<RickAndMortyCharacter>
)

@Serializable
data class RickAndMortyCharacter(
    val id: Int,
    val name: String,
    val image: String
)