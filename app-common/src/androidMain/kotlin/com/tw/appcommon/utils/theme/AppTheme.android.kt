package com.tw.appcommon.utils.theme

import android.app.Activity
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

@Composable
actual fun AppTheme(
  darkTheme: Boolean,
  dynamicColor: Boolean,
  statusBarColors: Color?,
  content: @Composable (() -> Unit)
) {
  val colorScheme = when {
    dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
      val context = LocalContext.current
      if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    }
    else -> GetThemeColor()
  }
  val view = LocalView.current
  if (!view.isInEditMode) {
    val currentWindow = (view.context as? Activity)?.window
      ?: throw Exception("Not in an activity - unable to get Window reference")

    SideEffect {
      if (statusBarColors != colorTransparent) {
        currentWindow.statusBarColor = statusBarColors?.toArgb() ?: colorScheme.background.toArgb()
      } else {
        (view.context as ComponentActivity).enableEdgeToEdge()
      }

      WindowCompat.getInsetsController(currentWindow, view).isAppearanceLightStatusBars = !darkTheme
    }
  }

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}