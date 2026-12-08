package com.tw.appcommon.compose.screen

import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalView
import com.tw.appcommon.utils.SystemsUtils.setWindowsFullscreen

@Composable
actual fun SetFullscreen(isWindowFullScreen: Boolean) {
  if (LocalInspectionMode.current) return

  val activity = LocalView.current.context
      as? ComponentActivity ?: return

  SideEffect {
    activity.window?.setWindowsFullscreen(isWindowFullScreen)
  }
}