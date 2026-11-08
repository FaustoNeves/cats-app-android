// Top-level build file where you can add configuration options common to all subprojects/modules.
buildscript {
    repositories {
        google()
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.google.services) apply false
    alias(libs.plugins.compose.compiler) apply false
    alias(libs.plugins.kotlin.parcelize) apply false
    alias(libs.plugins.jetbrains.kotlin.jvm) apply false
    alias(libs.plugins.hilt) apply false
}

/**
 * Runs across every module in the app, both application and libraries modules
 * */
subprojects {
    plugins.withId("com.android.application") { configureAndroidFlavors() }
    plugins.withId("com.android.library") { configureAndroidFlavors() }
}

/**Flavor dimensions
 *
 *
 * */

fun Project.configureAndroidFlavors() {
    /**
     * CommonExtension is an interface shared by both application and libraries modules
     * It applies the following settings for every application and library
     * */
    val commonExtension =
        extensions.getByType(com.android.build.api.dsl.CommonExtension::class.java)
    commonExtension.apply {
        buildFeatures.buildConfig = true

        /**
         * Flavor dimensions
         *
         * debug means that minify is not enabled
         * release means that minify is enabled, then
         * local flavor means that we are connected to the backend via localhost
         * prod means that we are connected to the real server
         *
         * local + debug = development stage, debug is enabled and minify is not enabled
         * prod + debug = also development stage, we can debug the real backend with no minify
         *
         * local + release = pretty much, this flavor is only used to check if app is working with minify running the backend locally
         * prod + release = minify is enabled, debug is disabled, and we are connected to the real backend */
        flavorDimensions += "environment"
        productFlavors {
            create("local") {
                dimension = "environment"
                if (project.path == ":core:network") {
                    buildConfigField(
                        "String",
                        "BASE_URL",
                        "\"https://earthily-nonsubtle-julio.ngrok-free.dev/api/v1/\""
                    )
                    buildConfigField(
                        "String",
                        "AUTHORIZATION_SERVER_BASE_URL",
                        "\"https://earthily-nonsubtle-julio.ngrok-free.dev/\""
                    )
                }
            }
            create("prod") {
                dimension = "environment"
                if (project.path == ":core:network") {
                    buildConfigField(
                        "String",
                        "BASE_URL",
                        "\"https://earthily-nonsubtle-julio.ngrok-free.dev/api/v1/\""
                    )
                    buildConfigField(
                        "String",
                        "AUTHORIZATION_SERVER_BASE_URL",
                        "\"https://earthily-nonsubtle-julio.ngrok-free.dev/\""
                    )
                }
            }
        }
    }
}