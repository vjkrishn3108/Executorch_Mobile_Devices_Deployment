// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    // This line applies the Android Application plugin to the project.
    // 'apply false' means it's applied in subprojects, not the root project.
    alias(libs.plugins.android.application) apply false

    // This line applies the Kotlin Android plugin to the project.
    alias(libs.plugins.kotlin.android) apply false

    // This line applies the Kotlin Compose plugin, enabling Jetpack Compose.
    alias(libs.plugins.kotlin.compose) apply false
}
