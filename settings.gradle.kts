pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositories {
        // Prioritizing MavenCentral as it hosts ExecuTorch and HuggingFace tokenizers
        mavenCentral()
        google()
    }
}

rootProject.name = "Executorch"
include(":app")
