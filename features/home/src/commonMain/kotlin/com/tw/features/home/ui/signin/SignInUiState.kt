package com.tw.features.home.ui.signin

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.tw.appcommon.compose.edittext.EditTextPasswordConfig
import com.tw.appcommon.module.ThemeMode
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_email
import com.tw.appcommon.resources.ic_eye_close
import com.tw.appcommon.resources.ic_eye_open
import com.tw.appcommon.resources.ic_lock
import com.tw.appcommon.utils.view.edittext.EditTextStateHolder
import com.tw.appdata.libs.localize.Localize

@Stable
class SignInUiState {
  var localizeText by mutableStateOf(LocalizeText())
    private set

  val input = Input()

  fun initialize() {
    localizeText = LocalizeText(
      labelHeaderTitle = Localize.get("common_app_name"),
      labelHeaderDesc = Localize.get("signin_screen_hero_tagline_desc"),
      labelForgotLabel = Localize.get("signin_screen_form_forgot_password_label"),
      labelForgotHyperLink = Localize.get("signin_screen_signup_link_label"),
      labelSignInButton = Localize.get("signin_screen_form_submit_label"),
      themeSystem = Localize.get("common_theme_system_label"),
      themeLight = Localize.get("common_theme_light_label"),
      themeDark = Localize.get("common_theme_dark_label"),
      languageError = Localize.get("common_language_switch_error")
    )

    input.username.apply {
      setViewLabel(Localize.get("signin_screen_form_email_label"))
      setViewDrawableStart(Res.drawable.ic_email)
    }
    input.password.apply {
      setViewLabel(Localize.get("signin_screen_form_password_label"))
      setViewDrawableStart(Res.drawable.ic_lock)
      setViewPasswordConfig(EditTextPasswordConfig(
        showPasswordLabel = Localize.get("common_show"),
        hidePasswordLabel = Localize.get("common_hide"),
        showPasswordDrawable = Res.drawable.ic_eye_open,
        hidePasswordDrawable = Res.drawable.ic_eye_close
      ))
    }
    if (input.username.errorMessage != null) input.username.validate()
    if (input.password.errorMessage != null) input.password.validate()
  }

  data class LocalizeText(
    val labelHeaderTitle: String = "",
    val labelHeaderDesc: String = "",
    val labelUsernameInput: String = "",
    val labelPasswordInput: String = "",
    val labelForgotLabel: String = "",
    val labelForgotHyperLink: String = "",
    val labelSignInButton: String = "",
    val themeSystem: String = "",
    val themeLight: String = "",
    val themeDark: String = "",
    val languageError: String = ""
  ) {
    fun themeLabel(mode: ThemeMode): String = when (mode) {
      ThemeMode.SYSTEM -> themeSystem
      ThemeMode.LIGHT -> themeLight
      ThemeMode.DARK -> themeDark
    }
  }

  @Stable
  class Input {
    val username = EditTextStateHolder(
      initialValue = "",
      validator = { value ->
        return@EditTextStateHolder when {
          value.isEmpty() -> Localize.get("signin_screen_form_email_label")
          else -> null
        }
      }
    )

    val password = EditTextStateHolder(
      initialValue = "",
      validator = { value ->
        return@EditTextStateHolder when {
          value.isEmpty() -> Localize.get("signin_screen_form_forgot_password_label")
          else -> null
        }
      }
    )

    fun validate(): Boolean {
      val usernameValid = username.validate()
      val passwordValid = password.validate()

      return usernameValid && passwordValid
    }

    fun reset() {
      username.reset()
      password.reset()
    }
  }

  sealed class State {
    data object Initialize: State()
    data object SignIn: State()
  }
}
