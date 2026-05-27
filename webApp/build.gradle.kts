import java.util.Properties
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

val localProps = Properties().apply {
    val f = rootProject.file("local.properties")
    if (f.exists()) load(f.inputStream())
}

val generatedDir = project.layout.buildDirectory.get().dir("generated/kotlin").asFile
generatedDir.mkdirs()
generatedDir.resolve("SupabaseConfig.kt").writeText(
    """
    package org.example.project

    internal const val SUPABASE_URL_WEB = "${localProps.getProperty("SUPABASE_URL", "")}"
    internal const val SUPABASE_KEY_WEB = "${localProps.getProperty("SUPABASE_KEY", "")}"
    """.trimIndent()
)

kotlin {
    js {
        browser()
        binaries.executable()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }

    sourceSets {
        commonMain {
            dependencies {
                implementation(projects.shared)
                implementation(libs.compose.ui)
            }
            kotlin.srcDir(generatedDir)
        }
    }
}
