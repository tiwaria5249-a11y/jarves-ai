plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.axiom.jarvis"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.axiom.jarvis"
        minSdk = 26
        targetSdk = 35
        versionCode = 2
        versionName = "0.2"
    }
}
