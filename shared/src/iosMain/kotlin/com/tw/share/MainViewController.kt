package com.tw.share

import androidx.compose.ui.uikit.ComposeUIViewControllerDelegate
import androidx.compose.ui.window.ComposeUIViewController
import com.tw.appcommon.utils.theme.IosStatusBarAppearance

@Suppress("DEPRECATION")
fun MainViewController() = ComposeUIViewController(
  configure = {
    delegate = object : ComposeUIViewControllerDelegate {
      override val preferredStatusBarStyle
        get() = IosStatusBarAppearance.style
    }
  }
) {
  App()
}
