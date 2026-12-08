package com.tw.appcommon.module

import com.tw.appcommon.functional.language.LanguageEnum
import com.tw.appcommon.functional.language.getLanguageDevice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LanguageManager  {

  private var _locale = MutableStateFlow(LanguageEnum.TH)
  val locale: StateFlow<LanguageEnum> = _locale.asStateFlow()

  init {
    _locale.value = getLanguageDevice()
  }

  fun setLocale(value: String) {
    require(value in setOf(LanguageEnum.TH.code, LanguageEnum.EN.code))
    _locale.value = LanguageEnum.mapLanguageTag(value)
  }
}