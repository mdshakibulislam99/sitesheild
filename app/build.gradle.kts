plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp")
}

val siteShieldReleaseStoreFile = providers.gradleProperty("siteShieldReleaseStoreFile").orNull
val siteShieldReleasePasswordFile = providers.gradleProperty("siteShieldReleasePasswordFile").orNull
val siteShieldReleaseKeyAlias = providers.gradleProperty("siteShieldReleaseKeyAlias").orNull
val siteShieldReleaseSigningConfigured = listOf(
    siteShieldReleaseStoreFile,
    siteShieldReleasePasswordFile,
    siteShieldReleaseKeyAlias
).all { it != null }

if (listOf(siteShieldReleaseStoreFile, siteShieldReleasePasswordFile, siteShieldReleaseKeyAlias).any { it != null } &&
    !siteShieldReleaseSigningConfigured
) {
    error("Release signing requires the keystore path, password file, and key alias.")
}

android {
    namespace = "com.siteshield.blocker"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.siteshield.blocker"
        minSdk = 26
        targetSdk = 35
        versionCode = 15
        versionName = "1.2.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        if (siteShieldReleaseSigningConfigured) {
            create("siteShieldRelease") {
                val keystorePath = checkNotNull(siteShieldReleaseStoreFile)
                val passwordPath = checkNotNull(siteShieldReleasePasswordFile)
                val alias = checkNotNull(siteShieldReleaseKeyAlias)
                val keystoreFile = file(keystorePath)
                val passwordFile = file(passwordPath)
                check(keystoreFile.isFile) { "Release keystore not found: $keystorePath" }
                check(passwordFile.isFile) { "Release password file not found: $passwordPath" }
                val password = passwordFile.readText().trim()
                check(password.isNotEmpty()) { "Release password file is empty: $passwordPath" }
                storeFile = keystoreFile
                storePassword = password
                keyAlias = alias
                keyPassword = password
            }
        }
    }

    buildTypes {
        release {
            if (siteShieldReleaseSigningConfigured) {
                signingConfig = signingConfigs.getByName("siteShieldRelease")
            }
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        // Local install with release optimizations. Keep publishing credentials separate.
        create("preview") {
            initWith(getByName("release"))
            versionNameSuffix = "-preview"
            signingConfig = signingConfigs.getByName("debug")
            matchingFallbacks += "release"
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
        compose = true
    }
}

dependencies {
    implementation("com.microsoft.onnxruntime:onnxruntime-android:1.22.0")
    testImplementation("com.microsoft.onnxruntime:onnxruntime:1.22.0")
    testImplementation("junit:junit:4.13.2")
    val composeBom = platform("androidx.compose:compose-bom:2024.12.01")
    implementation(composeBom)

    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("androidx.activity:activity-compose:1.9.3")

    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")

    // Room local persistence
    val roomVersion = "2.6.1"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    // Room 2.6 supplies SupportSQLiteOpenHelper. Only the legacy adapter is used,
    // not the separate SQLiteDriver API for newer Room versions.
    implementation("net.zetetic:sqlcipher-android:4.22.0@aar")
    ksp("androidx.room:room-compiler:$roomVersion")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")

    // AndroidX Biometric (Hardware Fingerprint / Face / Device Credential)
    implementation("androidx.biometric:biometric:1.1.0")
    implementation("androidx.fragment:fragment-ktx:1.8.5")

    // WorkManager for automatic midnight daily-allowance resets
    implementation("androidx.work:work-runtime-ktx:2.10.0")
}
