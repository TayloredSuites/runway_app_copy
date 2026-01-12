plugins {
    id("runway.android.library")
    alias(libs.plugins.kotlin.kapt)

}

android {
    namespace = "com.runway.core.db"
}

dependencies {
    // Room DB
    implementation(libs.room.runtime)
    kapt(libs.room.compiler)
    implementation(libs.room.ktx)
}
