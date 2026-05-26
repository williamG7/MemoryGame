package org.example.project.data.mapper

import org.example.project.data.model.RickAndMortyCharacter
import org.example.project.domain.model.Carta


fun RickAndMortyCharacter.toDomain(): Carta {
    return Carta(
        boardId = "", // Se asigna en ObtenerCartasUseCase al crear las parejas
        id = "RM_${this.id}",
        imageUrl = this.image,
        name = this.name
    )
}