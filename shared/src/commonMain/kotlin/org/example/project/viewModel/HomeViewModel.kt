package org.example.project.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class HomeViewModel: ViewModel() {
    var showMessage by mutableStateOf(false)
        private set

    fun modifyShowMessage(){
        showMessage = !showMessage
    }

    fun dificultadSeleccionada() {

    }

    fun cambiarDificultad(nuevaDificultad: String) {

    }
}
