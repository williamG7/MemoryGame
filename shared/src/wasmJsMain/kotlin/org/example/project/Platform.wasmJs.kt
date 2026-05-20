package org.example.project

import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier

class WasmPlatform: Platform {
    override val name: String = "Web with Kotlin/Wasm"
}

// actual fun getPlatform(): Platform = WasmPlatform()

actual fun initLogger() {
    Napier.base(DebugAntilog())
}
