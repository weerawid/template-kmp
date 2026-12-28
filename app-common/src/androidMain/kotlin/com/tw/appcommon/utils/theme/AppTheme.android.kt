package com.tw.appcommon.utils.theme

import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext
import org.jetbrains.compose.resources.PreviewContextConfigurationEffect

@Composable
actual fun AppTheme(
  darkTheme: Boolean,
  dynamicColor: Boolean,
  content: @Composable (() -> Unit)
) {
  PreviewContextConfigurationEffect()

  val colorScheme = when {
    dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
      val context = LocalContext.current
      if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    }
    else -> GetThemeColor(darkTheme)
  }
  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography
  ) {
    CompositionLocalProvider(LocalAppDarkTheme provides darkTheme, content = content)
  }
}
