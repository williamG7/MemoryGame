package org.example.project.data.mapper

import org.example.project.data.model.PokemonItem
import org.example.project.domain.model.Carta

fun PokemonItem.toDomain(): Carta {
    val pokemonId = this.url.trimEnd('/').substringAfterLast('/')
    val imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$pokemonId.png"

    return Carta(
        boardId = "", // Se asigna en ObtenerCartasUseCase al crear las parejas
        id = "PK_$pokemonId",
        imageUrl = imageUrl,
        name = this.name
    )
}