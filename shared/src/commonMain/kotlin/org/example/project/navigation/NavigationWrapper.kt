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
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Route.Home> {
                HomeScreen(
                    navigateToGame = { dificultad, tematica ->
                        backStack.add(Route.Game(dificultad, tematica))
                    }
                )
            }
            entry<Route.Game> { key ->
                GameScreen(
                    dificultad = key.dificultad,
                    tematica = key.tematica,
                    navigateBack = { backStack.removeLastOrNull() }
                )
            }
            entry<Route.Result> { key ->
                ResultScreen(username = key.username, navigateBack = { backStack.removeLastOrNull() })
            }
        }
    )
}
