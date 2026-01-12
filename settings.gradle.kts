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
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Runway"

includeBuild("build-logic")

include(":app")

// Core modules
include(":core:core-common")
include(":core:core-db")
include(":core:core-network")
include(":core:core-ui")

include(":feature:feature-account")
include(":feature:feature-auth")
include(":feature:feature-cart")
include(":feature:feature-home")
include(":feature:feature-profile")


