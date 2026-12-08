package com.tw.appcommon.utils

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable

object ExtensionUtils {
	@Composable
	infix fun <T> T.orDark(dark: T): T = if (isSystemInDarkTheme()) dark else this
}