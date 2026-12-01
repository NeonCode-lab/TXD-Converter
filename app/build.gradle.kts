import java.util.Base64

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

// Kunci tanda tangan tetap (disimpan sebagai teks base64) supaya setiap APK
// bisa menimpa versi lama tanpa uninstall, dan data aplikasi tidak hilang.
// Jangan hapus atau ganti signing/txd.keystore.b64, karena kalau kunci berubah
// semua pengguna harus uninstall dulu.
val keystoreText = rootProject.file("signing/txd.keystore.b64")
val keystoreOut = layout.buildDirectory.file("signing/txd.keystore").get().asFile

android {
    namespace = "com.tutorialallgames.txdstudio"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.tutorialallgames.txdstudio"
        minSdk = 24; targetSdk = 35; versionCode = 4; versionName = "1.2.0"
    }
    signingConfigs {
        create("txd") {
            if (keystoreText.exists()) {
                keystoreOut.parentFile.mkdirs()
                keystoreOut.writeBytes(Base64.getDecoder().decode(keystoreText.readText().trim()))
                storeFile = keystoreOut
                storePassword = "txdstudio2026"
                keyAlias = "txd"
                keyPassword = "txdstudio2026"
            }
        }
    }
    buildTypes {
        debug {
            if (keystoreText.exists()) signingConfig = signingConfigs.getByName("txd")
        }
        release {
            if (keystoreText.exists()) signingConfig = signingConfigs.getByName("txd")
        }
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { compose = true }
}
dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.09.03"))
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
}
