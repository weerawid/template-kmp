package com.tw.appdomain

import com.tw.appdomain.usecase.localize.ChangeLanguageUseCase
import com.tw.appdomain.usecase.localize.FetchLocalizeUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val domainComponent = module {
  factoryOf(::ChangeLanguageUseCase)
  factoryOf(::FetchLocalizeUseCase)
}
