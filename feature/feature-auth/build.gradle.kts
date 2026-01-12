plugins {
    id("runway.android.library")
}

android {
    namespace = "com.runway.feature.auth"
}

dependencies {
    implementation(project(":core:core-common"))
    implementation(project(":core:core-ui"))
    implementation(project(":core:core-network"))
}
