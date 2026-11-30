plugins {
    id("com.android.application")
}

android {
    namespace = "com.kissthermite.forceinternal"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.kissthermite.forceinternal"
        minSdk = 31
        versionCode = 1
        versionName = "1.0.0"
    }

    lint {
        targetSdk = 36
        checkReleaseBuilds = false
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    dependenciesInfo {
        includeInApk = false
    }
}

dependencies {
    compileOnly("androidx.annotation:annotation:1.9.1")
    compileOnly("de.robv.android.xposed:api:82")
}   
