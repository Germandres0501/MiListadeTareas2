plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.miempresa.milistadetareas2"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.miempresa.milistadetareas2"
        minSdk = 24
        targetSdk = 34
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

    // ✅ Compatibilidad con Java 11
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    // ✅ Kotlin configurado para JVM 11
    kotlinOptions {
        jvmTarget = "11"
    }

    // ✅ Activar ViewBinding
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    // Material Components (para Theme.MaterialComponents)
    implementation("com.google.android.material:material:1.11.0")

    // Core KTX (extensiones para Kotlin)
    implementation("androidx.core:core-ktx:1.12.0")

    // AppCompat (compatibilidad con versiones antiguas)
    implementation("androidx.appcompat:appcompat:1.6.1")

    // ConstraintLayout (diseño flexible)
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}