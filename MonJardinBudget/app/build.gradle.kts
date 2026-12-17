plugins {
    id("com.android.application")
}

android {
    namespace = "ch.monjardin.budget"
    compileSdk = 34

    defaultConfig {
        applicationId = "ch.monjardin.budget"
        minSdk = 26
        targetSdk = 34
        versionCode = 6
        versionName = "1.5"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // Signé avec la clé de débogage : l'APK s'installe directement sur le téléphone.
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.webkit:webkit:1.11.0")
}
