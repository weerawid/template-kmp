import java.util.Properties

val props = Properties().apply {
  rootProject.file("android-versions.properties").inputStream().use(::load)
}

plugins {
  alias(libs.plugins.kotlin.multiplatform)
  alias(libs.plugins.android.kmp.library)
}


kotlin {
  androidLibrary {
    namespace = "com.tw.appdomain"
    compileSdk = props.getProperty("app.config.compile-sdk").toInt()
    minSdk = props.getProperty("app.config.min-sdk").toInt()
  }
  listOf(iosArm64(), iosSimulatorArm64()).forEach { target ->
    target.binaries.framework {
      baseName = "AppDomain"
      isStatic = true
    }
  }

  sourceSets {
    commonMain.dependencies {
      implementation(libs.coroutines.core)
      implementation(libs.koin.core)
    }
    androidMain.dependencies {

    }
    commonTest.dependencies {
      implementation(kotlin("test"))
      implementation(libs.coroutines.test)
    }
  }
}

