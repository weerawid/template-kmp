package com.tw.appcommon.utils.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

private data class BarStyle(val color: Color, val darkIcons: Boolean)
private val LocalStyles = staticCompositionLocalOf<MutableList<() -> BarStyle>?> { null }

@Composable
fun AppStatusBarHost(content: @Composable () -> Unit) {
  val styles = remember { mutableStateListOf<() -> BarStyle>() }
  val style = styles.lastOrNull()?.invoke()
  val color = style?.color ?: MaterialTheme.colorScheme.background
  PlatformStatusBarIcons(style?.darkIcons ?: !isSystemInDarkTheme())

  CompositionLocalProvider(LocalStyles provides styles) {
    Box(Modifier.fillMaxSize()) {
      content()
      if (color.alpha > 0f) {
        Spacer(
          Modifier.fillMaxWidth()
            .windowInsetsTopHeight(WindowInsets.statusBars)
            .background(color)
        )
      }
    }
  }
}

@Composable
fun AppStatusBar(color: Color, darkIcons: Boolean = !isSystemInDarkTheme()) {
  val styles = LocalStyles.current ?: return
  val style = rememberUpdatedState(BarStyle(color, darkIcons))
  // Navigation transitions can keep two destinations composed at once.
  DisposableEffect(styles) {
    val entry = { style.value }
    styles.add(entry)
    onDispose { styles.remove(entry) }
  }
}

@Composable
internal expect fun PlatformStatusBarIcons(darkIcons: Boolean)
