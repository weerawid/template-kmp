package com.tw.appcommon.compose.edittext

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.tw.appcommon.compose.text.AppText
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_shared
import com.tw.appcommon.utils.ExtensionUtils.orDark
import com.tw.appcommon.utils.theme.GetThemeColor
import com.tw.appcommon.utils.theme.colorTextBlack
import com.tw.appcommon.utils.theme.colorTextLight
import com.tw.appcommon.utils.theme.colorTextPlaceholder
import com.tw.appcommon.utils.theme.cornerRadius3
import com.tw.appcommon.utils.theme.imageSize128
import com.tw.appcommon.utils.theme.imageSize16
import com.tw.appcommon.utils.theme.imageSize24
import com.tw.appcommon.utils.theme.imageSize32
import com.tw.appcommon.utils.theme.spacing2
import com.tw.appcommon.utils.theme.spacing4
import com.tw.appcommon.utils.theme.spacing5
import com.tw.appcommon.utils.theme.textSizeSmall
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun AppEditText(
	label: String,
	value: String,
	placeholder: String? = label,
	modifier: Modifier = Modifier,
	enabled: Boolean = true,
	fixLabel: Boolean = false,
	fixLabelColor: Color = colorTextBlack orDark colorTextLight,
	drawableStart: DrawableResource? = null,
	drawableEnd: DrawableResource? = null,
	password: EditTextPasswordModel? = null,
	onValueChange: ((String)->Unit) = { /* nothing */ }
) {
	val colorScheme = GetThemeColor()
	var focus by remember { mutableStateOf(false) }
	var isMark by remember { mutableStateOf(password != null) }

	@Composable
	fun textfield(modifier: Modifier = Modifier) {
		OutlinedTextField(
			modifier = modifier
				.onFocusChanged {
					if (focus != it.isFocused) {
						focus = it.isFocused
					}
				}
				.fillMaxWidth(),
			readOnly = LocalInspectionMode.current,
			label = {
				label.takeIf { fixLabel.not() }?.let {
				 AppText(text = it, color = colorTextBlack)
				}
			},
			placeholder = { placeholder?.let{ Text(text = placeholder, color = colorTextPlaceholder) } },
			value = value,
			onValueChange = onValueChange,
			enabled = enabled,
			colors = TextFieldDefaults.colors(
				focusedContainerColor = colorScheme.surface,
				unfocusedContainerColor = colorScheme.surface,
				focusedIndicatorColor = colorScheme.primary,
				unfocusedIndicatorColor = colorScheme.outline,
				unfocusedTextColor = colorScheme.onSurface,
			),
			singleLine = true,
			suffix = {
				when {
					password?.showPasswordDrawable != null && password.hidePasswordDrawable != null -> {
						Icon(
							modifier = Modifier
								.clickable {
									isMark = !isMark
								}
								.padding(end = spacing2)
								.height(imageSize24)
								.width(imageSize24),
							painter = painterResource(if (isMark) password.showPasswordDrawable else password.hidePasswordDrawable),
							contentDescription = ""
						)
					}

					password != null && password.showPasswordLabel.isNotEmpty() && password.hidePasswordLabel.isNotEmpty() -> {
						AppText(
							text = if (isMark) password.showPasswordLabel else password.hidePasswordLabel,
							fontSize = textSizeSmall,
							modifier = Modifier.clickable {
								isMark = !isMark
							},
							color = colorScheme.primary
						)
					}

					drawableEnd != null -> {
						Icon(
							modifier = Modifier
								.padding(end = spacing2)
								.height(imageSize24)
								.width(imageSize24),
							painter = painterResource(drawableEnd),
							contentDescription = ""
						)
					}
				}
			},
			leadingIcon = if (drawableStart != null) {
				{
					Icon(
						modifier = Modifier
							.height(imageSize24)
							.width(imageSize24),
						painter = painterResource(drawableStart),
						contentDescription = ""
					)
				}
			} else null,
			shape = RoundedCornerShape(cornerRadius3),
			visualTransformation = if (isMark) {
				PasswordVisualTransformation('\u2022')
			} else {
				VisualTransformation.None
			},
		)
	}

	when {
		fixLabel -> {
			val fontSize = textSizeSmall
			Box(modifier.padding(top = 8.dp)) {
				textfield()
				AppText(
					text = label,
					color = if (focus) colorScheme.primary else fixLabelColor,
					fontSize = fontSize,
					modifier = Modifier
						.padding(start = spacing5)
						.offset(y = fontSize.value.div(2).times(-1).minus(4).dp)
						.background(colorScheme.surface)
						.padding(horizontal = spacing2)
				)
			}
		}
		else -> textfield(modifier)
	}
}

@Composable
@Preview(showBackground = true)
fun editTextPreviewDefault() {
	var text by remember { mutableStateOf("qwfqfqwf") }
	AppEditText(
		label = "Label",
		value = text,
		fixLabel = true
	) {
		text = it
	}
}

@Composable
@Preview(showBackground = true)
fun editTextPreviewDisable() {
	var text by remember { mutableStateOf("") }
	AppEditText(
		label = "Disabled",
		enabled = false,
		value = text
	) {
		text = it
	}
}
