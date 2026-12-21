pluginManagement {
    repositories {
        google()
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

rootProject.name = "modular_nav_scheme2"
include(":app")
include(":navigation-api")
include(":navigation-impl")
include(":feature-order")
include(":feature-detail")
include(":feature-profile")
