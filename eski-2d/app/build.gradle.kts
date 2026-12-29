plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "tr.com.febihub.cilek"
    compileSdk = 34

    defaultConfig {
        applicationId = "tr.com.febihub.cilekhanedani"
        minSdk = 24
        targetSdk = 34
        versionCode = 2
        versionName = "2.1.0"
    }

    // Sabit imza: her derlemede ayni anahtar kullanilir, boylece yeni APK eskisinin ustune kurulur ve kayit korunur.
    signingConfigs {
        create("cilek") {
            storeFile = file("cilek.keystore")
            storePassword = "cilek123"
            keyAlias = "cilek"
            keyPassword = "cilek123"
        }
    }

    buildTypes {
        getByName("debug") {
            signingConfig = signingConfigs.getByName("cilek")
        }
        getByName("release") {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("cilek")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.09.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("com.caverock:androidsvg-aar:1.4")
}
