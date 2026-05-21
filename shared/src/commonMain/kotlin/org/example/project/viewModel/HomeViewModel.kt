package org.example.project.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {
    var dificultad by mutableStateOf("Facil")
        private set

    var tematica by mutableStateOf("Pokemon")
        private set

    fun cambiarDificultad(nueva: String) {
        dificultad = nueva
    }

    fun cambiarTematica(nueva: String) {
        tematica = nueva
    }
}
