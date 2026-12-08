import com.codingfeline.buildkonfig.compiler.FieldSpec
import java.util.Properties

val props = Properties().apply {
  rootProject.file("android-versions.properties").inputStream().use(::load)
}

val environment = providers.gradleProperty("env")
  .orElse("dev")
  .get()

val envProperties = Properties().apply {
  rootProject.file("env/$environment.properties")
    .inputStream()
    .use(::load)
}

//val baseHostApi = checkNotNull(
//  envProperties.getProperty("app.baseHostApi")
//) { "app.baseHostApi is missing in env/$environment.properties" }

plugins {
  alias(libs.plugins.kotlin.multiplatform)
  alias(libs.plugins.android.kmp.library)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.jetbrains.compose)
  alias(libs.plugins.konfig)
}

buildkonfig {
  packageName = "com.tw.share.config"
  objectName = "AppConfig"

  defaultConfigs {
    buildConfigField(FieldSpec.Type.STRING, "BASE_HOST_API", envProperties.getProperty("app.baseHostApi"))
  }
}


kotlin {
  androidLibrary {
    namespace = "com.tw.shared"
    compileSdk = props.getProperty("app.config.compile-sdk").toInt()
    minSdk = props.getProperty("app.config.min-sdk").toInt()
  }
  listOf(iosArm64(), iosSimulatorArm64()).forEach { target ->
    target.binaries.framework {
      baseName = "Shared"
      isStatic = true
    }
  }

  sourceSets {
    androidMain.dependencies {
      implementation(libs.ktor.okhttp)
    }

    iosMain.dependencies {
      implementation(libs.ktor.darwin)
    }
  }
}

apply(from = "$rootDir/features/feature-common.gradle.kts")

dependencies {
  add("commonMainImplementation", project(":features:home"))

  add("commonMainImplementation", libs.inspektor)
  add("commonMainImplementation", libs.room.runtime)

  add("commonMainImplementation", libs.ktor.core)
  add("commonMainImplementation", libs.ktor.negotiation)
  add("commonMainImplementation", libs.ktor.json)
  add("commonMainImplementation", libs.ktor.cio)
  add("commonMainImplementation", libs.ktor.logging)

}

