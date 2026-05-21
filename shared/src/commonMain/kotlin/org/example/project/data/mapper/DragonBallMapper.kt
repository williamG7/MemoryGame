package org.example.project.data.mapper

import org.example.project.data.model.DragonBallCharacter
import org.example.project.domain.model.Carta

fun DragonBallCharacter.toDomain(): Carta {
    return Carta(
        id = "DB_${this.id}",
        imageUrl = this.image,
        name = this.name
    )
}