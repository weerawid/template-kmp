package com.tw.appcommon.compose.toast

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.time.Duration.Companion.milliseconds

class AppToastManager {
  private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
  private val _toast = MutableStateFlow<AppToastModel?>(null)
  val toast = _toast.asStateFlow()
  private var timer: Job? = null

  fun showToast(message: String, durationMillis: Long = 2000L) {
    scope.launch {
      timer?.cancel()
      _toast.value = AppToastModel(message)
      timer = launch {
        delay(durationMillis.milliseconds)
        _toast.value = null
      }
    }
  }

  fun dismiss() {
    scope.launch {
      timer?.cancel()
      timer = null
      _toast.value = null
    }
  }
}