package com.tw.appcommon.utils.extensions

import androidx.compose.ui.graphics.Color

fun Color.invert(): Color {
  return Color(
    red = 1f - this.red,
    green = 1f - this.green,
    blue = 1f - this.blue,
    alpha = this.alpha
  )
}