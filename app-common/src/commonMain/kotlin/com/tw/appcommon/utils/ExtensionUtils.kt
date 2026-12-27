package com.tw.appcommon.utils

import androidx.compose.runtime.Composable
import com.tw.appcommon.utils.theme.isAppInDarkTheme

object ExtensionUtils {
	@Composable
	infix fun <T> T.orDark(dark: T): T = if (isAppInDarkTheme()) dark else this
}