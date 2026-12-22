plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}
android {
    namespace = "com.glasscam.app"
    compileSdk = 35
    defaultConfig { applicationId = "com.glasscam.app"; minSdk = 26; targetSdk = 35; versionCode = 52; versionName = "5.2" }
    buildFeatures { compose = true }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    listOf("ui:ui", "foundation:foundation", "material3:material3", "runtime:runtime-livedata")
        .forEach { implementation("androidx.compose.$it") }
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
    implementation("androidx.datastore:datastore-preferences:1.1.1")
    listOf("camera2", "lifecycle", "view", "video").forEach { implementation("androidx.camera:camera-$it:1.4.1") }
}

System.getenv("KEYSTORE_FILE")?.let { path ->
    android {
        val key = signingConfigs.create("release") {
            storeFile = file(path)
            storePassword = System.getenv("KEYSTORE_PASSWORD")
            keyAlias = System.getenv("KEY_ALIAS")
            keyPassword = System.getenv("KEY_PASSWORD")
        }
        buildTypes.getByName("release").signingConfig = key
    }
}
