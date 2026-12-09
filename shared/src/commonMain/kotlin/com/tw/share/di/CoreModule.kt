package com.tw.share.di

import com.tw.appcommon.compose.alert.AppAlertManager
import com.tw.appcommon.compose.navigator.AppNavigatorManager
import com.tw.appcommon.compose.popup.AppNativePopupManager
import com.tw.appcommon.compose.toast.AppToastManager
import com.tw.appdomain.usecase.FetchLocalizeUseCase
import com.tw.share.ui.main.MainViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val coreModule = module {
  singleOf(::AppToastManager)
  singleOf(::AppAlertManager)
  singleOf(::AppNativePopupManager)
  singleOf(::AppNavigatorManager)
}
