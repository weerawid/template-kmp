package com.tw.appcommon.compose.alert

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.tw.appcommon.compose.text.CommonListText
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_app_logo
import com.tw.appcommon.utils.theme.GetThemeColor
import com.tw.appcommon.utils.theme.colorTransparentBack
import com.tw.appcommon.utils.theme.cornerRadius2
import com.tw.appcommon.utils.theme.elevation3
import com.tw.appcommon.utils.theme.imageSize40
import com.tw.appcommon.utils.theme.spacing2
import com.tw.appcommon.utils.theme.spacing4
import com.tw.appcommon.utils.theme.spacing5
import com.tw.appcommon.utils.theme.textSizeMedium
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun AppAlert(alertModel: AppAlertModel?) {
  val colorScheme = GetThemeColor()

  Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    val animAlphaEnter = .05f
    AnimatedVisibility(
      visible = alertModel != null,
      enter =  slideInVertically(
        initialOffsetY = { it * -1 }
      ) + fadeIn(initialAlpha = animAlphaEnter),
      exit = slideOutVertically(
        targetOffsetY = { it * -1 }
      ) + fadeOut(targetAlpha = 0f)
    ) {
      AppAlertView(
        messages = alertModel?.messages.orEmpty(),
        imageIcon = alertModel?.drawableIcon,
        textColor = alertModel?.textColor ?: colorScheme.onSurface,
        backgroundColor = alertModel?.backgroundColor ?: colorScheme.surface,
      )
    }
  }
}

@Composable
@Preview(showBackground = true)
fun previewAppAlert() {
  AppAlert(AppAlertModel(
    message = "Test"
  ))
}


/**
 * ----------------------------------
 * -------------- VIEW --------------
 * ----------------------------------
 */

@Composable
private fun AppAlertView(
  messages: List<String>,
  imageIcon: DrawableResource? = Res.drawable.ic_app_logo,
  textColor: Color? = null,
  backgroundColor: Color? = null,
) {
  val colorScheme = GetThemeColor()
  val cardRadius = cornerRadius2

  Card(
    modifier = Modifier
      .padding(spacing2)
      .fillMaxWidth(),
    colors = CardColors(
      containerColor = backgroundColor ?: colorScheme.surface,
      contentColor = backgroundColor ?: colorScheme.surface,
      disabledContainerColor = colorTransparentBack,
      disabledContentColor = colorTransparentBack
    ),
    elevation = CardDefaults.elevatedCardElevation(
      defaultElevation = elevation3
    ),
    shape = RoundedCornerShape(cardRadius)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .defaultMinSize(minHeight = 72.dp)
        .wrapContentSize()
        .padding(spacing4),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(spacing5)
    ) {
      imageIcon?.let { imgRes ->
        Image(
          painter = painterResource(imgRes),
          contentDescription = "icon",
          contentScale = ContentScale.Crop,
          modifier = Modifier
            .width(imageSize40)
            .height(imageSize40)
        )
      }
      CommonListText(
        label = messages,
        color = textColor ?: colorScheme.onSurface,
        fontSize = textSizeMedium,
        maxLines = 3,
        softWrap = messages.size == 1
      )
    }
  }
}
