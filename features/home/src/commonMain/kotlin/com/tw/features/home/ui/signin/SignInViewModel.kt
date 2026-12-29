package com.tw.features.home.ui.signin

import androidx.lifecycle.viewModelScope
import androidx.navigation.navOptions
import com.tw.appcommon.common.base.BaseViewModel
import com.tw.appcommon.functional.language.LanguageEnum
import com.tw.appcommon.module.LanguageManager
import com.tw.appcommon.module.ThemeManager
import com.tw.appcommon.module.ThemeMode
import com.tw.appcommon.utils.network.connectivity.NetworkConnectivity
import com.tw.appdata.libs.cache.AppSession
import com.tw.appdata.libs.localize.Localize
import com.tw.appdomain.usecase.ChangeLanguageParams
import com.tw.appdomain.usecase.ChangeLanguageUseCase
import com.tw.features.home.ui.home.HomeRoute
import com.tw.features.home.ui.signup.SignUpRoute
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.launch

class SignInViewModel(
	private val networkConnectivity: NetworkConnectivity,
	private val appSession: AppSession,
	languageManager: LanguageManager,
	private val themeManager: ThemeManager,
	private val changeLanguageUseCase: ChangeLanguageUseCase
): BaseViewModel(){

	val uiState = SignInUiState()
	val language = languageManager.locale
	val themeMode = themeManager.themeMode
	private val _changingLanguage = MutableStateFlow(false)
	val changingLanguage = _changingLanguage.asStateFlow()
	private val _languageChangeFailed = MutableStateFlow(false)
	val languageChangeFailed = _languageChangeFailed.asStateFlow()

	init {
		viewModelScope.launch {
			Localize.current.collect { uiState.initialize() }
		}
	}

	fun initialize(userHash: String?) {
		if (userHash != null) {
			navigateToHomeScreen()
		}
	}

	fun onClickChangeLanguage(language: LanguageEnum) {
		if (_changingLanguage.value || language == this.language.value) return
		_changingLanguage.value = true
		_languageChangeFailed.value = false
		viewModelScope.launch {
			changeLanguageUseCase.build(ChangeLanguageParams(locale = language.code))
				.catch { _languageChangeFailed.value = true }
				.onCompletion { _changingLanguage.value = false }
				.collect()
		}
	}

	fun onChangeTheme(mode: ThemeMode) {
		themeManager.setTheme(mode)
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
