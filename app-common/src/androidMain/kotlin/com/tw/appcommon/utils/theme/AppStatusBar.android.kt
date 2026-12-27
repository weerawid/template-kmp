package com.tw.appcommon.utils.theme

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

@Composable
internal actual fun PlatformStatusBarIcons(darkIcons: Boolean) {
  val view = LocalView.current
  val window = (view.context as? Activity)?.window ?: return
  DisposableEffect(window, view, darkIcons) {
    val controller = WindowCompat.getInsetsController(window, view)
    val previous = controller.isAppearanceLightStatusBars
    controller.isAppearanceLightStatusBars = darkIcons
    onDispose { controller.isAppearanceLightStatusBars = previous }
  }
}
