package com.tw.appdata.di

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
import com.tw.appdata.repository.identity.IdentityRepositoryImpl
import com.tw.appdata.repository.localize.LocalizeRepositoryImpl
import com.tw.appdata.service.identity.IdentityService
import com.tw.appdata.service.identity.IdentityServiceImpl
import com.tw.appdata.service.localize.LocalizeService
import com.tw.appdata.service.localize.LocalizeServiceImpl
import com.tw.appdomain.repository.localize.LocalizeRepository
import kotlin.time.Clock
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

fun appDataModule(baseHostApi: String) = module {

  single<Clock> { Clock.System }
  singleOf(::AppSession)
  singleOf(::DataSession)
  singleOf(::UserSession)

  single { LanguageManager(get<DevicePrefs>().language, getLanguageDevice()) }
  single { ThemeManager(get<DevicePrefs>().themeMode) }
  single<LocalizeVersionsDao> { get<LocalizeDatabase>().getLocalizeVersionsDao() }
  single<LocalizePackDao> { get<LocalizeDatabase>().getLocalizePackDao() }

  single<LocalizeService> { LocalizeServiceImpl(baseHostApi, get(), get()) }
  singleOf(::LocalizeRepositoryImpl) bind LocalizeRepository::class

  single<IdentityService> { IdentityServiceImpl(baseHostApi, get(), get()) }
  singleOf(::IdentityRepositoryImpl) bind IdentityRepositoryImpl::class
}
