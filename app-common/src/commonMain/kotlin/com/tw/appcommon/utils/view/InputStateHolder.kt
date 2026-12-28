package com.tw.appcommon.utils.view

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

@Stable
abstract class InputStateHolder<T>(
  private val initialValue: T
) {
  var label by mutableStateOf<String?>(null)
    private set

  var value by mutableStateOf(initialValue)
    private set

  var isEnabled by mutableStateOf(true)
    private set

  var isTouched by mutableStateOf(false)
    private set

  open fun setViewLabel(label: String) {
    this.label = label
  }

  open fun onValueChange(newValue: T) {
    value = newValue
    isTouched = true
  }

  open fun setViewEnabled(enable: Boolean) {
    isEnabled = enable
  }

  open fun reset() {
    value = initialValue
    isTouched = false
  }
}