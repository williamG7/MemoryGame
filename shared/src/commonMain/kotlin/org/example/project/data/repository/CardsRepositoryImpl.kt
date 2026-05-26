package org.example.project.data.repository

import io.ktor.client.call.body
import io.ktor.client.request.get
import org.example.project.data.mapper.toDomain
import org.example.project.data.model.DragonBallResponse
import org.example.project.data.model.PokemonResponse
import org.example.project.data.model.RickAndMortyResponse
import org.example.project.data.network.myHttpClient
import org.example.project.domain.model.Carta
import org.example.project.domain.repository.CardsRepository

class CardsRepositoryImpl : CardsRepository {

    override suspend fun getCardsByTematica(tematica: String, limit: Int): List<Carta> =
        when (tematica) {
            "Pokemon"      -> getPokemonCards(limit)
            "DragonBall"   -> getDragonBallCards(limit)
            "RickAndMorty" -> getRickAndMortyCards(limit)
            else           -> emptyList()
        }

    private suspend fun getRickAndMortyCards(limit: Int): List<Carta> {
        return try {
            val response: RickAndMortyResponse =
                myHttpClient.get("https://rickandmortyapi.com/api/character").body()
            response.results.take(limit).map { it.toDomain() }
        } catch (e: Exception) {
            emptyList()
        }
    }

    private suspend fun getDragonBallCards(limit: Int): List<Carta> {
        return try {
            val response: DragonBallResponse =
                myHttpClient.get("https://dragonball-api.com/api/characters?limit=$limit").body()
            response.items.map { it.toDomain() }
        } catch (e: Exception) {
            emptyList()
        }
    }

    private suspend fun getPokemonCards(limit: Int): List<Carta> {
        return try {
            val response: PokemonResponse =
                myHttpClient.get("https://pokeapi.co/api/v2/pokemon?limit=$limit").body()
            response.results.map { it.toDomain() }
        } catch (e: Exception) {
            emptyList()
        }
    }
}
