package com.tw.appcommon.compose.alert

import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.resources.DrawableResource

data class AppAlertModel(
  val messages: List<String>,
  val drawableIcon: DrawableResource? = null,
  val textColor: Color? = null,
  val backgroundColor: Color? = null
) {
  constructor(
    message: String,
    drawableIcon: DrawableResource? = null,
    textColor: Color? = null,
    backgroundColor: Color? = null
  ) : this(listOf<String>(message), drawableIcon, textColor, backgroundColor)
}
