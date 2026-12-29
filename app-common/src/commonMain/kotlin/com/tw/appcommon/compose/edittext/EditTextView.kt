package com.tw.appcommon.compose.edittext

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.tw.appcommon.compose.text.AppText
import com.tw.appcommon.utils.theme.GetThemeColor
import com.tw.appcommon.utils.theme.cornerRadius3
import com.tw.appcommon.utils.theme.imageSize24
import com.tw.appcommon.utils.theme.spacing1
import com.tw.appcommon.utils.theme.spacing2
import com.tw.appcommon.utils.theme.spacing3
import com.tw.appcommon.utils.theme.spacing4
import com.tw.appcommon.utils.theme.spacing5
import com.tw.appcommon.utils.theme.textSizeMedium
import com.tw.appcommon.utils.theme.textSizeSmall
import com.tw.appcommon.utils.view.edittext.EditTextStateHolder
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
fun AppEditText(
	modifier: Modifier = Modifier,
	state: EditTextStateHolder
) {
	AppEditText(
		modifier = modifier,
		label = state.label.orEmpty(),
		value = state.value,
		placeholder = state.placeholder,
		error = state.errorMessage,
		enabled = state.isEnabled,
		onValueChange = state::onValueChange,
		password = state.passwordConfig,
		drawableStart = state.drawableStart,
	)
}

@Composable
fun AppEditText(
	modifier: Modifier = Modifier,
	label: String,
	value: String,
	placeholder: String? = label,
	enabled: Boolean = true,
	error: String? = null,
	fixLabel: Boolean = false,
	fixLabelColor: Color? = null,
	drawableStart: DrawableResource? = null,
	drawableEnd: DrawableResource? = null,
	password: EditTextPasswordConfig? = null,
	onValueChange: ((String)->Unit) = { /* nothing */ }
) {
	val isPassword = password != null

	val colorScheme = GetThemeColor()
	var focus by remember { mutableStateOf(false) }
	var isMark by remember(isPassword) { mutableStateOf(isPassword) }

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
				{ AppText(text = label, color = if (focus) colorScheme.primary else fixLabelColor ?: colorScheme.secondary) }
			},
			placeholder = { placeholder?.let{ AppText(text = placeholder, color = colorScheme.secondary) } },
			value = value,
			onValueChange = onValueChange,
			enabled = enabled,
			isError = !error.isNullOrBlank(),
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
							fontSize = textSizeMedium,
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

	// Share the floating label's top inset with the error line.
	val errorSpacing = if (fixLabel) 0.dp else -spacing3
	Column(
		modifier = modifier,
		verticalArrangement = Arrangement.spacedBy(errorSpacing)
	) {
		// Reserve one scaled line independently of the error text's font metrics.
		val errorHeight = with(LocalDensity.current) { (textSizeSmall * 4 / 3).toDp() }
		Box(
			modifier = Modifier.fillMaxWidth().height(errorHeight).padding(end = spacing4),
			contentAlignment = Alignment.CenterEnd
		) {
			if (!error.isNullOrBlank()) {
				AppText(
					text = error,
					color = colorScheme.error,
					fontSize = textSizeSmall,
					lineHeight = 0.2f,
					maxLines = 1
				)
			}
		}

		if (fixLabel) {
			val fontSize = textSizeMedium
			val labelStart = spacing5
			var labelWidth by remember { mutableIntStateOf(0) }
			Box(Modifier.padding(top = spacing1)) {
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
					color = if (focus) colorScheme.primary else fixLabelColor ?: colorScheme.secondary,
					fontSize = fontSize,
					modifier = Modifier
						.padding(start = labelStart)
						.offset(y = fontSize.value.div(2).times(-1).minus(4).dp)
						.onSizeChanged { labelWidth = it.width }
						.padding(horizontal = spacing2)
				)
			}
		} else {
			textfield()
		}
	}
}

@Composable
@Preview(showBackground = true)
fun editTextPreviewDefault() {
	var text by remember { mutableStateOf("qwfqfqwf") }
	AppEditText(
		label = "Label",
		value = text,
		fixLabel = true,
		error = "TEasfasfasfafsfst"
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
		value = text,
		error = "TEST"
	) {
		text = it
	}
}
