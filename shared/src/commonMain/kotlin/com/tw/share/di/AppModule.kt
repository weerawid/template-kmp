package com.tw.share.di

import com.gyanoba.inspektor.Inspektor
import com.tw.appcommon.utils.infomation.AppInfo
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.header
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
val appModule = module {


//	single<AuthRepository> { AppT) }
//
//	single<LocalizeRepository> { LocalizeRepositoryImpl(get<LanguageProvider>()), get<LanguageProvider>()), get<LanguageProvider>()), get<LanguageProvider>()) }
//
//	factory<LocalizeReader> { get<LocalizeRepository>() }
}