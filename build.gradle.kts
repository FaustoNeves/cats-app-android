// Top-level build file where you can add configuration options common to all subprojects/modules.
// Shared Android settings (SDK levels, Java/Kotlin target, flavors) live in the convention
// plugins under build-logic/: cats.android.application and cats.android.library.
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
