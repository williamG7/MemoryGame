package org.example.project.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {

    var username by mutableStateOf("")
        private set

    var dificultad by mutableStateOf("Facil")
        private set

    var tematica by mutableStateOf("Pokemon")
        private set

    fun cambiarUsername(nuevo: String) {
        username = nuevo
    }

    fun cambiarDificultad(nueva: String) {
        dificultad = nueva
    }

    fun cambiarTematica(nueva:  String) {
        tematica = nueva
    }

    // El botón Jugar solo se habilita si el usuario escribió su nombre
    fun formularioValido(): Boolean = username.isNotBlank()
}
