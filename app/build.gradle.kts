import java.net.URL

plugins {
 id("com.android.application")
 id("org.jetbrains.kotlin.android")
 id("org.jetbrains.kotlin.plugin.compose")
}
android {
 namespace = "com.saviour.liquidglass"
 compileSdk = 35
 defaultConfig {
  applicationId = "com.saviour.liquidglass"
  minSdk = 26
  targetSdk = 35
  versionCode = 1
  versionName = "0.1.0"
 }
 buildFeatures { compose = true }
 compileOptions {
  sourceCompatibility = JavaVersion.VERSION_17
  targetCompatibility = JavaVersion.VERSION_17
 }
 kotlinOptions { jvmTarget = "17" }
}
dependencies {
 implementation(platform("androidx.compose:compose-bom:2025.02.00"))
 implementation("androidx.activity:activity-compose:1.10.1")
 implementation("io.coil-kt:coil-compose:2.7.0")
 implementation("androidx.compose.ui:ui")
 implementation("androidx.compose.ui:ui-graphics")
 implementation("androidx.compose.ui:ui-tooling-preview")
 implementation("androidx.compose.material3:material3")
 implementation("androidx.compose.material:material-icons-extended")
 implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
 debugImplementation("androidx.compose.ui:ui-tooling")
}


// Fetch the open-licensed Roboto Flex variable font at build time.
// This keeps the full variable axes (including YTFI numeral height) in the APK.
val downloadClockFont by tasks.registering {
    val fontFile = layout.projectDirectory.file("src/main/res/font/robotoflex.ttf")
    val licenseFile = layout.projectDirectory.file("src/main/assets/fonts/RobotoFlex-OFL.txt")
    outputs.files(fontFile, licenseFile)
    doLast {
        fontFile.asFile.parentFile.mkdirs()
        licenseFile.asFile.parentFile.mkdirs()
        URL("https://raw.githubusercontent.com/google/fonts/main/ofl/robotoflex/RobotoFlex%5BGRAD%2Copsz%2Cslnt%2Cwdth%2Cwght%5D.ttf").openStream().use { input ->
            fontFile.asFile.outputStream().use { output -> input.copyTo(output) }
        }
        java.net.URL("https://raw.githubusercontent.com/google/fonts/main/ofl/robotoflex/OFL.txt").openStream().use { input ->
            licenseFile.asFile.outputStream().use { output -> input.copyTo(output) }
        }
    }
}

tasks.named("preBuild").configure {
    dependsOn(downloadClockFont)
}
