import com.android.build.api.dsl.ApplicationExtension
import com.fausto.buildlogic.AndroidSdk
import com.fausto.buildlogic.configureFlavors
import com.fausto.buildlogic.configureKotlinAndroid
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

/**
 * Plugin id: cats.android.application
 *
 * Applies the Android application plugin with the project-wide SDK levels,
 * Java/Kotlin target and environment flavors, plus the app-only targetSdk.
 */
class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.android.application")

            extensions.configure<ApplicationExtension> {
                configureKotlinAndroid(this)
                configureFlavors(this)
                defaultConfig.targetSdk = AndroidSdk.TARGET
            }
        }
    }
}
