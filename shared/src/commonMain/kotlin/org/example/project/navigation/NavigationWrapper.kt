package org.example.project.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import org.example.project.screens.GameScreen
import org.example.project.screens.HomeScreen
import org.example.project.screens.ResultScreen
import org.example.project.viewModel.HomeViewModel

@Composable
fun NavigationWrapper() {
    val homeVm: HomeViewModel = viewModel { HomeViewModel() }
    val backStack = rememberNavBackStack(navConfig, Route.Home)

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.lastOrNull() !is Route.Game) backStack.removeLastOrNull()
        },
        entryProvider = entryProvider {

            entry<Route.Home> {
                HomeScreen(
                    homeVm = homeVm,
                    navigateToGame = {
                        backStack.add(Route.Game)
                    }
                )
            }

            entry<Route.Game> {
                GameScreen(
                    dificultad = homeVm.dificultad,
                    tematica = homeVm.tematica,
                    navigateToResult = { puntuacion, tiempoRestante ->
                        backStack.add(Route.Result(puntuacion, tiempoRestante))
                    }
                )
            }

            entry<Route.Result> { key ->
                ResultScreen(
                    username = homeVm.username,
                    puntuacion = key.puntuacion,
                    dificultad = homeVm.dificultad,
                    tematica = homeVm.tematica,
                    tiempoRestante = key.tiempoRestante,
                    navigateBack = {
                        while (backStack.size > 1) backStack.removeLastOrNull()
                    }
                )
            }
        }
    )
}
