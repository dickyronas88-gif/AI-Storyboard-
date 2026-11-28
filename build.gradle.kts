plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "id.ruangkreatif.storyboardai"
    compileSdk = 35

    defaultConfig {
        applicationId = "id.ruangkreatif.storyboardai"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
