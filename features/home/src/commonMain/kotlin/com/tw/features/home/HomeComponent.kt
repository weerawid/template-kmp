package com.tw.features.home

import com.tw.features.home.ui.auth.AuthViewModel
import com.tw.features.home.ui.home.HomeViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val featureHomeModule = module {
  singleOf(::HomeViewModel)
  singleOf(::AuthViewModel)
}