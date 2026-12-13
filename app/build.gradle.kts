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
}

dependencies {
    implementation("androidx.webkit:webkit:1.12.1")
}
