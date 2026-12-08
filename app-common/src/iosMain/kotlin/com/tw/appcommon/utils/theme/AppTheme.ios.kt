package com.tw.appcommon.utils.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.uikit.LocalUIViewController
import platform.UIKit.UIColor
import platform.UIKit.UIStatusBarStyle
import platform.UIKit.UIStatusBarStyleDarkContent
import platform.UIKit.UIStatusBarStyleLightContent

/**
 * Current status-bar icon appearance for the iOS Compose view controller.
 *
 * [MainViewController] reads this value through its UIKit delegate.
 */
object IosStatusBarAppearance {
  var style: UIStatusBarStyle = UIStatusBarStyleDarkContent
}

@Composable
actual fun AppTheme(
  darkTheme: Boolean,
  dynamicColor: Boolean,
  statusBarColors: Color?,
  content: @Composable (() -> Unit)
) {
  val colorScheme = GetThemeColor(darkTheme)
  val viewController = LocalUIViewController.current

  SideEffect {
    IosStatusBarAppearance.style = if (darkTheme) {
      UIStatusBarStyleLightContent
    } else {
      UIStatusBarStyleDarkContent
    }

    val statusBarColor = statusBarColors ?: colorScheme.background
    viewController.view.backgroundColor = UIColor(
      red = statusBarColor.red.toDouble(),
      green = statusBarColor.green.toDouble(),
      blue = statusBarColor.blue.toDouble(),
      alpha = statusBarColor.alpha.toDouble(),
    )
    viewController.setNeedsStatusBarAppearanceUpdate()
  }

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}