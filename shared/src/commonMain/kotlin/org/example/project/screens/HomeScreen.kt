package org.example.project.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults.colors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.example.project.viewModel.HomeViewModel

@Composable
fun HomeScreen(navigateToGame: (String) -> Unit) {
    val vm: HomeViewModel = viewModel { HomeViewModel() }
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(text = "Memory Game",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(24.dp))

        // dropdown de dificultad
        MyDropdownMenu(
            opciones = listOf("Facil", "Normal", "Dificil"), // Le pasamos la lista de dificultad
            seleccionActual = vm.dificultadSeleccionada().toString(),
            onSeleccionCambiada = { nuevaDificultad ->
                vm.cambiarDificultad(nuevaDificultad)
            }
        )



        Button(onClick = { vm.modifyShowMessage() }) {
            Text("Show message!")
        }
        AnimatedVisibility(vm.showMessage) {
            Text("Hello World!", fontSize = 32.sp, fontWeight = FontWeight.Bold)
        }
    }
}


@Composable
fun MyDropdownMenu(
    opciones: List<String>,
    seleccionActual: String,
    onSeleccionCambiada: (String) -> Unit
){
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(horizontal = 20.dp)) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true }
        ) {
            OutlinedTextField(
                value = seleccionActual,
                onValueChange = { },
                enabled = false, // Lo mantenemos deshabilitado para que funcione como botón
                readOnly = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(16.dp))
                    .border(3.dp, Color.Black, RoundedCornerShape(16.dp)),
                colors = colors(
                    disabledTextColor = Color.Blue,
                    disabledBorderColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent
                ),
                textStyle = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    textAlign = TextAlign.Center
                )
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth(0.7f).background(Color.White) // Le damos fondo blanco al menú desplegable
        ) {
            // Recorremos la lista que nos pasen (ya sea dificultad o categoría)
            opciones.forEach { opcion ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = opcion,
                            color = Color.Blue,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    },
                    onClick = {
                        expanded = false
                        onSeleccionCambiada(opcion) // Devolvemos el texto seleccionado
                    }
                )
            }
        }
    }
}

