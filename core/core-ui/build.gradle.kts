plugins {
    id("runway.android.library")
}

android {
    namespace = "com.runway.core.ui"
}

dependencies {
    // AndroidX UI
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)

    // Material components
    implementation(libs.material)
}
