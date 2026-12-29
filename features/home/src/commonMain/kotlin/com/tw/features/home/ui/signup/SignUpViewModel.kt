package com.tw.features.home.ui.signup

import androidx.lifecycle.viewModelScope
import com.tw.appcommon.common.base.BaseViewModel
import com.tw.appcommon.utils.REGEX_EMAIL
import com.tw.appcommon.utils.network.connectivity.NetworkConnectivity
import com.tw.appdata.libs.cache.AppSession
import com.tw.appdata.libs.localize.Localize
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignUpViewModel(
	private val networkConnectivity: NetworkConnectivity,
	private val appSession: AppSession
): BaseViewModel(){

	val uiState = SignUpUiState()

	init {
		viewModelScope.launch {
			Localize.current.collect { uiState.initialize() }
		}
	}

	fun onClickSignUpButtonListener() {
//		if (validate()) {
//
//		}
	}

//	private fun validate(): Boolean {
//		val state = _uiState.value
//		val isAcceptConsent = state.input.acceptConsent
//
//		return isAcceptConsent
//	}
//
//	fun onPersonNameChange(value: String) {
//		_uiState.update { state -> state.copy(input = state.input.copy(personName = value)) }
//	}
//
//	fun onEmailChange(value: String) {
//		_uiState.update { state ->
//			val error = when {
//				value.isEmpty() -> null
//				!REGEX_EMAIL.matches(value) -> "Test"
//				else -> null
//			}
//			state.copy(
//				input = state.input.copy(email = value),
//				element = state.element.copy(emailError = error)
//			)
//		}
//	}
//
//	fun onPasswordChange(value: String) {
//		_uiState.update { state -> state.copy(input = state.input.copy(password = value)) }
//	}
//
//	fun onPasswordConfirmChange(value: String) {
//		_uiState.update { state -> state.copy(input = state.input.copy(passwordConfirm = value)) }
//	}
//
//	fun onAcceptConsent(checked: Boolean) {
//		_uiState.update { state -> state.copy(input = state.input.copy(acceptConsent = checked)) }
//	}
}
