package com.tw.appcommon.compose.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.tw.appcommon.compose.text.AppText
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_shared
import com.tw.appcommon.utils.theme.GetThemeColor
import com.tw.appcommon.utils.theme.spacing1
import com.tw.appcommon.utils.theme.spacing3
import com.tw.appcommon.utils.theme.textSizeBody
import com.tw.appcommon.utils.theme.textSizeH4
import com.tw.appcommon.utils.view.button.ButtonStateHolder
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.ui.tooling.preview.Preview

enum class ButtonType {
	FILLED,
	TONAL,
	OUTLINED,
	ELEVATED,
	TEXT;
}

@Composable
fun AppButton(
	modifier: Modifier = Modifier,
	state: ButtonStateHolder,
	onClick: ()->Unit
) {
	LaunchedEffect(state) {
		state.observeEnabled()
	}

	AppButton(
		modifier = modifier,
		label = state.label.orEmpty(),
		enabled = state.isEnabled,
		drawableIcon = state.drawableIcon,
		fontSize = state.fontSize ?: textSizeBody,
		type = state.buttonType ?: ButtonType.FILLED,
		onClick = onClick
	)
}

@Composable
fun AppButton(
	label: String,
	modifier: Modifier = Modifier,
	drawableIcon: DrawableResource? = null,
	heigth: Dp = ButtonDefaults.MinHeight,
	fontSize: TextUnit = textSizeBody,
	enabled: Boolean = true,
	fontColor: Color? = null,
	backgroundColor: Color? = null,
	type: ButtonType = ButtonType.FILLED,
	onClick: ()->Unit
) {
	val colorScheme = GetThemeColor()

	Box(modifier = modifier.padding(horizontal = spacing3)) {
		when(type) {
			ButtonType.TONAL -> CreateTonalButton(
				label = label,
				heigth = heigth,
				fontSize = fontSize,
				drawableIcon = drawableIcon,
				fontColor = backgroundColor ?: colorScheme.primary,
				enabled = enabled,
				onClick = onClick
			)
			ButtonType.OUTLINED -> CreateOutlinedButton(
				label = label,
				heigth = heigth,
				drawableIcon = drawableIcon,
				fontSize = fontSize,
				fontColor = backgroundColor ?: colorScheme.primary,
				enabled = enabled,
				onClick = onClick
			)
			ButtonType.ELEVATED -> CreateElevatedButton(
				label = label,
				heigth = heigth,
				drawableIcon = drawableIcon,
				fontSize = fontSize,
				fontColor = backgroundColor ?: colorScheme.primary,
				enabled = enabled,
				onClick = onClick
			)
			ButtonType.TEXT -> CreateTextButton(
				label = label,
				heigth = heigth,
				drawableIcon = drawableIcon,
				fontSize = fontSize,
				fontColor = backgroundColor ?: colorScheme.primary,
				enabled = enabled,
				onClick = onClick
			)
			else -> CreateFilledButton(
				label = label,
				heigth = heigth,
				drawableIcon = drawableIcon,
				fontSize = fontSize,
				fontColor = fontColor ?: colorScheme.onPrimary,
				enabled = enabled,
				backgroundColor = backgroundColor ?: colorScheme.primary,
				onClick = onClick
			)
		}
	}
}

@Composable
private fun CreateFilledButton(
	label: String,
	heigth: Dp = ButtonDefaults.MinHeight,
	drawableIcon: DrawableResource? = null,
	fontSize: TextUnit = textSizeBody,
	enabled: Boolean = true,
	fontColor: Color? = null,
	backgroundColor: Color? = null,
	onClick: ()->Unit
) {
	val colorScheme = GetThemeColor()

	Button(
		enabled = enabled,
		shape = RoundedCornerShape(8.dp),
		colors = ButtonColors(
			containerColor = backgroundColor ?: colorScheme.primary,
			contentColor = fontColor ?: colorScheme.onPrimary,
			disabledContainerColor = colorScheme.onSurface.copy(alpha = 0.12f),
			disabledContentColor = colorScheme.onSurface.copy(alpha = 0.38f),
		),
		modifier = Modifier
			.fillMaxWidth(1f)
			.height(heigth),
		onClick = onClick
	) {
		AppText(
			text = label,
			drawableIcon = drawableIcon,
			drawableTint = fontColor ?: colorScheme.onPrimary,
			color = if (enabled) fontColor ?: colorScheme.onPrimary else colorScheme.onSurface.copy(alpha = 0.38f),
			fontSize = fontSize,
			fontWeight = FontWeight.Bold
		)
	}
}

