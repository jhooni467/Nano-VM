plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

// Datos de CI (GitHub Actions). En local se usan valores por defecto.
val ciRunNumber = providers.environmentVariable("GITHUB_RUN_NUMBER").orNull?.toIntOrNull() ?: 1
val ciGitSha = providers.environmentVariable("GITHUB_SHA").orNull?.take(7) ?: "local"

// Keystore debug estable: solo se activa si CI (o el desarrollador) define estas variables.
val debugKeystorePath = providers.environmentVariable("NANOVM_DEBUG_KEYSTORE_PATH").orNull

android {
    namespace = "com.nanovm.app"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.nanovm.app"
        minSdk = 26
        targetSdk = 36
        versionCode = ciRunNumber
        versionName = "0.0.1-e0"
        buildConfigField("String", "GIT_SHA", "\"$ciGitSha\"")
    }

    signingConfigs {
        if (debugKeystorePath != null) {
            getByName("debug") {
                storeFile = file(debugKeystorePath)
                storePassword = providers.environmentVariable("NANOVM_DEBUG_KEYSTORE_PASSWORD").get()
                keyAlias = providers.environmentVariable("NANOVM_DEBUG_KEY_ALIAS").get()
                keyPassword = providers.environmentVariable("NANOVM_DEBUG_KEY_PASSWORD").get()
            }
        }
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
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

    buildFeatures {
        compose = true
        buildConfig = true
    }

    lint {
        abortOnError = true
        warningsAsErrors = false
    }
}

dependencies {
    implementation(project(":core:designsystem"))

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)

    testImplementation(libs.junit)
}
