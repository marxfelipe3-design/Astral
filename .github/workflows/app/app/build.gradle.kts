plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.felipemarx.astral"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.felipemarx.astral"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
}
