plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.example.perpustakaan_kita_list"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.perpustakaan_kita_list"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            // optional
            isMinifyEnabled = false
        }
    }

    // Jetpack Compose configs
    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.3"
    }

    // Kotlin options
    kotlinOptions {
        jvmTarget = "1.8"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // BOM = biar versi Compose konsisten
    val composeBom = platform("androidx.compose:compose-bom:2024.09.02")
    implementation(composeBom)
    androidTestImplementation(composeBom)

    // Compose runtime & UI core
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")

    // Material 3
    implementation("androidx.compose.material3:material3")

    // Icons (material icons default)
    implementation("androidx.compose.material:material-icons-extended")

    // Activity Compose integration
    implementation("androidx.activity:activity-compose:1.9.2")

    // Foundation (LazyColumn dll)
    implementation("androidx.compose.foundation:foundation")

    // Optional: For debugging UI in preview / layout inspector
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")

    // Core KTX
    implementation("androidx.core:core-ktx:1.13.1")

    // Lifecycle runtime (optional but common)
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.6")

    // JUnit (unit test)
    testImplementation("junit:junit:4.13.2")

    // AndroidX instrumented test deps
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")

    // Compose UI test
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
}
