package com.tw.appcommon.compose.popup

data class AppNativePopupModel(
    val header: String,
    val message: String,
    val positiveButtonText: NativePopupButton,
    val negativeButtonText: NativePopupButton? = null,
    val cancelable: Boolean = true,
    val onDismissListener: (() -> Unit)? = null,
)

data class NativePopupButton(
    val text: String,
    val onClick: () -> Unit
)
