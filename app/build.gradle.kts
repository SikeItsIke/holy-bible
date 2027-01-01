plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.ike.holybible"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.ike.holybible"
        minSdk = 26
        targetSdk = 34
        versionCode = 10
        versionName = "1.9"
    }

    // The signing key and its password live in GitHub secrets (KEYSTORE_B64, KEYSTORE_PASS); the build writes the key file.
    // Updates only install over older versions when they are signed with this same key.
    signingConfigs {
        create("holybible") {
            storeFile = file("holybible.keystore")
            storePassword = System.getenv("HB_STORE_PASS")
            keyAlias = "holybible"
            keyPassword = System.getenv("HB_STORE_PASS")
        }
    }

    buildTypes {
        release {
            isDefault = true
            signingConfig = signingConfigs.getByName("holybible")
        }
        debug {
            signingConfig = signingConfigs.getByName("holybible")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    lint {
        checkReleaseBuilds = false
    }
}
