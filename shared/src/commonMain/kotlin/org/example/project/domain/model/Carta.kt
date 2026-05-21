package org.example.project.domain.model

data class Carta(
    val id: String,         // El identificador único para saber si hacen pareja
    val imageUrl: String,   // La foto final que pintará Compose
    val name: String,       // El nombre del personaje
    var isFaceUp: Boolean = false,  // Está volteada
    var isMatched: Boolean = false  // Ya se encontró su pareja
)