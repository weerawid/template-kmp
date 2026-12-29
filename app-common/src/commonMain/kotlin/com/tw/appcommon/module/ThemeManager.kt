package com.tw.appcommon.module

import com.tw.appcommon.utils.memory.model.PrefValue
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class ThemeMode { SYSTEM, LIGHT, DARK }

class ThemeManager(private val preference: PrefValue<String>) {
  private val saved = preference.getValueOrNull()
  private val _themeMode = MutableStateFlow(ThemeMode.entries.firstOrNull { it.name == saved } ?: ThemeMode.SYSTEM)
  val themeMode = _themeMode.asStateFlow()

  fun setTheme(mode: ThemeMode) {
    preference.setValue(mode.name)
    _themeMode.value = mode
  }
}
