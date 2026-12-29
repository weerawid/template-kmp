package com.tw.features.home.ui.signin

import androidx.lifecycle.viewModelScope
import androidx.navigation.navOptions
import com.tw.appcommon.common.base.BaseViewModel
import com.tw.appcommon.functional.language.LanguageEnum
import com.tw.appcommon.module.LanguageManager
import com.tw.appcommon.module.ThemeManager
import com.tw.appcommon.module.ThemeMode
import com.tw.appdata.libs.localize.Localize
import com.tw.appdomain.usecase.localize.ChangeLanguageParams
import com.tw.appdomain.usecase.localize.ChangeLanguageUseCase
import com.tw.features.home.ui.home.HomeRoute
import com.tw.features.home.ui.signup.SignUpRoute
import kotlinx.coroutines.launch

class SignInViewModel(
	private val languageManager: LanguageManager,
	private val themeManager: ThemeManager,
	private val changeLanguageUseCase: ChangeLanguageUseCase
): BaseViewModel(){

	val uiState = SignInUiState()
	val themeMode = themeManager.themeMode

	init {
		uiState.initView()
		uiState.setLanguage(languageManager.locale.value)
		viewModelScope.launch {
			languageManager.locale.collect { lang ->
				uiState.initLocalize()
				uiState.setLanguage(lang)
			}
		}

		viewModelScope.launch {
			themeManager.themeMode.collect { theme ->
				uiState.setTheme(theme)
			}
		}
	}

	fun initialize(userHash: String?) {
		if (userHash != null) {
			navigateToHomeScreen()
		}
	}

	fun onClickChangeLanguage(language: LanguageEnum) {
		if (isLoading.value || language == languageManager.locale.value) return
		viewModelScope.launch {
			changeLanguageUseCase.build(ChangeLanguageParams(locale = language.code))
				.withLoading()
				.collect { pack ->
					Localize.setSession(pack)
					languageManager.setLocale(pack.locale)
				}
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

	fun onClickSignUpListener() {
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
