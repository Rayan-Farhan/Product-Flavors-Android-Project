plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.flavors_project"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.flavors_project"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        viewBinding = true
    }

    flavorDimensions += "apps"

    productFlavors {
        create("facebook") {
            dimension = "apps"
            applicationIdSuffix = ".facebook"
        }
        create("twitter") {
            dimension = "apps"
            applicationIdSuffix = ".twitter"
        }
        create("whatsapp") {
            dimension = "apps"
            applicationIdSuffix = ".whatsapp"
        }
        create("discord") {
            dimension = "apps"
            applicationIdSuffix = ".discord"
        }
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}