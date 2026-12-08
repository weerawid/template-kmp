package com.tw.appcommon.utils.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
	primary = colorPine06,
	onPrimary = colorIvory03,
	primaryContainer = colorPine09,
	onPrimaryContainer = colorPine04,
	inversePrimary = colorPine07,
	secondary = colorSage03,
	onSecondary = colorIvory03,
	secondaryContainer = colorSage07,
	onSecondaryContainer = colorSage01,
	tertiary = colorCoral05,
	onTertiary = colorCoral01,
	tertiaryContainer = colorCoral07,
	onTertiaryContainer = colorCoral04,
	background = colorIvory02,
	onBackground = colorPine04,
	surface = colorIvory03,
	onSurface = colorPine04,
	surfaceVariant = colorSage08,
	onSurfaceVariant = colorSage03,
	surfaceTint = colorPine06,
	inverseSurface = colorPine03,
	inverseOnSurface = colorIvory01,
	error = colorRed02,
	onError = colorIvory03,
	errorContainer = colorRed04,
	onErrorContainer = colorRed01,
	outline = colorSage04,
	outlineVariant = colorSage07,
	scrim = colorBlack01,
	surfaceBright = colorIvory03,
	surfaceContainer = colorIvory01,
	surfaceContainerHigh = colorSage08,
	surfaceContainerHighest = colorPine09,
	surfaceContainerLow = colorIvory02,
	surfaceContainerLowest = colorIvory03,
	surfaceDim = colorSage07,
	primaryFixed = colorPine08,
	primaryFixedDim = colorPine07,
	onPrimaryFixed = colorPine02,
	onPrimaryFixedVariant = colorPine06,
	secondaryFixed = colorSage07,
	secondaryFixedDim = colorSage06,
	onSecondaryFixed = colorSage01,
	onSecondaryFixedVariant = colorSage02,
	tertiaryFixed = colorCoral07,
	tertiaryFixedDim = colorCoral06,
	onTertiaryFixed = colorCoral02,
	onTertiaryFixedVariant = colorCoral04,
)

private val DarkColorScheme = darkColorScheme(
	primary = colorPine07,
	onPrimary = colorPine02,
	primaryContainer = colorPine05,
	onPrimaryContainer = colorIvory01,
	inversePrimary = colorPine06,
	secondary = colorSage06,
	onSecondary = colorSage01,
	secondaryContainer = colorSage02,
	onSecondaryContainer = colorSage07,
	tertiary = colorCoral06,
	onTertiary = colorCoral02,
	tertiaryContainer = colorCoral03,
	onTertiaryContainer = colorCoral07,
	background = colorPine01,
	onBackground = colorIvory01,
	surface = colorPine03,
	onSurface = colorIvory01,
	surfaceVariant = colorSage01,
	onSurfaceVariant = colorSage06,
	surfaceTint = colorPine07,
	inverseSurface = colorIvory01,
	inverseOnSurface = colorPine04,
	error = colorRed03,
	onError = colorRed01,
	errorContainer = colorRed01,
	onErrorContainer = colorRed04,
	outline = colorSage05,
	outlineVariant = colorSage02,
	scrim = colorBlack01,
	surfaceBright = colorSage02,
	surfaceContainer = colorPine03,
	surfaceContainerHigh = colorSage01,
	surfaceContainerHighest = colorPine05,
	surfaceContainerLow = colorPine02,
	surfaceContainerLowest = colorPine01,
	surfaceDim = colorPine01,
	primaryFixed = colorPine08,
	primaryFixedDim = colorPine07,
	onPrimaryFixed = colorPine02,
	onPrimaryFixedVariant = colorPine06,
	secondaryFixed = colorSage07,
	secondaryFixedDim = colorSage06,
	onSecondaryFixed = colorSage01,
	onSecondaryFixedVariant = colorSage02,
	tertiaryFixed = colorCoral07,
	tertiaryFixedDim = colorCoral06,
	onTertiaryFixed = colorCoral02,
	onTertiaryFixedVariant = colorCoral04,
)

@Composable
fun GetThemeColor(darkTheme: Boolean = isSystemInDarkTheme()): ColorScheme {
	return if (darkTheme) DarkColorScheme else LightColorScheme
}

@Immutable
data class ThemeColors(
	val success: Color,
	val onSuccess: Color,
	val successContainer: Color,
	val onSuccessContainer: Color,
	val warning: Color,
	val onWarning: Color,
	val warningContainer: Color,
	val onWarningContainer: Color,
	val info: Color,
	val onInfo: Color,
	val infoContainer: Color,
	val onInfoContainer: Color
)

private val LightStatusColors = ThemeColors(
	success = colorEmerald02,
	onSuccess = colorIvory03,
	successContainer = colorEmerald04,
	onSuccessContainer = colorEmerald01,
	warning = colorAmber02,
	onWarning = colorIvory03,
	warningContainer = colorAmber04,
	onWarningContainer = colorAmber01,
	info = colorBlue02,
	onInfo = colorIvory03,
	infoContainer = colorBlue04,
	onInfoContainer = colorBlue01
)

private val DarkStatusColors = ThemeColors(
	success = colorEmerald03,
	onSuccess = colorEmerald01,
	successContainer = colorEmerald01,
	onSuccessContainer = colorEmerald04,
	warning = colorAmber03,
	onWarning = colorAmber01,
	warningContainer = colorAmber01,
	onWarningContainer = colorAmber04,
	info = colorBlue03,
	onInfo = colorBlue01,
	infoContainer = colorBlue01,
	onInfoContainer = colorBlue04
)

/** Uses the same system Light/Dark selection as GetThemeColor(). */
@Composable
fun ColorScheme.getThemeColor(): ThemeColors {
	return when (isSystemInDarkTheme()) {
		true -> DarkStatusColors
		else -> LightStatusColors
	}
}
