package com.tw.features.home.ui.signin

import androidx.lifecycle.viewModelScope
import androidx.navigation.navOptions
import com.tw.appcommon.common.base.BaseViewModel
import com.tw.appcommon.utils.network.connectivity.NetworkConnectivity
import com.tw.appdata.libs.cache.AppSession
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

	val uiState = SignInUiState()

	fun initialize(userHash: String?) {
		if (userHash != null) {
			navigateToHomeScreen()
		} else {
			uiState.initialize()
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
