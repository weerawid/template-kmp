package com.tw.features.home.ui.auth

import androidx.lifecycle.viewModelScope
import androidx.navigation.navOptions
import com.tw.appcommon.common.base.BaseViewModel
import com.tw.appcommon.resources.*
import com.tw.appcommon.utils.network.connectivity.NetworkConnectivity
import com.tw.appdata.libs.cache.AppSession
import com.tw.features.home.ui.home.HomeRoute
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString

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
			viewModelScope.launch {
				_uiState.update { state ->
					state.copy(
						state = AuthUiModel.State.SignIn,
						label = state.label.copy(
							labelHeaderTitle = getString(Res.string.auth_screen_header_title),
							labelHeaderDesc = getString(Res.string.auth_screen_header_desc),
							labelUser = getString(Res.string.auth_screen_label_user),
							labelPass = getString(Res.string.auth_screen_label_pass),
							labelForgotPassword = getString(Res.string.auth_screen_action_forgot_password),
							labelShowPassword = getString(Res.string.common_show),
							labelHidePassword = getString(Res.string.common_hide),
							labelSignInButton = getString(Res.string.auth_screen_action_sign_in)
						),
						info = state.info.copy(
							applicationName = appSession.applicationName.value.get().orEmpty()
						)
					)
				}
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
