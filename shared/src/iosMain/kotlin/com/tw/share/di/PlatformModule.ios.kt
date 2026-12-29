package com.tw.share.di

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.gyanoba.inspektor.Inspektor
import com.tw.appcommon.functional.devices.DeviceInfo
import com.tw.appcommon.utils.infomation.AppInfo
import com.tw.appcommon.utils.memory.DevicePrefs
import com.tw.appcommon.utils.memory.UserPrefs
import com.tw.appcommon.utils.network.NetworkManager
import com.tw.appcommon.utils.network.Networkable
import com.tw.appcommon.utils.network.connectivity.NetworkConnectivity
import com.tw.appcommon.utils.notifications.NotificationHandler
import com.tw.appdata.database.localize.LocalizeDatabase
import io.ktor.client.HttpClient
import io.ktor.client.engine.darwin.Darwin
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpRequestRetry
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.serialization.kotlinx.json.json
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

@OptIn(ExperimentalForeignApi::class)
actual val platformModule = module {
  factoryOf(::NetworkConnectivity)

  single {
    val appInfo: AppInfo = get()

    HttpClient(Darwin) {
      install(Inspektor)
      install(Logging) {
        level = LogLevel.ALL
      }
      install(HttpRequestRetry) {
        maxRetries = 3
        retryOnExceptionIf { _, throwable ->
          throwable is SocketTimeoutException
        }
      }
      install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
      }
      install(DefaultRequest) {
        header("X-PLATFORM", appInfo.getOSPlatform().platformName)
        header("X-VERSION", appInfo.getAppVersion())
        header("X-DEVICE", appInfo.getDeviceIdentifier())
        header("X-FINGERPRINTS", appInfo.getFingerprintUUID())
      }
    }
  }

  single<LocalizeDatabase> {
    val documentPath = requireNotNull(
      NSFileManager.defaultManager.URLForDirectory(
        directory = NSDocumentDirectory,
        inDomain = NSUserDomainMask,
        appropriateForURL = null,
        create = true,
        error = null
      )?.path
    )

    Room.databaseBuilder<LocalizeDatabase>(
      name = "$documentPath/localize.db"
    ).setDriver(BundledSQLiteDriver()).build()
  }

  singleOf(::NotificationHandler)
  single { NetworkManager() } bind Networkable::class
  singleOf(::DevicePrefs)
  singleOf(::UserPrefs)
  singleOf(::AppInfo)
  singleOf(::DeviceInfo)
}
