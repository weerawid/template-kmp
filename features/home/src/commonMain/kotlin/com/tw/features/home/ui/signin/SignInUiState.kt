package com.tw.features.home.ui.signin

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.tw.appcommon.compose.button.FlagItem
import com.tw.appcommon.compose.edittext.EditTextPasswordConfig
import com.tw.appcommon.functional.language.LanguageEnum
import com.tw.appcommon.module.ThemeMode
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_email
import com.tw.appcommon.resources.ic_eye_close
import com.tw.appcommon.resources.ic_eye_open
import com.tw.appcommon.resources.ic_flag_en
import com.tw.appcommon.resources.ic_flag_th
import com.tw.appcommon.resources.ic_lock
import com.tw.appcommon.resources.ic_theme_dark
import com.tw.appcommon.resources.ic_theme_light
import com.tw.appcommon.resources.ic_theme_system
import com.tw.appcommon.utils.view.button.FlagButtonStateHolder
import com.tw.appcommon.utils.view.edittext.EditTextStateHolder
import com.tw.appdata.libs.localize.Localize

@Stable
class SignInUiState {
  var localizeText by mutableStateOf(LocalizeText())
    private set

  val input = Input()

  fun initView() {
    input.username.setViewDrawableStart(Res.drawable.ic_email)
    input.password. setViewDrawableStart(Res.drawable.ic_lock)
  }

  fun initLocalize() {
    localizeText = LocalizeText(
      labelHeaderTitle = Localize.get("common_app_name"),
      labelHeaderDesc = Localize.get("signin_screen_hero_tagline_desc"),
      labelForgotLabel = Localize.get("signin_screen_form_forgot_password_label"),
      labelForgotHyperLink = Localize.get("signin_screen_signup_link_label"),
      labelSignInButton = Localize.get("signin_screen_form_submit_label"),
    )

    input.username.setViewLabel(Localize.get("signin_screen_form_email_label"))
    input.password.apply {
      setViewLabel(Localize.get("signin_screen_form_password_label"))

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

  fun setLanguage(languageEnum: LanguageEnum) {
    val languageList = getLanguageFlagList()
    input.language.apply {
      val default = LanguageEnum.TH
      setViewFlagSelected(languageList.find { i -> i.tag == languageEnum.code } ?: FlagItem(
        tag = default.code,
        label = default.name,
        drawable = when(default) {
          LanguageEnum.TH -> Res.drawable.ic_flag_th
          LanguageEnum.EN -> Res.drawable.ic_flag_en
        },
        isCrop = true,
        contentDescription = default.name
      ))
      setViewFlagList(languageList)
    }
  }

  fun setTheme(theme: ThemeMode) {
    val themeList = getThemeFlagList()
    input.theme.apply {
      val default = ThemeMode.SYSTEM
      setViewFlagSelected(themeList.find { i -> i.tag == theme.name } ?: FlagItem(
        tag = default.name,
        label = default.name,
        drawable = when(default) {
          ThemeMode.SYSTEM -> Res.drawable.ic_theme_system
          ThemeMode.DARK -> Res.drawable.ic_theme_dark
          ThemeMode.LIGHT -> Res.drawable.ic_theme_light
        },
        contentDescription = default.name
      ))
      setViewFlagList(themeList)
    }
  }

  data class LocalizeText(
    val labelHeaderTitle: String = "",
    val labelHeaderDesc: String = "",
    val labelUsernameInput: String = "",
    val labelPasswordInput: String = "",
    val labelForgotLabel: String = "",
    val labelForgotHyperLink: String = "",
    val labelSignInButton: String = "",
  )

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

    val language = FlagButtonStateHolder()
    val theme = FlagButtonStateHolder()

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

  private fun getLanguageFlagList(): List<FlagItem> {
    return LanguageEnum.entries.map { enum ->
      FlagItem(
        tag = enum.code,
        label = enum.name,
        drawable = when(enum) {
          LanguageEnum.TH -> Res.drawable.ic_flag_th
          LanguageEnum.EN -> Res.drawable.ic_flag_en
        },
        isCrop = true,
        contentDescription = enum.name
      )
    }
  }

  private fun getThemeFlagList(): List<FlagItem> {
    return ThemeMode.entries.map { enum ->
      FlagItem(
        tag = enum.name,
        label = enum.name,
        drawable = when(enum) {
          ThemeMode.SYSTEM -> Res.drawable.ic_theme_system
          ThemeMode.DARK -> Res.drawable.ic_theme_dark
          ThemeMode.LIGHT -> Res.drawable.ic_theme_light
        },
        contentDescription = enum.name
      )
    }
  }

  sealed class State {
    data object Initialize: State()
    data object SignIn: State()
  }
}


