package com.tw.appcommon.utils.view

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

@Stable
abstract class InputStateHolder {
  var label by mutableStateOf<String?>(null)
    private set

  var isEnabled by mutableStateOf(true)
    private set

  var isTouched by mutableStateOf(false)
    protected set

  open fun setViewLabel(label: String) {
    this.label = label
  }

  open fun setViewEnabled(enable: Boolean) {
    isEnabled = enable
  }

  open fun reset() {
    isTouched = false
  }
}