import java.util.Properties

val props = Properties().apply {
  rootProject.file("android-versions.properties").inputStream().use(::load)
}
val devProps = Properties().apply {
  rootProject.file("env/dev.properties").inputStream().use(::load)
}

plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.google.service)
}

android {
  namespace = "com.tw.apptemplate"
  compileSdk = props.getProperty("app.config.compile-sdk").toInt()

  defaultConfig {
    applicationId = "com.tw.apptemplate"
    targetSdk = props.getProperty("app.config.target-sdk").toInt()
    minSdk = props.getProperty("app.config.min-sdk").toInt()
    versionName = props.getProperty("app.versions.name")
    versionCode = props.getProperty("app.versions.code").toInt()
    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }


  buildTypes {
    release {
      isMinifyEnabled = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
    }
  }

  flavorDimensions += "environment"

  productFlavors {
    create("dev") {
      dimension = "environment"
      applicationIdSuffix = ".dev"
      resValue("string", "app_name", props.getProperty("app.env.dev.app-name"))
      buildConfigField("String", "BASE_HOST_API", "\"${devProps.getProperty("app.baseHostApi")}\"")
    }
  }

  buildFeatures {
    compose = true
    buildConfig = true
    resValues = true
  }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
  }
}

dependencies {
  implementation(project(":app-common"))
  implementation(project(":app-domain"))
  implementation(project(":app-data"))
  implementation(project(":shared"))
  implementation(libs.androidx.activity.compose)
  implementation(libs.androidx.junit.ktx)
  implementation(libs.lifecycle.compose)
  implementation(libs.androidx.lifecycle.compose)
  implementation(libs.androidx.core)
  implementation(libs.androidx.material)
  implementation(libs.coroutines.core)
  implementation(libs.ktor.core)
  implementation(libs.ktor.negotiation)
  implementation(libs.ktor.json)
  implementation(libs.koin.android)
  implementation(libs.koin.core)
  implementation(libs.compose.preview)
  implementation(libs.compose.ui)
  implementation(libs.compose.runtime)
  implementation(libs.compose.material3)
  implementation(libs.ktor.okhttp)

  implementation(platform(libs.firebase.bom))
  implementation(libs.firebase.analytics)

  testImplementation(libs.junit4)

//  implementation(project(":app-common"))
//  implementation(project(":app-domain"))
//  implementation(project(":app-data"))
//  implementation(project(":shared"))
//  implementation(libs.androidx.activity)
//  implementation(libs.lifecycle.compose)
//  implementation(libs.androidx.viewmodel)
//  implementation(libs.androidx.core)
//  implementation(libs.coroutines.core)
//  implementation(libs.ktor.core)
//  implementation(libs.ktor.negotiation)
//  implementation(libs.ktor.json)
//  implementation(libs.koin.android)
//  implementation(libs.koin.core)
//  implementation("com.google.android.material:material:1.12.0")
//  implementation("androidx.room:room-runtime:2.8.5")
//  implementation("com.google.code.gson:gson:2.13.2")
//  implementation("com.squareup.okhttp3:okhttp:4.12.0")
//  implementation("androidx.compose.ui:ui:1.9.3")
//  implementation("androidx.compose.foundation:foundation:1.9.3")
//  implementation("androidx.compose.runtime:runtime:1.9.3")
//  implementation("org.jetbrains.compose.material3:material3:1.9.0-beta03")
//  implementation("androidx.compose.ui:ui-tooling-preview:1.9.3")
//  debugImplementation("androidx.compose.ui:ui-tooling:1.9.3")
//  implementation("androidx.navigation:navigation-compose:2.7.7")
//  implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.10.0")
//  implementation("androidx.lifecycle:lifecycle-runtime-compose:2.10.0")
//  debugImplementation("com.github.chuckerteam.chucker:library:4.0.0")
//  releaseImplementation("com.github.chuckerteam.chucker:library-no-op:4.0.0")
}
