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
        maven {
            url = uri("https://androidx.dev/snapshots/builds/13617490/artifacts/repository")
        }
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven {
            url = uri("https://androidx.dev/snapshots/builds/13617490/artifacts/repository")
        }
    }
}

rootProject.name = "AndroidSessionsCompose"
include(":navigation-compose")
include(":nav3")
include(":cats-data")
include(":user-data")
include(":home")
include(":details")
include(":profile")
include(":uikit-cat-card")
include(":uikit-bottom-nav")
include(":onboarding")
include(":mvvm")
include(":data")
include(":domain")
include(":mvi")
