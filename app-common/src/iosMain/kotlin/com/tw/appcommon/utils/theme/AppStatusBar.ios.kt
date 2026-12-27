package com.tw.appcommon.utils.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.uikit.LocalUIViewController
import platform.UIKit.UIStatusBarStyle
import platform.UIKit.UIStatusBarStyleDarkContent
import platform.UIKit.UIStatusBarStyleLightContent

// Read by the ComposeUIViewController delegate in MainViewController.
object IosStatusBarAppearance {
  var style: UIStatusBarStyle = UIStatusBarStyleDarkContent
}

@Composable
internal actual fun PlatformStatusBarIcons(darkIcons: Boolean) {
  val controller = LocalUIViewController.current
  DisposableEffect(controller, darkIcons) {
    val previous = IosStatusBarAppearance.style
    IosStatusBarAppearance.style =
      if (darkIcons) UIStatusBarStyleDarkContent else UIStatusBarStyleLightContent
    controller.setNeedsStatusBarAppearanceUpdate()
    onDispose {
      IosStatusBarAppearance.style = previous
      controller.setNeedsStatusBarAppearanceUpdate()
    }
  }
}
