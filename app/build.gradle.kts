plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.studiatvv"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.studiatvv"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.leanback:leanback:1.0.0")
    implementation(libs.glide)
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
}