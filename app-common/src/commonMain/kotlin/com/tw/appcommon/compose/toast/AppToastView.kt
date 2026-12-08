package com.tw.appcommon.compose.toast

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import com.tw.appcommon.compose.text.AppText
import com.tw.appcommon.utils.theme.GetThemeColor
import com.tw.appcommon.utils.theme.colorTextBlack
import com.tw.appcommon.utils.theme.colorTransparentBack
import com.tw.appcommon.utils.theme.cornerRadius4
import com.tw.appcommon.utils.theme.imageSize24
import com.tw.appcommon.utils.theme.spacing3
import com.tw.appcommon.utils.theme.spacing5
import com.tw.appcommon.utils.theme.spacing6
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun AppToast(toastModel: AppToastModel?) {
  val colorScheme = GetThemeColor()
  Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
    val animAlphaEnter = .05f
    AnimatedVisibility(
      visible = toastModel != null,
      enter =  slideInVertically(
        initialOffsetY = { it }
      ) + fadeIn(initialAlpha = animAlphaEnter),
      exit = slideOutVertically(
        targetOffsetY = { it }
      ) + fadeOut(targetAlpha = 0f)
    ) {
      AppToastView(
        message = toastModel?.message.orEmpty(),
        drawableIcon = toastModel?.drawableIcon,
        textColor = toastModel?.textColor ?: colorScheme.inverseOnSurface,
        backgroundColor = toastModel?.backgroundColor ?: colorScheme.inverseSurface
      )
    }
  }
}


@Composable
private fun AppToastView(
  message: String,
  drawableIcon: DrawableResource? = null,
  textColor: Color = colorTextBlack,
  backgroundColor: Color = colorTransparentBack,
) {
  val cardRadius = cornerRadius4
  val shape = RoundedCornerShape(
    topStart = cardRadius,
    topEnd = cardRadius
  )

  Box(
    modifier = Modifier.fillMaxWidth(),
    contentAlignment = Alignment.BottomEnd
  ) {
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .clip(shape)
        .background(backgroundColor),
      contentAlignment = Alignment.CenterStart
    ) {
      Row(
        modifier = Modifier
          .padding(
            top = spacing5,
            bottom = spacing5,
            start = spacing6,
            end = spacing5
          ),
        horizontalArrangement = Arrangement.spacedBy(spacing3)
      ) {
        drawableIcon?.let { imgRes ->
          Image(
            painter = painterResource(imgRes),
            contentDescription = "icon",
            contentScale = ContentScale.Crop,
            modifier = Modifier
              .width(imageSize24)
              .height(imageSize24)
          )
        }

        AppText(
          text = message,
          color = textColor
        )
      }
    }
  }
}