// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    repositories {
        google()
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.google.services) apply false
    alias(libs.plugins.compose.compiler) apply false
    alias(libs.plugins.kotlin.parcelize) apply false
}

subprojects {
    plugins.withId("com.android.application") { configureAndroidFlavors() }
    plugins.withId("com.android.library") { configureAndroidFlavors() }
}


/**Flavor dimensions */
//debug means that minify is not enabled
//release means that minify is enabled, then

//local flavor means that we are connected to the backend via localhost
//prod means that we are connected to the real server

//debug + local = development stage, debug is enabled and minify is not enabled
//debug + prod = also development stage, we can debug the real backend with no minify

//release + local = pretty much, this flavor is only used to check if app is working with minify running the backend locally
//release + prod = minify is enabled, debug is disabled and we are connected to the real backend

fun Project.configureAndroidFlavors() {
    val commonExtension =
        extensions.getByType(com.android.build.api.dsl.CommonExtension::class.java)
    commonExtension.apply {
        buildFeatures {
            buildConfig = true
        }
        flavorDimensions += "environment"
        productFlavors {
            create("local") {
                dimension = "environment"
                if (project.path == ":core:data") {
                    buildConfigField("String", "BASE_URL", "\"https://api.thecatapi.com/v1/\"")
                }
            }
            create("prod") {
                dimension = "environment"
                if (project.path == ":core:data") {
                    buildConfigField("String", "BASE_URL", "\"https://api.thecatapi.com/v1/\"")
                }
            }
        }
    }
}