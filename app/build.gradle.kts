plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}
android {
    namespace = "com.glasscam.app"
    compileSdk = 35
    defaultConfig { applicationId = "com.glasscam.app"; minSdk = 26; targetSdk = 35; versionCode = 56; versionName = "5.6" }
    buildFeatures { compose = true }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
dependencies {
    implementation("com.google.zxing:core:3.5.3")
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.9.3")
    val cx = "1.4.1"
    listOf("camera-camera2", "camera-lifecycle", "camera-view", "camera-video", "camera-extensions").forEach { implementation("androidx.camera:$it:$cx") }
}
