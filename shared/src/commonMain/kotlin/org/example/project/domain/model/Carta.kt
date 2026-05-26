package org.example.project.domain.model

data class Carta(
    val boardId: String,    // ID único en el tablero (distingue las 2 copias de cada pareja)
    val id: String,         // ID lógico para verificar pareja (ambas copias comparten el mismo id)
    val imageUrl: String,   // La foto final que pintará Compose
    val name: String,       // El nombre del personaje
    val isFaceUp: Boolean = false,
    val isMatched: Boolean = false
)