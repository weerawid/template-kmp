package com.tw.appcommon.utils

import android.os.Build
import android.view.Window
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.view.WindowManager

object SystemsUtils {

	fun Window.setWindowsFullscreen(fullscreen: Boolean) {
		if (fullscreen) {
			if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) {
				addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)
			} else {
				insetsController?.apply {
					hide(WindowInsets.Type.statusBars())
					systemBarsBehavior = WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
				}
			}
		} else {
			if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) {
				clearFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)
			} else {
				insetsController?.apply {
					show(WindowInsets.Type.statusBars())
					systemBarsBehavior = WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
				}
			}

		}
	}
}