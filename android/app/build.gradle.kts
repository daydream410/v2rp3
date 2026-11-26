plugins {
    id("com.android.application")
    id("kotlin-android")
    // Required for Firebase to read configuration from google-services.json
    id("com.google.gms.google-services") version "4.4.2"
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.v2rp3"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        // Required by some dependencies (e.g. flutter_local_notifications)
        // to use newer Java APIs on older Android versions.
        isCoreLibraryDesugaringEnabled = true
    }

    defaultConfig {
        // TODO: Specify your own unique Application ID (https://developer.android.com/studio/build/application-id.html).
        applicationId = "com.example.v2rp3"
        // You can update the following values to match your application needs.
        // For more information, see: https://flutter.dev/to/review-gradle-config.
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            // TODO: Add your own signing config for the release build.
            // Signing with the debug keys for now, so `flutter run --release` works.
            signingConfig = signingConfigs.getByName("debug")
            
            // Aktifkan minify dan shrink resources untuk mengurangi ukuran APK
            // Minify akan menghapus kode yang tidak digunakan
            // Shrink resources akan menghapus resources (gambar, dll) yang tidak digunakan
            isMinifyEnabled = true
            isShrinkResources = true
        }
    }
}

dependencies {
    // Enable core library desugaring support for Java 8+ APIs on older devices
    // Version must be >= 2.1.4 for newer dependencies like flutter_local_notifications.
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.4")
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

flutter {
    source = "../.."
}
