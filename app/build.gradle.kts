plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.nexora.ai"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.nexora.ai"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("com.github.k2-fsa:sherpa-onnx:v2.0.1")
}
