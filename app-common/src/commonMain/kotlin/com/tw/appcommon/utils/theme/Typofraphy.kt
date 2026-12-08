package com.tw.appcommon.utils.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.tw.appcommon.resources.*
import org.jetbrains.compose.resources.Font

val AppFont: FontFamily
	@Composable
	get() = FontFamily(
		Font(Res.font.anuphan_thin, FontWeight.Thin),
		Font(Res.font.anuphan_extra_light, FontWeight.ExtraLight),
		Font(Res.font.anuphan_light, FontWeight.Light),
		Font(Res.font.anuphan_medium, FontWeight.Medium),
		Font(Res.font.anuphan_regular, FontWeight.Normal),
		Font(Res.font.anuphan_semi_bold, FontWeight.SemiBold),
		Font(Res.font.anuphan_bold, FontWeight.Bold)
	)

private val base
	@Composable
	get() = Typography()

@Composable
private fun app(style: TextStyle) = style.copy(fontFamily = AppFont)

val Typography
	@Composable
	get() = Typography(
		displayLarge = app(base.displayLarge),
		displayMedium = app(base.displayMedium),
		displaySmall = app(base.displaySmall),
		headlineLarge = app(base.headlineLarge),
		headlineMedium = app(base.headlineMedium),
		headlineSmall = app(base.headlineSmall),
		titleLarge = app(base.titleLarge),
		titleMedium = app(base.titleMedium),
		titleSmall = app(base.titleSmall),
		bodyLarge = app(base.bodyLarge),
		bodyMedium = app(base.bodyMedium),
		bodySmall = app(base.bodySmall),
		labelLarge = app(base.labelLarge),
		labelMedium = app(base.labelMedium),
		labelSmall = app(base.labelSmall)
	)