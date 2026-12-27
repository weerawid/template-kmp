package com.tw.features.home.ui.signin

import androidx.lifecycle.viewModelScope
import androidx.navigation.navOptions
import com.tw.appcommon.common.base.BaseViewModel
import com.tw.appcommon.utils.network.connectivity.NetworkConnectivity
import com.tw.appdata.libs.cache.AppSession
import com.tw.appdata.libs.localize.Localize
import com.tw.features.home.ui.home.HomeRoute
import com.tw.features.home.ui.signup.SignUpRoute
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignInViewModel(
	private val networkConnectivity: NetworkConnectivity,
	private val appSession: AppSession
): BaseViewModel(){

	private val _uiState = MutableStateFlow(SignInUiModel())
	val uiState = _uiState.asStateFlow()

	fun initialize(userHash: String?) {
		if (userHash != null) {
			navigateToHomeScreen()
		} else {
			viewModelScope.launch {
				_uiState.update { state ->
					state.copy(
						state = SignInUiModel.State.SignIn,
						label = state.label.copy(
							labelHeaderTitle = Localize.get("common_app_name"),
							labelHeaderDesc = Localize.get("signin_screen_hero_tagline_desc"),
							labelUser = Localize.get("signin_screen_form_email_label"),
							labelPass = Localize.get("signin_screen_form_password_label"),
							labelForgotLabel = Localize.get("signin_screen_form_forgot_password_label"),
							labelForgotHyperLink = Localize.get("signin_screen_signup_link_label"),
							labelShowPassword = Localize.get("common_show"),
							labelHidePassword = Localize.get("common_hide"),
							labelSignInButton = Localize.get("signin_screen_form_submit_label")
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
//		signInUseCase.execute(
//			SignInParams(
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
		navigateToSignUpScreen()
	}

	fun onUsernameChange(value: String) {
		_uiState.update { state -> state.copy(input = state.input.copy(username = value)) }
	}

	fun onPasswordChange(value: String) {
		_uiState.update { state -> state.copy(input = state.input.copy(password = value)) }
	}

	private fun navigateToSignUpScreen() {
		viewModelScope.launch {
			navigator.navigate(SignUpRoute)
		}
	}

	private fun navigateToHomeScreen() {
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
