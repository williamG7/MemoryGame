package org.example.project.data.mapper

import org.example.project.data.model.PokemonItem
import org.example.project.domain.model.Carta

fun PokemonItem.toDomain(): Carta {
    // Extraemos el ID de la URL
    val pokemonId = this.url.trimEnd('/').substringAfterLast('/')
    val imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$pokemonId.png"

    return Carta(
        id = "PK_$pokemonId",
        imageUrl = imageUrl,
        name = this.name
    )
}