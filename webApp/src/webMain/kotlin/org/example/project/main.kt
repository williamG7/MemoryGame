package org.example.project

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import org.example.project.data.network.MySupabaseClient

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    MySupabaseClient.instance = MySupabaseClient(
        supabaseUrl = SUPABASE_URL_WEB,
        supabaseKey = SUPABASE_KEY_WEB
    )
    ComposeViewport {
        App()
    }
}