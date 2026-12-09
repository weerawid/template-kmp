package com.tw.features.home.ui.auth

import androidx.lifecycle.viewModelScope
import androidx.navigation.NavOptions
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.navOptions
import com.tw.appcommon.common.base.BaseViewModel
import com.tw.appcommon.utils.network.connectivity.NetworkConnectivity
import com.tw.appdata.libs.cache.AppSession
import com.tw.appdata.libs.localize.Localize
import com.tw.features.home.ui.home.HomeRoute
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class AuthViewModel(
	private val networkConnectivity: NetworkConnectivity,
	private val appSession: AppSession
): BaseViewModel(){

	private val _uiState = MutableStateFlow(AuthUiModel())
	val uiState = _uiState.asStateFlow()

	fun initialize(userHash: String?) {
		if (userHash != null) {
			navigateToHome()
		} else {
			_uiState.update { state ->
				state.copy(
					state = AuthUiModel.State.SignIn,
					label = state.label.copy(
						labelHeaderTitle = Localize.get("auth_screen_header_title"),
						labelHeaderDesc = Localize.get("auth_screen_header_desc"),
						labelUser = Localize.get("auth_screen_label_user"),
						labelPass = Localize.get("auth_screen_label_pass"),
						labelForgotPassword = Localize.get("auth_screen_action_forgot_password"),
						labelShowPassword = Localize.get("common_show"),
						labelHidePassword = Localize.get("common_hide"),
						labelSignInButton = Localize.get("auth_screen_action_sign_in")
					),
					info = state.info.copy(
						applicationName = appSession.applicationName.value.get().orEmpty()
					)
				)
			}
		}
	}

	fun onClickButtonSignInListener() {
//		authSignInUseCase.execute(
//			AuthSignInParams(
//				username = "username",
//				password = "password"
//			)
//		)
//			.onStart { println("onStart") }
//			.onCompletion { println("onCompletion") }
//			.catch { e -> println("catch: ${e.message}") }
//			.onEach { println("onEach") }
//			.launchIn(viewModelScope)
	}

	fun onClickForgotPasswordListener() {

	}

	fun onUsernameChange(value: String) {
		_uiState.update { state -> state.copy(input = state.input.copy(username = value)) }
	}

	fun onPasswordChange(value: String) {
		_uiState.update { state -> state.copy(input = state.input.copy(password = value)) }
	}

	private fun navigateToHome() {
		viewModelScope.launch {
			navigator.navigate(HomeRoute, options = navOptions {
				popUpTo(0) {
					inclusive = true
				}
				launchSingleTop = true
			})
		}
	}
}
