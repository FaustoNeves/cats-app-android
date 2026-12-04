import com.android.build.api.dsl.LibraryExtension
import com.fausto.buildlogic.configureFlavors
import com.fausto.buildlogic.configureKotlinAndroid
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

/**
 * Plugin id: cats.android.library
 *
 * Applies the Android library plugin with the project-wide SDK levels,
 * Java/Kotlin target and environment flavors.
 */
class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.android.library")

            extensions.configure<LibraryExtension> {
                configureKotlinAndroid(this)
                configureFlavors(this)
            }
        }
    }
}
