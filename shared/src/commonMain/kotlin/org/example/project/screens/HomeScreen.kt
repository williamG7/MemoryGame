package org.example.project.screens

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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.example.project.viewModel.HomeViewModel

private val Bg      = Color(0xFFF0F4FF)
private val Blue    = Color(0xFF1D4ED8)
private val BlueSoft= Color(0xFF3B82F6)
private val Black   = Color(0xFF0F172A)
private val Gray    = Color(0xFF64748B)
private val Border  = Color(0xFFCBD5E1)
private val White   = Color.White

@Composable
fun HomeScreen(navigateToGame: (dificultad: String, tematica: String, username: String) -> Unit) {
    val vm: HomeViewModel = viewModel { HomeViewModel() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Bg),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 480.dp)
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Hero
            Box(
                modifier = Modifier
                    .background(Blue, RoundedCornerShape(24.dp))
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Text("Memory Game", color = White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(6.dp))
            Text(
                text = "Desafía tu memoria",
                color = Gray,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(32.dp))

            // Tarjeta formulario
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(White, RoundedCornerShape(20.dp))
                    .border(1.dp, Border, RoundedCornerShape(20.dp))
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Nombre
                FormField(label = "Tu nombre") {
                    BasicTextField(
                        value = vm.username,
                        onValueChange = { vm.cambiarUsername(it) },
                        singleLine = true,
                        textStyle = TextStyle(
                            color = Black,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center
                        ),
                        cursorBrush = SolidColor(Blue),
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Bg, RoundedCornerShape(10.dp))
                            .border(1.5.dp, if (vm.username.isNotEmpty()) BlueSoft else Border, RoundedCornerShape(10.dp))
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        decorationBox = { inner ->
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                if (vm.username.isEmpty()) {
                                    Text(
                                        text = "Ej: William",
                                        color = Border,
                                        fontSize = 15.sp,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                                inner()
                            }
                        }
                    )
                }

                HorizontalDivider(color = Border.copy(alpha = 0.5f))

                // Dificultad
                FormField(label = "Dificultad") {
                    GameSelector(
                        opciones = listOf("Facil", "Normal", "Dificil"),
                        seleccionActual = vm.dificultad,
                        onSeleccionCambiada = { vm.cambiarDificultad(it) }
                    )
                }

                HorizontalDivider(color = Border.copy(alpha = 0.5f))

                // Temática
                FormField(label = "Temática") {
                    GameSelector(
                        opciones = listOf("Pokemon", "DragonBall", "RickAndMorty"),
                        seleccionActual = vm.tematica,
                        onSeleccionCambiada = { vm.cambiarTematica(it) }
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // Botón jugar
            val habilitado = vm.formularioValido()
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .background(
                        color = if (habilitado) Blue else Border,
                        shape = RoundedCornerShape(14.dp)
                    )
                    .clickable(enabled = habilitado) {
                        navigateToGame(vm.dificultad, vm.tematica, vm.username)
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Jugar",
                    color = White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun FormField(label: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = label,
            color = Gray,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
        content()
    }
}

@Composable
private fun GameSelector(
    opciones: List<String>,
    seleccionActual: String,
    onSeleccionCambiada: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Bg, RoundedCornerShape(10.dp))
                .border(1.5.dp, BlueSoft, RoundedCornerShape(10.dp))
                .clickable { expanded = true }
                .padding(horizontal = 14.dp, vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = seleccionActual,
                color = Black,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .background(White)
        ) {
            opciones.forEach { opcion ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = opcion,
                            color = if (opcion == seleccionActual) Blue else Black,
                            fontWeight = if (opcion == seleccionActual) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 14.sp
                        )
                    },
                    onClick = { expanded = false; onSeleccionCambiada(opcion) }
                )
            }
        }
    }
}
