package org.example.project.domain.usecase

import org.example.project.domain.model.Carta
import org.example.project.domain.repository.CardsRepository

// Obtiene las cartas de la API, crea las parejas y las baraja.
// tematica: "Pokemon" | "DragonBall" | "RickAndMorty"
// numParejas: Fácil=8, Normal=10, Difícil=14
class ObtenerCartasUseCase(
    private val repository: CardsRepository
) {
    suspend operator fun invoke(tematica: String, numParejas: Int): List<Carta> {
        val cartasUnicas = repository.getCardsByTematica(tematica, numParejas)

        // Duplicar cada carta para crear las parejas y asignar boardId único
        val cartasConParejas = cartasUnicas.flatMap { carta ->
            listOf(
                carta.copy(boardId = "${carta.id}_A"),
                carta.copy(boardId = "${carta.id}_B")
            )
        }

        return cartasConParejas.shuffled()
    }
}
