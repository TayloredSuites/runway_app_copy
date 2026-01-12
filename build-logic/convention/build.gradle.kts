plugins {
    `kotlin-dsl`
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

gradlePlugin {
    plugins {
        create("runwayAndroidLibrary") {
            id = "runway.android.library"
            implementationClass = "RunwayAndroidLibraryPlugin"
        }
        create("runwayAndroidHilt") {
            id = "runway.android.hilt"
            implementationClass = "RunwayAndroidHiltPlugin"
        }
        create("runwayAndroidApplication") {
            id = "runway.android.application"
            implementationClass = "RunwayAndroidApplicationPlugin"
        }
    }
}

dependencies {
    implementation("com.android.tools.build:gradle:8.2.0")
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.22")
    implementation("com.google.dagger:hilt-android-gradle-plugin:2.49")
}
