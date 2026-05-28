package org.example.project.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import org.example.project.screens.GameScreen
import org.example.project.screens.HomeScreen
import org.example.project.screens.ResultScreen

@Composable
fun NavigationWrapper() {
    val backStack = rememberNavBackStack(navConfig, Route.Home)

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.lastOrNull() !is Route.Game) backStack.removeLastOrNull()
        },
        entryProvider = entryProvider {

            entry<Route.Home> {
                HomeScreen(
                    navigateToGame = { dificultad, tematica, username ->
                        backStack.add(Route.Game(dificultad, tematica, username))
                    }
                )
            }

            entry<Route.Game> { key ->
                GameScreen(
                    dificultad = key.dificultad,
                    tematica = key.tematica,
                    username = key.username,
                    navigateToResult = { puntuacion, tiempoRestante ->
                        backStack.add(
                            Route.Result(
                                username = key.username,
                                puntuacion = puntuacion,
                                dificultad = key.dificultad,
                                tematica = key.tematica,
                                tiempoRestante = tiempoRestante
                            )
                        )
                    }
                )
            }

            entry<Route.Result> { key ->
                ResultScreen(
                    username = key.username,
                    puntuacion = key.puntuacion,
                    dificultad = key.dificultad,
                    tematica = key.tematica,
                    tiempoRestante = key.tiempoRestante,
                    navigateBack = {
                        while (backStack.size > 1) backStack.removeLastOrNull()
                    }
                )
            }
        }
    )
}
