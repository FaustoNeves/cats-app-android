package com.fausto.buildlogic

import com.android.build.api.dsl.CommonExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile

/**
 * Single source of truth for the SDK levels used by every module.
 * targetSdk only applies to the app module, see AndroidApplicationConventionPlugin.
 */
internal object AndroidSdk {
    const val COMPILE = 37
    const val MIN = 26
    const val TARGET = 36
}

private val javaVersion = JavaVersion.VERSION_17
private val kotlinJvmTarget = JvmTarget.JVM_17

/**
 * Settings shared by application and library modules:
 * SDK levels, Java/Kotlin bytecode target and BuildConfig generation.
 */
internal fun Project.configureKotlinAndroid(commonExtension: CommonExtension) {
    commonExtension.apply {
        compileSdk = AndroidSdk.COMPILE

        defaultConfig.apply {
            minSdk = AndroidSdk.MIN
        }

        compileOptions.apply {
            sourceCompatibility = javaVersion
            targetCompatibility = javaVersion
        }

        buildFeatures.apply {
            buildConfig = true
        }
    }

    tasks.withType<KotlinJvmCompile>().configureEach {
        compilerOptions.jvmTarget.set(kotlinJvmTarget)
    }
}
