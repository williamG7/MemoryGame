package org.example.project.data.model

import kotlinx.serialization.Serializable

@Serializable
data class DragonBallResponse(
    val items: List<DragonBallCharacter>
)

@Serializable
data class DragonBallCharacter(
    val id: Int,
    val name: String,
    val image: String
)