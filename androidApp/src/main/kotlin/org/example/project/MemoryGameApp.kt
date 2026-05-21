package org.example.project

import android.app.Application
import org.example.project.data.network.MySupabaseClient

class MemoryGameApp : Application() {
    override fun onCreate() {
        super.onCreate()
        MySupabaseClient.instance = MySupabaseClient(
            supabaseUrl = BuildConfig.SUPABASE_URL,
            supabaseKey = BuildConfig.SUPABASE_KEY
        )
    }
}
