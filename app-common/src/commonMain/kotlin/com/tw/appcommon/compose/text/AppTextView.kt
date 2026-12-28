package com.tw.appcommon.compose.text

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_shared
import com.tw.appcommon.utils.ExtensionUtils.orDark
import com.tw.appcommon.utils.theme.AppFont
import com.tw.appcommon.utils.theme.GetThemeColor
import com.tw.appcommon.utils.theme.colorTextBlack
import com.tw.appcommon.utils.theme.colorTextLight
import com.tw.appcommon.utils.theme.getThemeColor
import com.tw.appcommon.utils.theme.spacing1
import com.tw.appcommon.utils.theme.textSizeBody
import com.tw.appcommon.utils.theme.textSizeH4
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun AppText(
	modifier: Modifier = Modifier,
	text: String,
	enabled: Boolean = true,
	drawableIcon: DrawableResource? = null,
	drawableTint: Color? = null,
	color: Color? = null,
	fontSize: TextUnit = textSizeBody,
	fontWeight: FontWeight = FontWeight.Normal,
	maxLines: Int = Int.MAX_VALUE,
	lineHeight: Float? = null,
	letterSpacing: TextUnit? = null,
	softWrap: Boolean = true
){
	val colorScheme = GetThemeColor()
	val fontSizeValue = fontSize.value

	Row(verticalAlignment = Alignment.CenterVertically) {
		drawableIcon?.also {
			Icon (
				painter = painterResource(Res.drawable.ic_shared),
				contentDescription = "",
				modifier = Modifier.size(ButtonDefaults.IconSize),
				tint = drawableTint ?: LocalContentColor.current
			)
			Spacer(modifier = Modifier.size(ButtonDefaults.IconSpacing))
		}
		Text(
			text = text,
			color = if (enabled) color ?: colorScheme.primary else colorScheme.getThemeColor().disabledContent,
			modifier = modifier,
			fontSize = fontSize,
			fontWeight = fontWeight,
			fontFamily = AppFont,
			maxLines = maxLines,
			overflow = TextOverflow.Ellipsis,
			softWrap = softWrap,
			lineHeight = lineHeight?.let { TextUnit(it.times(fontSizeValue).plus(fontSizeValue), TextUnitType.Sp) } ?: TextUnit.Unspecified,
			letterSpacing = letterSpacing ?: TextUnit.Unspecified
		)
	}
}

/** Maps each link label to its tag and calls onClick(tag, label). */
@Composable
fun AppHyperLink(
	modifier: Modifier = Modifier,
	text: String,
	tags: Map<String, String>,
	color: Color = LocalContentColor.current,
	fontSize: TextUnit = textSizeBody,
	fontSizeHyperLink: TextUnit = textSizeBody,
	fontWeight: FontWeight = FontWeight.Normal,
	fontWeightHyperLink: FontWeight = FontWeight.Normal,
	onClick: ((tag: String, annotation: String) -> Unit)? = null
) {
	val colorScheme = GetThemeColor()

	val linkStyle = SpanStyle(
		fontSize = fontSizeHyperLink,
		fontWeight = fontWeightHyperLink,
		color = colorScheme.getThemeColor().info,
		textDecoration = TextDecoration.Underline
	)
	val annotation = buildAnnotatedString {
		append(text)
		for ((label, tag) in tags) {
			if (label.isBlank()) continue
			val start = text.indexOf(label, ignoreCase = true)
			if (start < 0) continue

			val end = start + label.length
			addStyle(linkStyle, start, end)
			if (onClick != null) {
				addLink(LinkAnnotation.Clickable(tag) { onClick(tag, label) }, start, end)
			}
		}
	}

	Text(
		text = annotation,
		modifier = modifier,
		color = color,
		fontSize = fontSize,
		fontFamily = AppFont,
		style = TextStyle.Default,
		softWrap = true,
		overflow = TextOverflow.Clip,
		maxLines = Int.MAX_VALUE,
	)
}

@Composable
fun CommonListText(
	label: List<String>,
	modifier: Modifier = Modifier,
	color: Color = colorTextBlack orDark colorTextLight,
	fontSize: TextUnit = textSizeBody,
	fontWeight: FontWeight = FontWeight.Normal,
	maxLines: Int = Int.MAX_VALUE,
	softWrap: Boolean = true
){
	LazyColumn(
		modifier = Modifier.fillMaxWidth(),
		verticalArrangement = Arrangement.spacedBy(spacing1)
	) {
		items(label) { text ->
			AppText(
				text = text,
				modifier = modifier,
				color = color,
				fontSize = fontSize,
				fontWeight = fontWeight,
				maxLines = maxLines,
				softWrap = softWrap
			)
		}
	}
}

@Composable
@Preview(showBackground = true)
fun textPreview() {
	AppText(
		text = "ทดสอบ",
		drawableIcon = Res.drawable.ic_shared,
		color = colorTextBlack orDark colorTextLight,
		fontSize = textSizeH4
	)
}

@Composable
@Preview(showBackground = true)
fun textMultiLinePreview() {
	AppText(
		text = "ทดสอบ\nทดสอบ",
		drawableIcon = Res.drawable.ic_shared,
		color = colorTextBlack orDark colorTextLight,
		fontSize = textSizeH4,
		lineHeight = 1.0f,
		enabled = false
	)
}

@Composable
@Preview(showBackground = true)
fun hyperlinkPreview() {
	val text = "AAA   BBBCCDDDEEEFFF"
	val tags = mapOf(
		"BBBCC" to "1",
		"DEEE" to "2"
	)
	AppHyperLink(
		text = text,
		tags = tags
	)
}

@Composable
@Preview(showBackground = true)
fun textListPreview() {
	CommonListText(
		label = listOf("trest", "TEasfsd", "twsdgfsdg"),
		color = colorTextBlack orDark colorTextLight,
		fontSize = textSizeH4
	)
}
