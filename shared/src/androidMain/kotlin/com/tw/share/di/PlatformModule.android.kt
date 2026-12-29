package com.tw.share.di

import androidx.room.Room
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
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpRequestRetry
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

actual val platformModule = module {
  factoryOf(::NetworkConnectivity)

  single {
    val appInfo: AppInfo = get()

    HttpClient(OkHttp) {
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

  single<LocalizeDatabase> { Room.databaseBuilder<LocalizeDatabase>(get(), "localize.db").build() }

  singleOf(::NotificationHandler)
  single { NetworkManager.build(get()) } bind Networkable::class
  singleOf(::DevicePrefs)
  singleOf(::UserPrefs)
  singleOf(::AppInfo)
  singleOf(::DeviceInfo)
}
