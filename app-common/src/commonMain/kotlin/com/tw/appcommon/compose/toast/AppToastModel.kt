package com.tw.appcommon.compose.toast

import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.resources.DrawableResource

data class AppToastModel(
  val message: String,
  val drawableIcon: DrawableResource? = null,
  val textColor: Color? = null,
  val backgroundColor: Color? = null
)
