package com.tw.share

import com.tw.share.ui.main.MainViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val sharedModule = module {
  viewModelOf(::MainViewModel)
}