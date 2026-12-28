package com.tw.appcommon.utils.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
	primary = colorCocoa06,
	onPrimary = colorIvory03,
	primaryContainer = colorCocoa08,
	onPrimaryContainer = colorCocoa04,
	inversePrimary = colorCocoa07,
	secondary = colorTaupe03,
	onSecondary = colorIvory03,
	secondaryContainer = colorTaupe07,
	onSecondaryContainer = colorTaupe01,
	tertiary = colorCaramel04,
	onTertiary = colorIvory03,
	tertiaryContainer = colorCaramel07,
	onTertiaryContainer = colorCaramel01,
	background = colorIvory01,
	onBackground = colorCocoa03,
	surface = colorIvory03,
	onSurface = colorCocoa03,
	surfaceVariant = colorTaupe08,
	onSurfaceVariant = colorTaupe04,
	surfaceTint = colorCocoa06,
	inverseSurface = colorCocoa03,
	inverseOnSurface = colorIvory01,
	error = colorRed02,
	onError = colorIvory03,
	errorContainer = colorRed04,
	onErrorContainer = colorRed01,
	outline = colorTaupe04,
	outlineVariant = colorTaupe07,
	scrim = colorBlack01,
	surfaceBright = colorIvory03,
	surfaceContainer = colorIvory01,
	surfaceContainerHigh = colorTaupe08,
	surfaceContainerHighest = colorTaupe07,
	surfaceContainerLow = colorIvory02,
	surfaceContainerLowest = colorIvory03,
	surfaceDim = colorTaupe07,
	primaryFixed = colorCocoa08,
	primaryFixedDim = colorCocoa07,
	onPrimaryFixed = colorCocoa02,
	onPrimaryFixedVariant = colorCocoa05,
	secondaryFixed = colorTaupe07,
	secondaryFixedDim = colorTaupe06,
	onSecondaryFixed = colorTaupe01,
	onSecondaryFixedVariant = colorTaupe02,
	tertiaryFixed = colorCaramel07,
	tertiaryFixedDim = colorCaramel06,
	onTertiaryFixed = colorCaramel02,
	onTertiaryFixedVariant = colorCaramel03,
)

private val DarkColorScheme = darkColorScheme(
	primary = colorCocoa07,
	onPrimary = colorCocoa02,
	primaryContainer = colorCocoa05,
	onPrimaryContainer = colorCocoa09,
	inversePrimary = colorCocoa06,
	secondary = colorTaupe06,
	onSecondary = colorTaupe01,
	secondaryContainer = colorTaupe02,
	onSecondaryContainer = colorTaupe07,
	tertiary = colorCaramel06,
	onTertiary = colorCaramel02,
	tertiaryContainer = colorCaramel03,
	onTertiaryContainer = colorCaramel07,
	background = colorCocoa01,
	onBackground = colorIvory01,
	surface = colorCocoa03,
	onSurface = colorIvory01,
	surfaceVariant = colorTaupe01,
	onSurfaceVariant = colorTaupe06,
	surfaceTint = colorCocoa07,
	inverseSurface = colorIvory01,
	inverseOnSurface = colorCocoa04,
	error = colorRed03,
	onError = colorRed01,
	errorContainer = colorRed01,
	onErrorContainer = colorRed04,
	outline = colorTaupe05,
	outlineVariant = colorTaupe02,
	scrim = colorBlack01,
	surfaceBright = colorTaupe02,
	surfaceContainer = colorCocoa03,
	surfaceContainerHigh = colorTaupe01,
	surfaceContainerHighest = colorTaupe02,
	surfaceContainerLow = colorCocoa02,
	surfaceContainerLowest = colorCocoa01,
	surfaceDim = colorCocoa01,
	primaryFixed = colorCocoa08,
	primaryFixedDim = colorCocoa07,
	onPrimaryFixed = colorCocoa02,
	onPrimaryFixedVariant = colorCocoa05,
	secondaryFixed = colorTaupe07,
	secondaryFixedDim = colorTaupe06,
	onSecondaryFixed = colorTaupe01,
	onSecondaryFixedVariant = colorTaupe02,
	tertiaryFixed = colorCaramel07,
	tertiaryFixedDim = colorCaramel06,
	onTertiaryFixed = colorCaramel02,
	onTertiaryFixedVariant = colorCaramel03,
)

private val LightStatusColors = ThemeColors(
	disabledContainer = colorTaupe06,
	disabledContent = colorTaupe03,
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
	onInfoContainer = colorBlue01,
)

private val DarkStatusColors = ThemeColors(
	disabledContainer = colorTaupe02,
	disabledContent = colorTaupe05,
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
	onInfoContainer = colorBlue04,
)

internal val LocalAppDarkTheme = compositionLocalOf<Boolean?> { null }

@Composable
internal fun isAppInDarkTheme(): Boolean = LocalAppDarkTheme.current ?: isSystemInDarkTheme()

@Composable
fun GetThemeColor(darkTheme: Boolean = isAppInDarkTheme()): ColorScheme {
	return if (darkTheme) DarkColorScheme else LightColorScheme
}

@Immutable
data class ThemeColors(
	val disabledContainer: Color,
	val disabledContent: Color,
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



@Composable
fun ColorScheme.getThemeColor(): ThemeColors {
	return when (isAppInDarkTheme()) {
		true -> DarkStatusColors
		else -> LightStatusColors
	}
}
