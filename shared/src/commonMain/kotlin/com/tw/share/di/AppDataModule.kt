package com.tw.share.di

import com.tw.appcommon.module.LanguageManager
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
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import kotlin.time.Clock

val appDataModule = module {

  single<Clock> { Clock.System }
  singleOf(::AppSession)
  singleOf(::DataSession)
  singleOf(::UserSession)

  singleOf(::LanguageManager)
  single<LocalizeVersionsDao> { get<LocalizeDatabase>().getLocalizeVersionsDao() }
  single<LocalizePackDao> { get<LocalizeDatabase>().getLocalizePackDao() }
  single<LocalizeService> {
    LocalizeServiceImpl(AppConfig.BASE_HOST_API, get(), get())
  }
  singleOf(::LocalizeRepositoryImpl) bind LocalizeRepository::class
}
