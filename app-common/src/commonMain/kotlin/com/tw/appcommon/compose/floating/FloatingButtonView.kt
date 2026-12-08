package com.tw.appcommon.compose.floating

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.tw.appcommon.utils.theme.GetThemeColor
import com.tw.appcommon.utils.theme.cornerRadius3
import kotlin.math.roundToInt

@Composable
fun FloatingActionButtonDragger(
  modifier: Modifier = Modifier,
  containerColor: Color? = null,
  sharp: Shape? = null,
  onClick: (() -> Unit)? = null,
  content: @Composable (() -> Unit)
) {
  val color = GetThemeColor()

  BoxWithConstraints(
    modifier = modifier
      .statusBarsPadding()
  ) {
    val maxX = maxWidth.value.dp
    val maxY = maxHeight.value.dp
    var isDragging by remember { mutableStateOf(false) }
    val density = LocalDensity.current
    val fabSize = 56.dp
    val margin = 16.dp

    val minOffset = with(density) { margin.toPx() }
    val maxOffsetX = with(density) { (maxX - fabSize - margin).toPx() }
    val maxOffsetY = with(density) { (maxY - fabSize - margin).toPx() }

    var offsetX by rememberSaveable { mutableFloatStateOf(maxOffsetX) }
    var offsetY by rememberSaveable { mutableFloatStateOf(maxOffsetY) }

    val displayedOffsetX by animateFloatAsState(
      targetValue = offsetX,
      animationSpec = if (isDragging) {
        snap()
      } else {
        tween(durationMillis = 250)
      },
      label = "fabOffsetX",
    )

    FloatingActionButton(
      containerColor = containerColor ?: color.secondary,
      shape = sharp ?: RoundedCornerShape(cornerRadius3),
      modifier = Modifier
        .statusBarsPadding()
        .offset {
          IntOffset(
            displayedOffsetX.roundToInt(),
            offsetY.roundToInt(),
          )
        }
        .pointerInput(Unit) {
          detectDragGestures(
            onDragStart = {
              isDragging = true
            },
            onDragEnd = {
              val middleX = (minOffset + maxOffsetX) / 2f
              offsetX = if (offsetX < middleX) minOffset else maxOffsetX
              isDragging = false
            },
            onDrag = { change, dragAmount ->
              change.consume()
              offsetX = (offsetX + dragAmount.x).coerceIn(minOffset, maxOffsetX)
              offsetY = (offsetY + dragAmount.y).coerceIn(minOffset, maxOffsetY)
            },
          )
        },
      onClick = { onClick?.invoke() }
    ) {
      content.invoke()
    }
  }
}