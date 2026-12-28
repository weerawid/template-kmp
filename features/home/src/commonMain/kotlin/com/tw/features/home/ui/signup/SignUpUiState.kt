package com.tw.features.home.ui.signup

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.tw.appcommon.compose.edittext.EditTextPasswordConfig
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_email
import com.tw.appcommon.resources.ic_eye_close
import com.tw.appcommon.resources.ic_eye_open
import com.tw.appcommon.resources.ic_lock
import com.tw.appcommon.resources.ic_person
import com.tw.appcommon.utils.REGEX_EMAIL
import com.tw.appcommon.utils.view.edittext.EditTextStateHolder
import com.tw.appdata.libs.localize.Localize


@Stable
class SignUpUiState(

) {
  var localizeText by mutableStateOf(LocalizeText())
    private set

  val input: Input = Input()

  fun initialize() {
    localizeText = LocalizeText(
      labelHeaderTitle = Localize.get("signup_screen_header_title"),
      labelSubmitButton = Localize.get("signup_screen_form_submit_label"),
    )

    input.personName.apply {
      setViewLabel(Localize.get("signup_screen_form_full_name_label"))
      setViewDrawableStart(Res.drawable.ic_person)
    }

    input.email.apply {
      setViewLabel(Localize.get("signup_screen_form_email_label"))
      setViewDrawableStart(Res.drawable.ic_email)
    }

    input.password.apply {
      setViewLabel(Localize.get("signup_screen_form_password_label"))
      setViewDrawableStart(Res.drawable.ic_lock)
      setViewPasswordConfig(EditTextPasswordConfig(
        showPasswordLabel = Localize.get("common_show"),
        hidePasswordLabel = Localize.get("common_hide"),
        showPasswordDrawable = Res.drawable.ic_eye_open,
        hidePasswordDrawable = Res.drawable.ic_eye_close
      ))
    }

    input.passwordConfirm.apply {
      setViewLabel(Localize.get("signup_screen_form_confirm_password_label"))
      setViewDrawableStart(Res.drawable.ic_lock)
      setViewPasswordConfig(EditTextPasswordConfig(
        showPasswordLabel = Localize.get("common_show"),
        hidePasswordLabel = Localize.get("common_hide"),
        showPasswordDrawable = Res.drawable.ic_eye_open,
        hidePasswordDrawable = Res.drawable.ic_eye_close
      ))
    }
  }

  data class LocalizeText(
    val labelHeaderTitle: String = "",
    val labelSubmitButton: String = ""
  )

  @Stable
  class Input {
    val personName = EditTextStateHolder(
      initialValue = "",
      validator = { value ->
        return@EditTextStateHolder when {
          value.isEmpty() -> Localize.get("common_error_required")
          else -> null
        }
      }
    )

    val email = EditTextStateHolder(
      initialValue = "",
      validator = { value ->
        return@EditTextStateHolder when {
          value.isEmpty() -> Localize.get("common_error_required")
          !REGEX_EMAIL.toRegex().matches(value) -> Localize.get("common_error_invalid_email")
          else -> null
        }
      }
    )

    val password = EditTextStateHolder(
      initialValue = "",
      validator = { value ->
        return@EditTextStateHolder when {
          value.isEmpty() -> Localize.get("common_error_required")
          else -> null
        }
      }
    )

    val passwordConfirm = EditTextStateHolder(
      initialValue = "",
      validator = { value ->
        return@EditTextStateHolder when {
          value.isEmpty() -> Localize.get("common_error_required")
          else -> null
        }
      }
    )

//    val password: String = "",
//    val passwordConfirm: String = "",
//    val acceptConsent: Boolean = false,


  }

  sealed class State {
    data object Initialize: State()
    data object SignIn: State()
  }
}
