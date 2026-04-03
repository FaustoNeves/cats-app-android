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

rootProject.name = "Cats"
include(":app")
include(":core:network")
include(":core:designsystem")
include(":feature:catalog")
include(":core:tracking")
include(":core:texts")
include(":core:common")
include(":feature:authentication")
