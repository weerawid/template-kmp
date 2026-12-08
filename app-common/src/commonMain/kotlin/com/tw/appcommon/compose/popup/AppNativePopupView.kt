package com.tw.appcommon.compose.popup

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.tw.appcommon.compose.button.AppButton
import com.tw.appcommon.compose.button.ButtonType
import com.tw.appcommon.compose.text.AppText
import com.tw.appcommon.utils.theme.*
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun AppNativePopup(manager: AppNativePopupManager, nativePopup: AppNativePopupModel?) {
  val modifier by remember(nativePopup) {
    mutableStateOf(
      if (nativePopup == null || !nativePopup.cancelable) {
        Modifier.fillMaxSize()
      } else {
        Modifier
          .fillMaxSize()
          .clickable(
            enabled = true,
            onClickLabel = "",
            onClick = { manager.dismiss() },
            indication = null,
            interactionSource = MutableInteractionSource()
          )
      }
    )
  }

  Box(
    modifier = modifier,
    contentAlignment = Alignment.Center
  ) {
    AnimatedVisibility(
      visible = nativePopup != null,
      enter =  scaleIn() + expandVertically(expandFrom = Alignment.CenterVertically),
      exit = scaleOut() + shrinkVertically(shrinkTowards = Alignment.CenterVertically)
    ) {
      CustomNativePopup(
        header = nativePopup?.header.orEmpty(),
        message = nativePopup?.message.orEmpty(),
        positiveButton = NativePopupButton(
          text = nativePopup?.positiveButtonText?.text.orEmpty(),
          onClick = manager::onClickPositivePopup
        ),
        negativeButton = NativePopupButton(
          text = nativePopup?.negativeButtonText?.text.orEmpty(),
          onClick = manager::onClickNegativePopup
        )
      )
    }
  }
}

/**
 * -------------- View --------------
 */


@Composable
fun CustomNativePopup(
  header: String,
  message: String,
  positiveButton: NativePopupButton,
  negativeButton: NativePopupButton? = null,
) {
  val colorScheme = GetThemeColor()

  Card(
    modifier = Modifier
      .padding(horizontal = spacing7)
      .fillMaxWidth(),
    colors = CardColors(
      containerColor = colorScheme.surface,
      contentColor = colorScheme.onSurface,
      disabledContainerColor = colorTransparentBack,
      disabledContentColor = colorTransparentBack
    ),
    elevation = CardDefaults.elevatedCardElevation(
      defaultElevation = elevation3
    ),
    shape = RoundedCornerShape(cornerRadius3)
  ) {
    Column(
      modifier = Modifier
        .padding(spacing4),
      verticalArrangement = Arrangement.spacedBy(spacing1)
    ) {
      NativePopupHeader(header = header)
      HorizontalDivider()
      NativePopupMessage(message = message)
      Spacer(modifier = Modifier.size(spacing3))
      NativePopupBottom(
        positiveButtonText = positiveButton,
        negativeButtonText = negativeButton
      )
    }
  }
}

@Composable
private fun NativePopupHeader(
  header: String
) {
  Box(
    modifier = Modifier
      .padding(bottom = spacing2, top = spacing2)
  ) {
    AppText(
      text = header,
      fontSize = textSizeH3,
      fontWeight = FontWeight.Bold
    )
  }
}

@Composable
private fun NativePopupMessage(
  message: String
) {
  Box(
    modifier = Modifier
      .padding(top = spacing2)
  ) {
    AppText(
      text = message,
      maxLines = 3,
      fontSize = textSizeBody,
      fontWeight = FontWeight.Thin
    )
  }
}

@Composable
private fun NativePopupBottom(
  positiveButtonText: NativePopupButton,
  negativeButtonText: NativePopupButton? = null,
) {
  Box(
    modifier = Modifier
      .padding(top = spacing2)
  ) {
    Row {
      negativeButtonText?.also {
        Column(modifier = Modifier.weight(1f)) {
          AppButton(
            type = ButtonType.OUTLINED,
            label = negativeButtonText.text,
            onClick = negativeButtonText.onClick
          )
        }
      }

      Column(modifier = Modifier.weight(1f)) {
        AppButton(label = positiveButtonText.text, onClick = positiveButtonText.onClick)
      }
    }
  }
}

@Composable
@Preview
fun Preview() {
  val colorScheme = GetThemeColor()

  Box(
    modifier = Modifier
      .background(colorScheme.background)
      .fillMaxSize(),
    contentAlignment = Alignment.Center
  ) {
    CustomNativePopup(
      header =  "ข้อความตัวอย่างสำหรับแสดงผลใน Preview ",
      message =  "ข้อความตัวอย่างสำหรับแสดงผลใน Preview ",
      positiveButton = NativePopupButton("Confirm") {
      }
    )
  }
}