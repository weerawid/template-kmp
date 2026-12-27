package com.tw.appcommon.utils.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

@Composable
actual fun AppTheme(
  darkTheme: Boolean,
  dynamicColor: Boolean,
  content: @Composable (() -> Unit)
) {
  val colorScheme = GetThemeColor(darkTheme)
  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography
  ) {
    CompositionLocalProvider(LocalAppDarkTheme provides darkTheme, content = content)
  }
}
