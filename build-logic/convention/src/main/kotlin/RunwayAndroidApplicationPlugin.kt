import com.android.build.api.dsl.ApplicationExtension
import com.android.build.gradle.AppExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class RunwayAndroidApplicationPlugin : Plugin<Project> {

    override fun apply(project: Project) {

        project.pluginManager.apply("com.android.application")
        project.pluginManager.apply("org.jetbrains.kotlin.android")

        project.extensions.configure<ApplicationExtension> {

            compileSdkVersion(34)

            defaultConfig {
                minSdk = 24
                targetSdk = 34
                applicationId = "com.runway.app"
                versionCode = 1
                versionName = "1.0"
            }

            buildFeatures {
                viewBinding = true
                compose = true
            }

            composeOptions {
                kotlinCompilerExtensionVersion = "1.5.3"
            }

            buildTypes {
                getByName("release") {
                    isMinifyEnabled = false
                }
            }

        }
    }
}
