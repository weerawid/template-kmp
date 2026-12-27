package com.tw.features.home

import com.tw.features.home.ui.signin.SignInViewModel
import com.tw.features.home.ui.home.HomeViewModel
import com.tw.features.home.ui.signup.SignUpViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val featureHomeModule = module {
  viewModelOf(::HomeViewModel)
  viewModelOf(::SignInViewModel)
  viewModelOf(::SignUpViewModel)
}