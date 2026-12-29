package com.tw.appcommon.utils.view.button

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.unit.TextUnit
import com.tw.appcommon.compose.button.ButtonType
import com.tw.appcommon.utils.view.InputStateHolder
import org.jetbrains.compose.resources.DrawableResource

class ButtonStateHolder(
  label: String,
  private val enabledWhen: (() -> Boolean)? = null
) : InputStateHolder() {

  var drawableIcon by mutableStateOf<DrawableResource?>(null)
    private set

  var fontSize by mutableStateOf<TextUnit?>(null)
    private set

  var buttonType by mutableStateOf<ButtonType?>(null)
    private set

  init {
    setViewLabel(label)
    enabledWhen?.let { setViewEnabled(it()) }
  }

  suspend fun observeEnabled() {
    val condition = enabledWhen ?: return
    snapshotFlow { condition() }.collect { setViewEnabled(it) }
  }

  fun setViewDrawableIcon(drawable: DrawableResource) {
    this.drawableIcon = drawable
  }

  fun setViewFontSize(textUnit: TextUnit) {
    this.fontSize = textUnit
  }

  fun setViewButtonType(buttonType: ButtonType) {
    this.buttonType = buttonType
  }
}
