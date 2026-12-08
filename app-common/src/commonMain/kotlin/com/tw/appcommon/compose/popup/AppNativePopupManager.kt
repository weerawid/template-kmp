package com.tw.appcommon.compose.popup

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AppNativePopupManager {
  private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
  private val _nativePopup = MutableStateFlow<AppNativePopupModel?>(null)
  val nativePopup = _nativePopup.asStateFlow()

  fun showPopup(
    header: String,
    message: String,
    positiveButton: NativePopupButton,
    negativeButton: NativePopupButton? = null,
    cancelable: Boolean = false,
    onDismissListener: (()-> Unit)? = null
  ) {
    scope.launch {
      _nativePopup.value = AppNativePopupModel(
        header = header,
        message = message,
        positiveButtonText = positiveButton,
        negativeButtonText = negativeButton,
        cancelable = cancelable,
        onDismissListener = onDismissListener
      )
    }
  }

  fun onClickPositivePopup() {
    scope.launch {
      nativePopup.value?.positiveButtonText?.onClick?.invoke()
      _nativePopup.value = null
    }
  }

  fun onClickNegativePopup() {
    scope.launch {
      nativePopup.value?.negativeButtonText?.onClick?.invoke()
      _nativePopup.value = null
    }
  }

  fun dismiss() {
    scope.launch {
      nativePopup.value?.onDismissListener?.invoke()
      _nativePopup.value = null
    }
  }
}