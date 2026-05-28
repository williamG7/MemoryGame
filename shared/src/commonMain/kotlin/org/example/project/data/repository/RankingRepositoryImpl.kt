package org.example.project.data.repository

import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Order
import org.example.project.data.model.RankingEntity
import org.example.project.data.network.MySupabaseClient
import org.example.project.domain.repository.RankingRepository

class RankingRepositoryImpl : RankingRepository {

    override suspend fun guardarPuntuacion(ranking: RankingEntity) {
        try {
            val client = MySupabaseClient.instance.client
            val existing = client.postgrest["topUsers"]
                .select {
                    filter {
                        eq("username", ranking.username)
                        eq("dificultad", ranking.dificultad)
                    }
                    limit(1)
                }.decodeList<RankingEntity>()

            when {
                existing.isEmpty() -> {
                    client.postgrest["topUsers"].insert(ranking)
                }
                ranking.puntuacion > existing[0].puntuacion -> {
                    client.postgrest["topUsers"].delete {
                        filter {
                            eq("username", ranking.username)
                            eq("dificultad", ranking.dificultad)
                        }
                    }
                    client.postgrest["topUsers"].insert(ranking)
                }
            }
        } catch (e: Exception) {
            println("Error al guardar puntuación: ${e.message}")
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
