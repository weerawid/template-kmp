package com.tw.appcommon.compose.button

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_flag_en
import com.tw.appcommon.resources.ic_flag_th
import com.tw.appcommon.utils.theme.cornerRadius1
import com.tw.appcommon.utils.view.button.FlagButtonStateHolder
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview


data class FlagItem(
  val tag: String,
  val label: String,
  val drawable: DrawableResource,
  val isCrop: Boolean = false,
  val enabled: Boolean = true,
  val active: Boolean = true,
  val contentDescription: String? = null
)

@Composable
fun AppFlagButton(
  state: FlagButtonStateHolder,
  onSelectedListener: ((FlagItem) -> Unit) = {  }
) {
  AppFlagButton(
    flagSelected = state.selected ?: state.flagList?.firstOrNull(),
    flagList = state.flagList ?: listOf(),
    enabled = state.isEnabled,
    onSelectedListener = onSelectedListener
  )
}

@Composable
fun AppFlagButton(
  flagSelected: FlagItem?,
  flagList: List<FlagItem>?,
  enabled: Boolean = true,
  onSelectedListener: ((FlagItem) -> Unit) = {  }
) {
  var expanded by remember { mutableStateOf(false) }

  AnimatedVisibility(visible = flagSelected != null && flagList?.isNotEmpty() == true,) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
    ) {
      if (flagSelected == null) return@Row
      FlagButton(
        flagItem = flagSelected,
        enabled = enabled,
        onClick = { expanded = !expanded }
      )

      AnimatedVisibility(
        visible = expanded,
        enter = expandHorizontally(
          expandFrom = Alignment.Start,
          animationSpec = tween(250),
        ) + fadeIn(tween(200)),
        exit = shrinkHorizontally(
          shrinkTowards = Alignment.Start,
          animationSpec = tween(250),
        ) + fadeOut(tween(150)),
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
        ) {
          flagList
            ?.filterNot { it.tag == flagSelected.tag }
            ?.forEach { item ->
              VerticalDivider(
                modifier = Modifier.height(20.dp),
                color = MaterialTheme.colorScheme.outlineVariant,
              )

              FlagButton(
                flagItem = item,
                enabled = enabled,
                onClick = {
                  expanded = false
                  onSelectedListener.invoke(item)
                }
              )
            }
        }
      }
    }
  }
}

@Composable
private fun FlagButton(
  flagItem: FlagItem,
  enabled: Boolean,
  onClick: (() -> Unit)
) {
  IconButton(
    onClick = onClick,
    enabled = enabled,
    modifier = Modifier.size(48.dp),
  ) {
    Image(
      painter = painterResource(flagItem.drawable),
      contentDescription = flagItem.contentDescription,
      modifier = Modifier
        .size(26.dp)
        .run {
          if (flagItem.isCrop) {
            this.clip(CircleShape).scale(1.5f)
          } else {
            this.clip(RoundedCornerShape(cornerRadius1)).scale(1f)
          }
        },
      contentScale = ContentScale.Crop,
    )
  }
}

@Composable
@Preview(showBackground = true)
fun PreviewAppButton() {
  val itemFlag = listOf(
    FlagItem(
      tag = "1",
      label = "test",
      drawable = Res.drawable.ic_flag_th,
      contentDescription = ""
    ),
    FlagItem(
      tag = "2",
      label = "test",
      drawable = Res.drawable.ic_flag_en,
      contentDescription = ""
    )
  )

  AppFlagButton(
    flagSelected = itemFlag[1],
    flagList = itemFlag,
    enabled = true,
    onSelectedListener = {

    }
  )
}
