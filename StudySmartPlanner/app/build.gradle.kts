plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")

    // REQUIRED for Kotlin 2.0 Compose
    id("org.jetbrains.kotlin.plugin.compose")

    // KAPT (matched version)
    id("org.jetbrains.kotlin.kapt")

    id("com.google.gms.google-services")
    id("com.google.firebase.crashlytics")
}
android {
    namespace = "com.example.studysmartplanner"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.studysmartplanner"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        viewBinding = true
        dataBinding = true
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"

    }
    kotlin {
        jvmToolchain(17)
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}


dependencies {
    dependencies {
        // Unit tests
        testImplementation("junit:junit:4.13.2")

        // Android instrumented tests
        androidTestImplementation("androidx.test.ext:junit:1.1.5")
        androidTestImplementation("androidx.test:runner:1.5.0")
        androidTestImplementation("androidx.test:rules:1.5.0")

        // Espresso required by Compose Test
        androidTestImplementation("androidx.test.espresso:espresso-core:3.5.0")

        // Compose test
        androidTestImplementation("androidx.compose.ui:ui-test-junit4:1.9.5")
        debugImplementation("androidx.compose.ui:ui-test-manifest:1.9.5")
    }
    implementation("io.coil-kt:coil-compose:2.6.0")
    implementation ("androidx.room:room-runtime:2.5.2")

    implementation ("androidx.room:room-ktx:2.5.2")
    //notification
    implementation("androidx.work:work-runtime-ktx:2.9.1")
    implementation("androidx.core:core-ktx:1.12.0")

    implementation("androidx.datastore:datastore-preferences:1.1.1")

    implementation("androidx.compose.material:material-icons-extended:1.6.7")

    // AndroidX basics
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.constraintlayout:constraintlayout:2.2.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // ViewModel + LiveData
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.6")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.6")
    implementation("androidx.fragment:fragment-ktx:1.8.2")

    // Compose
    implementation(platform("androidx.compose:compose-bom:2024.10.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation(libs.firebase.crashlytics.buildtools)
    implementation(libs.ui.test.junit4)
    implementation(libs.androidx.navigation.runtime.ktx)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.ui)
    implementation(libs.androidx.room.common.jvm)
    implementation(libs.androidx.room.ktx)
    implementation(libs.androidx.runtime)
    implementation(libs.material3)
    implementation(libs.androidx.games.activity)
    implementation(libs.androidx.foundation.layout)
    implementation(libs.foundation.layout)
    implementation(libs.androidx.foundation)
    debugImplementation("androidx.compose.ui:ui-tooling")
// Firebase
    implementation("com.google.firebase:firebase-auth-ktx:22.1.1")
    implementation("com.google.firebase:firebase-firestore-ktx:24.6.2")
// Coroutine interop for Task.await()
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.7.3")
    // Firebase
    implementation(platform("com.google.firebase:firebase-bom:33.5.1"))
    implementation("com.google.firebase:firebase-auth-ktx")
    implementation("com.google.firebase:firebase-firestore-ktx")
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-crashlytics")
// Material Components (needed for CardView, FAB, CoordinatorLayout)
    implementation("com.google.android.material:material:1.12.0")

// CardView
    implementation("androidx.cardview:cardview:1.0.0")

// CoordinatorLayout
    implementation("androidx.coordinatorlayout:coordinatorlayout:1.2.0")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
}
