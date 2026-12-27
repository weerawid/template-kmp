package com.tw.appcommon.compose.edittext

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.LayoutDirection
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
	color: Color? = null,
	colorPlaceholder: Color? = null,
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
			label = if (fixLabel) null else {
				{ AppText(text = label, color = if (focus) colorScheme.primary else fixLabelColor) }
			},
			placeholder = { placeholder?.let{ AppText(text = placeholder, color = colorScheme.secondary) } },
			value = value,
			onValueChange = onValueChange,
			enabled = enabled,
			colors = OutlinedTextFieldDefaults.colors(
				focusedContainerColor = Color.Transparent,
				unfocusedContainerColor = Color.Transparent,
				disabledContainerColor = Color.Transparent,
				focusedBorderColor = colorScheme.primary,
				unfocusedBorderColor = colorScheme.outline,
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
			val labelStart = spacing5
			var labelWidth by remember { mutableIntStateOf(0) }
			Box(modifier.padding(top = 8.dp)) {
				textfield(
					Modifier.drawWithContent {
						val inset = labelStart.roundToPx().toFloat()
						val left = if (layoutDirection == LayoutDirection.Ltr) inset else size.width - inset - labelWidth
						// Exclude only the top stroke beneath the padded label.
						clipRect(left, 0f, left + labelWidth, 2.dp.toPx(), ClipOp.Difference) {
							this@drawWithContent.drawContent()
						}
					}
				)
				AppText(
					text = label,
					color = if (focus) colorScheme.primary else fixLabelColor,
					fontSize = fontSize,
					modifier = Modifier
						.padding(start = labelStart)
						.offset(y = fontSize.value.div(2).times(-1).minus(4).dp)
						.onSizeChanged { labelWidth = it.width }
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
