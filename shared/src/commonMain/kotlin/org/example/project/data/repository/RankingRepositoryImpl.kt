package org.example.project.data.repository

import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.example.project.data.model.RankingEntity
import org.example.project.data.network.MySupabaseClient
import org.example.project.domain.repository.RankingRepository

// DTO sin created_at para evitar conflictos con el DEFAULT de Supabase
@Serializable
private data class RankingInsert(
    val username: String,
    val puntuacion: Int,
    val dificultad: String,
    val tematica: String,
    @SerialName("tiempo_restante")
    val tiempoRestante: Int
)

class RankingRepositoryImpl : RankingRepository {

    override suspend fun guardarPuntuacion(ranking: RankingEntity) {
        val client = MySupabaseClient.instance.client

        val existing = client.postgrest["topUsers"]
            .select {
                filter {
                    eq("username", ranking.username)
                    eq("dificultad", ranking.dificultad)
                }
                limit(1)
            }.decodeList<RankingEntity>()

        val insertar = RankingInsert(
            username = ranking.username,
            puntuacion = ranking.puntuacion,
            dificultad = ranking.dificultad,
            tematica = ranking.tematica,
            tiempoRestante = ranking.tiempoRestante
        )

        when {
            existing.isEmpty() -> {
                client.postgrest["topUsers"].insert(insertar)
            }
            ranking.puntuacion > existing[0].puntuacion -> {
                client.postgrest["topUsers"].delete {
                    filter {
                        eq("username", ranking.username)
                        eq("dificultad", ranking.dificultad)
                    }
                }
                client.postgrest["topUsers"].insert(insertar)
            }
            // Si el puntaje nuevo es menor o igual, no se actualiza
        }
    }

    override suspend fun obtenerTopPorDificultad(dificultad: String): List<RankingEntity> {
        return try {
            MySupabaseClient.instance.client.postgrest["topUsers"]
                .select {
                    filter {
                        eq("dificultad", dificultad)
                    }
                    order("puntuacion", order = Order.DESCENDING)
                    order("tiempo_restante", order = Order.DESCENDING)
                    limit(10)
                }.decodeList<RankingEntity>()
        } catch (e: Exception) {
            println("Error al obtener ranking: ${e.message}")
            emptyList()
        }
    }
}
