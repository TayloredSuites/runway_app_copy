plugins {
    id("runway.android.library")
}

android {
    namespace = "com.runway.core.network"
}

dependencies {
    // Retrofit, OkHttp, & Logging interceptor
    implementation(libs.retrofit)
    implementation(libs.retrofit.moshi)
    implementation(libs.moshi.kotlin)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)
}
