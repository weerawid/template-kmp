package com.tw.features.home.ui.signup

import com.tw.appcommon.common.base.BaseViewModel
import com.tw.appcommon.utils.network.connectivity.NetworkConnectivity
import com.tw.appdata.libs.cache.AppSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SignUpViewModel(
	private val networkConnectivity: NetworkConnectivity,
	private val appSession: AppSession
): BaseViewModel(){

	private val _uiState = MutableStateFlow(SignUpUiModel())
	val uiState = _uiState.asStateFlow()

	fun initialize() {

	}

	fun onPersonNameChange(value: String) {
		_uiState.update { state -> state.copy(input = state.input.copy(personName = value)) }
	}

	fun onEmailChange(value: String) {
		_uiState.update { state -> state.copy(input = state.input.copy(email = value)) }
	}

	fun onPasswordChange(value: String) {
		_uiState.update { state -> state.copy(input = state.input.copy(password = value)) }
	}

	fun onPasswordConfirmChange(value: String) {
		_uiState.update { state -> state.copy(input = state.input.copy(passwordConfirm = value)) }
	}

	fun onAcceptConsent(checked: Boolean) {
		_uiState.update { state -> state.copy(input = state.input.copy(acceptConsent = checked)) }
	}
}
