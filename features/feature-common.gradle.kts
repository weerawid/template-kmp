import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType


val catalogs: VersionCatalogsExtension =
  project.extensions.getByType<VersionCatalogsExtension>()

val featureLibs = catalogs.named("libs")

dependencies {
  add("commonMainImplementation", project(":app-common"))
  add("commonMainImplementation", project(":app-domain"))
  add("commonMainImplementation", project(":app-data"))

  add("commonMainImplementation", featureLibs.findLibrary("compose-runtime").get())
  add("commonMainImplementation", featureLibs.findLibrary("compose-ui").get())
  add("commonMainImplementation", featureLibs.findLibrary("compose-foundation").get())
  add("commonMainImplementation", featureLibs.findLibrary("compose-material3").get())
  add("commonMainImplementation", featureLibs.findLibrary("compose-preview").get())
  add("commonMainImplementation", featureLibs.findLibrary("compose-resources").get())

  add("commonMainImplementation", featureLibs.findLibrary("coroutines-core").get())

  add("commonMainImplementation", featureLibs.findLibrary("sqlite-bundled").get())


  add("commonMainImplementation", featureLibs.findLibrary("koin-core").get())
  add("commonMainImplementation", featureLibs.findLibrary("koin-compose").get())
  add("commonMainImplementation", featureLibs.findLibrary("koin-compose-viewmodel").get())

//  add("commonMainImplementation", featureLibs.findLibrary("ktor-logback").get())

  add("commonMainImplementation", featureLibs.findLibrary("navigation-compose").get())
  add("commonMainImplementation", featureLibs.findLibrary("lifecycle-compose").get())

//  add("commonMainImplementation", featureLibs.findLibrary("").get())
  add("androidMainImplementation", featureLibs.findLibrary("androidx-lifecycle-viewmodel").get())
  add("androidMainImplementation", featureLibs.findLibrary("androidx-lifecycle-compose").get())
  add("androidMainImplementation", featureLibs.findLibrary("androidx-activity-compose").get())
//  add("commonMainImplementation", "")

  add("commonTestImplementation", featureLibs.findLibrary("kotlin-test").get())
  add("commonTestImplementation", featureLibs.findLibrary("coroutines-test").get())
//  add("commonTestImplementation", "")

  add("androidRuntimeClasspath", featureLibs.findLibrary("compose-ui-tooling").get())
}