@Composable
private fun CreateTonalButton(
	label: String,
	heigth: Dp = ButtonDefaults.MinHeight,
	drawableIcon: DrawableResource? = null,
	fontSize: TextUnit = textSizeBody,
	fontColor: Color? = null,
	enabled: Boolean = true,
	onClick: ()->Unit
) {
	val colorScheme = GetThemeColor()

	FilledTonalButton(
		enabled = enabled,
		shape = RoundedCornerShape(8.dp),
		modifier = Modifier
			.fillMaxWidth(1f)
			.height(heigth),
		onClick = onClick
	) {
		AppText(
			text = label,
			drawableIcon = drawableIcon,
			drawableTint = fontColor ?: colorScheme.onPrimary,
			color = fontColor ?: colorScheme.onPrimary,
			fontSize = fontSize,
			fontWeight = FontWeight.Bold
		)
	}
}

@Composable
private fun CreateOutlinedButton(
	label: String,
	heigth: Dp = ButtonDefaults.MinHeight,
	drawableIcon: DrawableResource? = null,
	fontSize: TextUnit = textSizeBody,
	fontColor: Color? = null,
	enabled: Boolean = true,
	onClick: ()->Unit
) {
	val colorScheme = GetThemeColor()
	val fontColor = fontColor ?: colorScheme.onPrimary

	OutlinedButton(
		enabled = enabled,
		shape = RoundedCornerShape(8.dp),
		border = BorderStroke(1.dp, fontColor),
		modifier = Modifier
			.fillMaxWidth(1f)
			.height(heigth),
		onClick = onClick
	) {
		AppText(
			text = label,
			drawableIcon = drawableIcon,
			drawableTint = fontColor,
			color = fontColor,
			fontSize = fontSize,
			fontWeight = FontWeight.Bold
		)
	}
}

@Composable
private fun CreateElevatedButton(
	label: String,
	heigth: Dp = ButtonDefaults.MinHeight,
	drawableIcon: DrawableResource? = null,
	fontSize: TextUnit = textSizeBody,
	fontColor: Color? = null,
	enabled: Boolean = true,
	onClick: ()->Unit
) {
	val colorScheme = GetThemeColor()
	val fontColor = fontColor ?: colorScheme.onPrimary

	Box(modifier = Modifier
		.padding(spacing1)) {
		ElevatedButton(
			enabled = enabled,
			shape = RoundedCornerShape(8.dp),
			modifier = Modifier
				.fillMaxWidth(1f)
				.height(heigth),
			onClick = onClick
		) {
			AppText(
				text = label,
				drawableIcon = drawableIcon,
				drawableTint = fontColor,
				color = fontColor,
				fontSize = fontSize,
				fontWeight = FontWeight.Bold
			)
		}
	}
}

@Composable
private fun CreateTextButton(
	label: String,
	heigth: Dp = ButtonDefaults.MinHeight,
	drawableIcon: DrawableResource? = null,
	fontSize: TextUnit = textSizeBody,
	fontColor: Color? = null,
	enabled: Boolean = true,
	onClick: ()->Unit
) {
	val colorScheme = GetThemeColor()
	val fontColor = fontColor ?: colorScheme.onPrimary

	Box(modifier = Modifier
		.padding(spacing1)) {
		TextButton(
			enabled = enabled,
			shape = RoundedCornerShape(8.dp),
			modifier = Modifier
				.fillMaxWidth(1f)
				.height(heigth),
			onClick = onClick
		) {
			AppText(
				text = label,
				drawableIcon = drawableIcon,
				drawableTint = fontColor,
				color = fontColor,
				fontSize = fontSize,
				fontWeight = FontWeight.Bold
			)
		}
	}
}

@Composable
@Preview(showBackground = true)
fun PreviewButton() {
	AppButton(
		enabled = true,
		drawableIcon = Res.drawable.ic_shared,
		type = ButtonType.FILLED,
		label = "Share",
		fontSize = textSizeH4
	) {

	}
}
