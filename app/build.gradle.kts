plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

// Release signing comes from the environment (CI secrets), never from the repo.
// Locally, set GRUNTZ_KEYSTORE_PATH / GRUNTZ_KEYSTORE_PASSWORD /
// GRUNTZ_KEY_ALIAS / GRUNTZ_KEY_PASSWORD, or release builds stay unsigned.
val keystorePath: String? = System.getenv("GRUNTZ_KEYSTORE_PATH")

android {
    namespace = "de.marlschu.gruntz"
    compileSdk {
        // Compose BOM 2026.12.00 requires compiling against API 37.1.
        version = release(37) { minorApiLevel = 1 }
    }

    defaultConfig {
        applicationId = "de.marlschu.gruntz"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "0.1.0"
    }

    signingConfigs {
        if (keystorePath != null) {
            create("release") {
                storeFile = file(keystorePath)
                storePassword = System.getenv("GRUNTZ_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("GRUNTZ_KEY_ALIAS")
                keyPassword = System.getenv("GRUNTZ_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
            if (keystorePath != null) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.material3)
}
