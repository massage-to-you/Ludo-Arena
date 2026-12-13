plugins {
    id("com.android.application")
}

android {
    namespace = "com.ludoarena.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ludoarena.app"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            // Temporary test signing only. Replace with a private release key before public distribution.
            signingConfig = signingConfigs.getByName("debug")
            isMinifyEnabled = false
        }
    }
}

dependencies {
    implementation("androidx.webkit:webkit:1.12.1")
}
