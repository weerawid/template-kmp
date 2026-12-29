package com.tw.appcommon.utils.view.edittext

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.tw.appcommon.compose.edittext.EditTextPasswordConfig
import com.tw.appcommon.utils.view.InputStateHolder
import org.jetbrains.compose.resources.DrawableResource

class EditTextStateHolder(
  private val initialValue: String,
  private val validator: ((String) -> String?) = { null }
): InputStateHolder() {

  var value by mutableStateOf(initialValue)
    private set

  var placeholder by mutableStateOf(label.orEmpty())
    private set

  var errorMessage by mutableStateOf<String?>(null)
    private set

  var passwordConfig by mutableStateOf<EditTextPasswordConfig?>(null)
    private set

  var drawableStart by mutableStateOf<DrawableResource?>(null)
    private set

  val isError: Boolean
    get() = errorMessage == null

  fun setViewPasswordConfig(config: EditTextPasswordConfig) {
    this.passwordConfig = config
  }

  fun setViewPlaceholder(placeholder: String) {
    this.placeholder = placeholder
  }

  fun setViewDrawableStart(drawable: DrawableResource) {
    this.drawableStart = drawable
  }

  fun validate(): Boolean {
    errorMessage = validator.invoke(value)
    return errorMessage == null
  }

  fun onValueChange(newValue: String) {
    isTouched = true
    value = newValue
    validate()
  }

  override fun reset() {
    super.reset()
    value = initialValue
    errorMessage = null
  }
}