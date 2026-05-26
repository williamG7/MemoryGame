package org.example.project.data.mapper

import org.example.project.data.model.DragonBallCharacter
import org.example.project.domain.model.Carta

fun DragonBallCharacter.toDomain(): Carta {
    return Carta(
        boardId = "", // Se asigna en ObtenerCartasUseCase al crear las parejas
        id = "DB_${this.id}",
        imageUrl = this.image,
        name = this.name
    )
}