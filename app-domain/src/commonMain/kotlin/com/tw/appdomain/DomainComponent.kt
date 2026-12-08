package com.tw.appdomain

import com.tw.appdomain.usecase.FetchLocalizeUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val domainComponent = module {
  factoryOf(::FetchLocalizeUseCase)
}