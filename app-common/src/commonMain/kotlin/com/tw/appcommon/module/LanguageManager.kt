package com.tw.appcommon.module

import com.tw.appcommon.functional.language.LanguageEnum
import com.tw.appcommon.utils.memory.model.PrefValue
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class LanguageManager(
  private val preference: PrefValue<String>,
  deviceLanguage: LanguageEnum
) {
  private val saved = preference.getValueOrNull()
  private val _locale = MutableStateFlow(LanguageEnum.entries.firstOrNull { it.code == saved } ?: deviceLanguage)
  val locale = _locale.asStateFlow()

  fun setLocale(value: String) {
    val language = requireNotNull(LanguageEnum.entries.firstOrNull { it.code == value })
    preference.setValue(value)
    _locale.value = language
  }
}
