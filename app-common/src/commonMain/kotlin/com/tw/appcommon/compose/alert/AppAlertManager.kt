package com.tw.appcommon.compose.alert

import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.jetbrains.compose.resources.DrawableResource
import kotlin.time.Duration.Companion.milliseconds

class AppAlertManager {
  private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
  private val _alert = MutableStateFlow<AppAlertModel?>(null)
  val alert = _alert.asStateFlow()
  private var timer: Job? = null


  fun showAlert(message: String,
    durationMillis: Long = 2000L,
    drawableIcon: DrawableResource? = null,
    textColor: Color? = null,
    backgroundColor: Color? = null
  ) = showAlert(
    messages = listOf<String>(message),
    durationMillis = durationMillis,
    drawableIcon = drawableIcon,
    textColor = textColor,
    backgroundColor = backgroundColor
  )

  fun showAlert(
    messages: List<String>,
    durationMillis: Long = 2000L,
    drawableIcon: DrawableResource? = null,
    textColor: Color? = null,
    backgroundColor: Color? = null
  ) {
    scope.launch {
      timer?.cancel()
      _alert.value = AppAlertModel(
        messages = messages,
        drawableIcon = drawableIcon,
        textColor = textColor,
        backgroundColor = backgroundColor
      )
      timer = launch {
        delay(durationMillis.milliseconds)
        _alert.value = null
      }
    }
  }

  fun dismiss() {
    scope.launch {
      timer?.cancel()
      timer = null
      _alert.value = null
    }
  }
}