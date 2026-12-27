package com.tw.appcommon.compose.checkbox

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.lerp
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.inset
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.tw.appcommon.compose.text.AppText
import com.tw.appcommon.utils.theme.GetThemeColor
import com.tw.appcommon.utils.theme.spacing2
import com.tw.appcommon.utils.theme.spacing4
import com.tw.appcommon.utils.theme.spacing5
import org.jetbrains.compose.ui.tooling.preview.Preview

enum class CheckboxType {
	ANIMATED,
	MATERIAL
}

@Composable
fun AppCheckBox(
	modifier: Modifier = Modifier,
	checked: Boolean,
	onCheckChange: (Boolean) -> Unit,
	label: String? = null,
	labelView: (@Composable () -> Unit)? = null,
	checkboxType: CheckboxType = CheckboxType.ANIMATED
) {
	val interactionSource = remember { MutableInteractionSource() }
	Row(
		modifier = modifier
			.toggleable(
				value = checked,
				interactionSource = interactionSource,
				indication = null,
				role = Role.Checkbox,
				onValueChange = onCheckChange
			)
			.sizeIn(minWidth = 48.dp, minHeight = 48.dp)
			.padding(end = spacing4)
			.padding(horizontal = spacing2),
		horizontalArrangement = Arrangement.spacedBy(space = spacing5, alignment = Alignment.CenterHorizontally),
		verticalAlignment = Alignment.CenterVertically
	) {
		Box(
			modifier = Modifier.indication(
				interactionSource = interactionSource,
				indication = ripple(bounded = false, radius = 24.dp)
			)
		) {
			when (checkboxType) {
				CheckboxType.ANIMATED -> AnimatedCheckMark(checked = checked)
				CheckboxType.MATERIAL -> Checkbox(
					checked = checked,
					onCheckedChange = null
				)
			}
		}
		labelView?.invoke() ?: label?.let { AppText(text = it) }
	}
}

private val checkEasing = CubicBezierEasing(a = 0.32f, b = 0f, c = 0.18f, d = 1f)

private fun checkBounceSpec(
	initialScale: Float,
	startMillis: Int,
	shrunkScale: Float,
	shrinkAtMillis: Int,
	peakScale: Float,
	peakAtMillis: Int,
	totalDurationMillis: Int
) = keyframes<Float> {
	durationMillis = totalDurationMillis
	initialScale at startMillis
	shrunkScale at shrinkAtMillis
	peakScale at peakAtMillis
}

@Composable
private fun AnimatedCheckMark(checked: Boolean) {
	val colors = GetThemeColor()
	val target = if (checked) 1f else 0f
	val fill by animateFloatAsState(
		targetValue = target,
		animationSpec = tween(durationMillis = 150, delayMillis = if (checked) 0 else 130)
	)
	val progress by animateFloatAsState(
		targetValue = target,
		animationSpec = if (checked) tween(durationMillis = 310, delayMillis = 90, easing = checkEasing)
		else tween(durationMillis = 180, easing = FastOutLinearInEasing)
	)
	// Both resting states have the same size. Only play the bounce when checking.
	val bounce by animateFloatAsState(
		targetValue = target,
		animationSpec = if (checked) {
			checkBounceSpec(
				initialScale = 1f,
				startMillis = 0,
				shrunkScale = 0.86f,
				shrinkAtMillis = 97,
				peakScale = 1.09f,
				peakAtMillis = 273,
				totalDurationMillis = 420
			)
		} else tween(durationMillis = 0)
	)

	Canvas(modifier = Modifier.size(size = 28.dp)) {
		val unit = size.minDimension / 28f
		val radius = CornerRadius(x = 9f * unit)
		val start = Offset(x = 7.5f, y = 14.4f) * unit
		val corner = Offset(x = 12f, y = 18.7f) * unit
		val end = Offset(x = 20.8f, y = 9.4f) * unit
		val first = (corner - start).getDistance()
		val second = (end - corner).getDistance()
		val distance = progress * (first + second)
		scale(scale = if (checked && bounce > 0f) bounce else 1f) {
			inset(inset = 1.5f * unit) {
				drawRoundRect(color = colors.primary.copy(alpha = fill), cornerRadius = radius)
				drawRoundRect(
					color = lerp(start = colors.outline, stop = colors.primary, fraction = fill),
					cornerRadius = radius,
					style = Stroke(width = 1.8f * unit)
				)
			}
			if (distance > 0f) {
				val tip = lerp(start = start, stop = corner, fraction = (distance / first).coerceAtMost(1f))
				drawLine(
					color = colors.onPrimary,
					start = start,
					end = tip,
					strokeWidth = 2.8f * unit,
					cap = StrokeCap.Round
				)
			}
			if (distance > first) {
				val tip = lerp(start = corner, stop = end, fraction = (distance - first) / second)
				drawLine(
					color = colors.onPrimary,
					start = corner,
					end = tip,
					strokeWidth = 2.8f * unit,
					cap = StrokeCap.Round
				)
			}
		}
	}
}

@Composable
@Preview(showBackground = true)
fun CheckboxPreview() {
	Column {
		CheckboxType.entries.forEach { type ->
			var checked by remember { mutableStateOf(true) }
			AppCheckBox(
				checked = checked,
				onCheckChange = { checked = it },
				label = type.name,
				checkboxType = type
			)
		}
	}
}
