import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class RunwayAndroidHiltPlugin : Plugin<Project> {

    override fun apply(project: Project) {

        project.pluginManager.apply("com.google.dagger.hilt.android")
        project.pluginManager.apply("org.jetbrains.kotlin.kapt")

        project.dependencies.add("implementation", "com.google.dagger:hilt-android:2.49")
        project.dependencies.add("kapt", "com.google.dagger:hilt-compiler:2.49")
    }
}
