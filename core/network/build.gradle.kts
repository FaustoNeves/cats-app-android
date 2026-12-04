plugins {
    alias(libs.plugins.cats.android.library)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.kotlin.parcelize)
    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.fausto.network"
    defaultConfig {
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }
    /**
     * The local and prod flavors are created by the cats.android.library convention plugin.
     * Only this module needs the backend URLs, so they are added here.
     */
    productFlavors {
        getByName("local") {
            buildConfigField(
                "String", "BASE_URL", "\"https://earthily-nonsubtle-julio.ngrok-free.dev/api/v1/\""
            )
            buildConfigField(
                "String",
                "AUTHORIZATION_SERVER_BASE_URL",
                "\"https://earthily-nonsubtle-julio.ngrok-free.dev/\""
            )
        }
        getByName("prod") {
            buildConfigField(
                "String", "BASE_URL", "\"https://earthily-nonsubtle-julio.ngrok-free.dev/api/v1/\""
            )
            buildConfigField(
                "String",
                "AUTHORIZATION_SERVER_BASE_URL",
                "\"https://earthily-nonsubtle-julio.ngrok-free.dev/\""
            )
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro"
            )
        }
    }
}

dependencies {
    implementation(libs.androidx.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.dagger.hilt)
    implementation(libs.squareup.retrofit2)
    implementation(libs.squareup.okhttp)
    implementation(libs.retrofit.serialization.converter)
    implementation(libs.kotlinx.serialization.json)
    ksp(libs.dagger.hilt.compiler)

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.mockk)
    testImplementation(libs.assertj)

    implementation(project(":core:common"))
    implementation(project(":core:texts"))
    implementation(project(":core:token"))
}