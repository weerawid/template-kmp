package com.tw.appcommon.compose.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.backhandler.BackHandler

@Composable
fun AppBaseScreen(
  modifier: Modifier = Modifier,
  content: (@Composable ()-> Unit),
  showWindowFullScreen: Boolean = false,
  onBackPressedListener: (()-> Unit)? = null,
) {
  SetBackPressHandler(onBackPressedListener)
  SetFullscreen(showWindowFullScreen)

  Box(modifier = modifier) {
    content.invoke()
  }
}

@Composable
expect fun SetFullscreen(isWindowFullScreen: Boolean)

@OptIn(ExperimentalComposeUiApi::class)
@Composable
private fun SetBackPressHandler(
  onBackPressedListener: (()-> Unit)? = null
) {
  BackHandler(enabled = onBackPressedListener != null) {
    onBackPressedListener?.invoke()
  }
}