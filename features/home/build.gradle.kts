import java.util.Properties

val props = Properties().apply {
  rootProject.file("android-versions.properties").inputStream().use(::load)
}

plugins {
  alias(libs.plugins.kotlin.multiplatform)
  alias(libs.plugins.kotlin.serialization)
  alias(libs.plugins.android.kmp.library)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.jetbrains.compose)
}

kotlin {
  androidLibrary {
    namespace = "com.tw.feature.home"
    compileSdk = props.getProperty("app.config.compile-sdk").toInt()
    minSdk = props.getProperty("app.config.min-sdk").toInt()
  }
  listOf(iosArm64(), iosSimulatorArm64()).forEach { target ->
    target.binaries.framework {
      baseName = "FeatureHome"
      isStatic = true
    }
  }
}

apply(from = "$rootDir/features/feature-common.gradle.kts")

