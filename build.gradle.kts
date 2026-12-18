import java.io.File

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.coloros17.oneuilock"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.coloros17.oneuilock"
        minSdk = 35
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0-oneui85"
    }

    signingConfigs {
        create("release") {
            val ksPath = System.getenv("KEYSTORE_PATH")
                ?: rootProject.file("signing/release.jks").takeIf { it.exists() }?.absolutePath
            if (ksPath != null && File(ksPath).exists()) {
                storeFile = File(ksPath)
                storePassword = System.getenv("KEYSTORE_PASSWORD") ?: "coloros17oneuilock"
                keyAlias = System.getenv("KEY_ALIAS") ?: "coloros17lock"
                keyPassword = System.getenv("KEY_PASSWORD") ?: "coloros17oneuilock"
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            isShrinkResources = false
            val relSigning = signingConfigs.findByName("release")
            if (relSigning?.storeFile != null) {
                signingConfig = relSigning
            }
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            applicationIdSuffix = ".debug"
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
        viewBinding = true
    }
}

dependencies {
    compileOnly("de.robv.android.xposed:api:82")
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.2.0")
    implementation("androidx.dynamicanimation:dynamicanimation:1.0.0")
}
