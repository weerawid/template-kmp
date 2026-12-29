package com.tw.appcommon.common.base

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tw.appcommon.compose.alert.AppAlertManager
import com.tw.appcommon.compose.navigator.AppNavigatorManager
import com.tw.appcommon.compose.popup.AppNativePopupManager
import com.tw.appcommon.compose.popup.NativePopupButton
import com.tw.appcommon.compose.toast.AppToastManager
import com.tw.appcommon.utils.network.connectivity.NetworkConnectivity
import com.tw.appcommon.utils.network.connectivity.NetworkConnectivityListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.DrawableResource
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

abstract class BaseViewModel: ViewModel(), KoinComponent {

	val toastManager: AppToastManager by inject()
	val alertManager: AppAlertManager by inject()
	val nativePopupManager: AppNativePopupManager by inject()
	val navigator: AppNavigatorManager by inject()

	private val _isLoading = MutableStateFlow(false)
	val isLoading = _isLoading.asStateFlow()

	protected fun <T> Flow<T>.withLoading(): Flow<T> =
		onStart { _isLoading.value = true }
			.onCompletion { _isLoading.value = false }

	fun navigateBack() {
		viewModelScope.launch {
			navigator.back()
		}
	}

	fun shortToast(message: String) {
		showToast(
			message,
			TOAST_LENGTH_SHORT
		)
	}

	fun longToast(message: String) {
		showToast(
			message,
			TOAST_LENGTH_LONG
		)
	}

	fun networkConnectivityListener(network: NetworkConnectivity) = callbackFlow {
		val listener = object : NetworkConnectivityListener {
				override fun onConnectedListener() { trySend(true) }
				override fun onDisconnectedListener() { trySend(false) }
		}
		network.setNetworkConnectivityListener(listener)
		network.startListener()
		awaitClose { network.stopListener() }
	}

	fun showNativePopup(
		header: String,
		message: String,
		positiveButton: NativePopupButton,
		negativeButton: NativePopupButton? = null,
		cancelable: Boolean = false,
		onDismissListener: (()-> Unit)? = null
	) {
		nativePopupManager.showPopup(
			header = header,
			message = message,
			positiveButton = positiveButton,
			negativeButton = negativeButton,
			cancelable = cancelable,
			onDismissListener = onDismissListener
		)
	}

	fun dismissNativePopup() {
		nativePopupManager.dismiss()
	}

	fun showAlert(
		message: String,
		drawableIcon: DrawableResource? = null,
		textColor: Color? = null,
		backgroundColor: Color? = null
	) = showAlert(
		messages = listOf(message),
		drawableIcon = drawableIcon,
		textColor = textColor,
		backgroundColor = backgroundColor
	)

	fun showAlert(
		messages: List<String>,
		drawableIcon: DrawableResource? = null,
		textColor: Color? = null,
		backgroundColor: Color? = null
	) {
		alertManager.showAlert(
			messages = messages,
			durationMillis = ALERT_COUNTDOWN_SHORT,
			drawableIcon = drawableIcon,
			textColor = textColor,
			backgroundColor = backgroundColor
		)
	}

	/**
	 * Private Function
	 */

	private fun showToast(message: String, toastType: Int) {
		val toastCountdownTime = when (toastType) {
			TOAST_LENGTH_LONG -> TOAST_COUNTDOWN_LONG
			else -> TOAST_COUNTDOWN_SHORT
		}
		toastManager.showToast(message, toastCountdownTime)
	}

	companion object {
		private const val ALERT_COUNTDOWN_SHORT = 4000L

		private const val TOAST_COUNTDOWN_SHORT = 2000L
		private const val TOAST_COUNTDOWN_LONG = 4000L
		private const val TOAST_LENGTH_LONG = 1
		private const val TOAST_LENGTH_SHORT = 1
	}
}