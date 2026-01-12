import com.android.build.gradle.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class RunwayAndroidLibraryPlugin : Plugin<Project> {

    override fun apply(project: Project) {

        project.pluginManager.apply("com.android.library")
        project.pluginManager.apply("org.jetbrains.kotlin.android")

        project.extensions.configure<LibraryExtension> {

            compileSdk = 34

            defaultConfig {
                minSdk = 24
            }

            buildFeatures.viewBinding = true

            testOptions {
                unitTests.isIncludeAndroidResources = true
            }
        }
    }
}
