package org.example.project

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.CanvasBasedWindow

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    initLogger()
    CanvasBasedWindow(canvasElementId = "ComposeTarget") {
        App()
    }
}
