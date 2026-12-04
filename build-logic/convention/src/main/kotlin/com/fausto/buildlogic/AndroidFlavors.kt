package com.fausto.buildlogic

import com.android.build.api.dsl.CommonExtension

/**
 * Flavor dimension shared by every module, so app and libraries can be matched by variant.
 *
 * local -> backend running on the developer machine
 * prod  -> real backend
 *
 * Combined with build types:
 * local + debug   = day-to-day development
 * prod + debug    = debugging against the real backend, no minify
 * local + release = checking that minify works against a local backend
 * prod + release  = what ships to Google Play
 *
 * Module-specific BuildConfig fields (such as the base URLs in :core:network)
 * are declared in that module's own build file.
 */
internal enum class EnvironmentFlavor {
    local, prod;

    companion object {
        const val DIMENSION = "environment"
    }
}

internal fun configureFlavors(commonExtension: CommonExtension) {
    commonExtension.apply {
        flavorDimensions += EnvironmentFlavor.DIMENSION
        productFlavors.apply {
            EnvironmentFlavor.entries.forEach { flavor ->
                create(flavor.name) {
                    dimension = EnvironmentFlavor.DIMENSION
                }
            }
        }
    }
}
