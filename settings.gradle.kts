pluginManagement {
    includeBuild("build-logic")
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
include(":feature:breeds")
include(":core:tracking")
include(":core:texts")
include(":core:common")
include(":feature:authentication")
include(":core:token")
include(":core:deeplink")
include(":core:oauth")
include(":core:cryptography")
include(":core:datastore")
