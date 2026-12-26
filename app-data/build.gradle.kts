import java.util.Properties

val props = Properties().apply {
  rootProject.file("android-versions.properties").inputStream().use(::load)
}

plugins {
  alias(libs.plugins.kotlin.multiplatform)
  alias(libs.plugins.android.kmp.library)
  alias(libs.plugins.kotlin.serialization)
  alias(libs.plugins.ksp)
}

kotlin {
  compilerOptions {
    optIn.add("kotlin.time.ExperimentalTime")
  }

  androidLibrary {
    withHostTest {}
    namespace = "com.tw.appdata"
    compileSdk = props.getProperty("app.config.compile-sdk").toInt()
    minSdk = props.getProperty("app.config.min-sdk").toInt()
  }
  listOf(iosArm64(), iosSimulatorArm64()).forEach { target ->
    target.binaries.framework {
      baseName = "AppData"
      isStatic = true
    }
  }

  sourceSets {
    commonMain.dependencies {
      implementation(project(":app-common"))
      implementation(project(":app-domain"))

      implementation(libs.compose.resources)

      implementation(libs.coroutines.core)
      implementation(libs.ktor.core)
      implementation(libs.ktor.negotiation)
      implementation(libs.ktor.json)
      implementation(libs.koin.core)
      implementation(libs.room.runtime)
    }
    androidMain.dependencies {
      implementation(libs.ktor.okhttp)
    }
    iosMain.dependencies {
      implementation(libs.ktor.darwin)
    }
    commonTest.dependencies {
      implementation(kotlin("test"))
      implementation(libs.coroutines.test)
    }
  }
}

dependencies {
  add("kspAndroid", libs.room.compiler)
  add("kspIosArm64", libs.room.compiler)
  add("kspIosSimulatorArm64", libs.room.compiler)
}

