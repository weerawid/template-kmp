import java.util.Properties

val props = Properties().apply {
  rootProject.file("android-versions.properties").inputStream().use(::load)
}

plugins {
  alias(libs.plugins.kotlin.multiplatform)
  alias(libs.plugins.android.kmp.library)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.jetbrains.compose)
}


kotlin {
  compilerOptions {
    freeCompilerArgs.add("-Xexpect-actual-classes")
  }

  androidLibrary {
    namespace = "com.tw.appcommon"
    compileSdk = props.getProperty("app.config.compile-sdk").toInt()
    minSdk = props.getProperty("app.config.min-sdk").toInt()
    androidResources {
      enable = true
    }
  }
  listOf(iosArm64(), iosSimulatorArm64()).forEach { target ->
    target.binaries.framework {
      baseName = "AppCommon"
      isStatic = true
    }
  }

  sourceSets {
    commonMain.dependencies {
      implementation(libs.compose.preview)
      implementation(libs.compose.runtime)
      implementation(libs.compose.ui)
      implementation(libs.compose.foundation)
      implementation(libs.compose.material3)
      implementation(libs.compose.resources)
      implementation(libs.compose.backhandler)


      implementation(libs.kotlinx.datetime)
      implementation(libs.kotlinx.serialization.json)
      implementation("dev.whyoleg.cryptography:cryptography-core:0.6.0")
      implementation("dev.whyoleg.cryptography:cryptography-provider-optimal:0.6.0")

      implementation(libs.ktor.core)
      implementation(libs.ktor.negotiation)
      implementation(libs.ktor.json)

      implementation(libs.koin.core)

      implementation(libs.navigation.compose)

      implementation(libs.lifecycle.compose)

      implementation(libs.coroutines.core)
    }
    androidMain.dependencies {
      implementation(libs.androidx.activity.compose)
      implementation(libs.androidx.lifecycle.viewmodel)
      implementation(libs.androidx.core)
      implementation(libs.coroutines.android)
    }
    commonTest.dependencies {
      implementation(kotlin("test"))
      implementation(libs.coroutines.test)
    }
  }
}

dependencies {
  add("androidRuntimeClasspath", libs.compose.ui.tooling)
}

compose.resources {
  publicResClass = true
  packageOfResClass = "com.tw.appcommon.resources"
}
