package com.tw.share.di

import com.tw.appcommon.functional.language.getLanguageDevice
import com.tw.appcommon.module.LanguageManager
import com.tw.appcommon.module.ThemeManager
import com.tw.appcommon.utils.memory.DevicePrefs
import com.tw.appdata.dao.localize.LocalizePackDao
import com.tw.appdata.dao.localize.LocalizeVersionsDao
import com.tw.appdata.database.localize.LocalizeDatabase
import com.tw.appdata.libs.cache.AppSession
import com.tw.appdata.libs.cache.DataSession
import com.tw.appdata.libs.cache.UserSession
import com.tw.appdata.repository.localize.LocalizeRepositoryImpl
import com.tw.appdata.service.localize.LocalizeService
import com.tw.appdata.service.localize.LocalizeServiceImpl
import com.tw.appdomain.repository.LocalizeRepository
import com.tw.share.config.AppConfig
import kotlin.time.Clock
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appDataModule = module {

  single<Clock> { Clock.System }
  singleOf(::AppSession)
  singleOf(::DataSession)
  singleOf(::UserSession)

  single { LanguageManager(get<DevicePrefs>().language, getLanguageDevice()) }
  single { ThemeManager(get<DevicePrefs>().themeMode) }
  single<LocalizeVersionsDao> { get<LocalizeDatabase>().getLocalizeVersionsDao() }
  single<LocalizePackDao> { get<LocalizeDatabase>().getLocalizePackDao() }
  single<LocalizeService> {
    LocalizeServiceImpl(AppConfig.BASE_HOST_API, get(), get())
  }
  singleOf(::LocalizeRepositoryImpl) bind LocalizeRepository::class
}
