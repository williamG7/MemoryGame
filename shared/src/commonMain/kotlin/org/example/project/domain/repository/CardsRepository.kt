package org.example.project.domain.repository

import org.example.project.domain.model.Carta

interface CardsRepository {
    suspend fun getCardsByTematica(tematica: String, limit: Int): List<Carta>
}
