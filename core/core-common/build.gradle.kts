plugins {
    id("runway.android.library")
}

android {
    namespace = "com.runway.core.common"
}

dependencies {
    implementation(libs.androidx.core.ktx)
}
