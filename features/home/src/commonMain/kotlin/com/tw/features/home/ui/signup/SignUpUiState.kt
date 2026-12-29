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
import com.tw.appcommon.utils.REGEX_HAS_ENGLISH_LOWER
import com.tw.appcommon.utils.REGEX_HAS_ENGLISH_UPPER
import com.tw.appcommon.utils.REGEX_HAS_NUMBER
import com.tw.appcommon.utils.getAllowSpecialCharacter
import com.tw.appcommon.utils.hasSpecialCharacter
import com.tw.appcommon.utils.view.InputStateHolder
import com.tw.appcommon.utils.view.button.ButtonStateHolder
import com.tw.appcommon.utils.view.edittext.EditTextStateHolder
import com.tw.appdata.libs.localize.Localize


@Stable
class SignUpUiState {
  var localizeText by mutableStateOf(LocalizeText())
    private set

  val input: Input = Input()

  fun initialize() {
    input.personName.setViewDrawableStart(Res.drawable.ic_person)
    input.email.setViewDrawableStart(Res.drawable.ic_email)
    input.password.setViewDrawableStart(Res.drawable.ic_lock)
    input.passwordConfirm.setViewDrawableStart(Res.drawable.ic_lock)

    localizeText = LocalizeText(
      labelHeaderTitle = Localize.get("signup_screen_header_title"),
      labelSubmitButton = Localize.get("signup_screen_form_submit_label"),
    )

    input.personName.setViewLabel(Localize.get("signup_screen_form_full_name_label"))
    input.email.setViewLabel(Localize.get("signup_screen_form_email_label"))
    input.password.setViewLabel(Localize.get("signup_screen_form_password_label"))
    input.passwordConfirm.setViewLabel(Localize.get("signup_screen_form_confirm_password_label"))

    val passwordConfig = EditTextPasswordConfig(
      showPasswordLabel = Localize.get("common_show"),
      hidePasswordLabel = Localize.get("common_hide"),
      showPasswordDrawable = Res.drawable.ic_eye_open,
      hidePasswordDrawable = Res.drawable.ic_eye_close
    )
    input.password.setViewPasswordConfig(passwordConfig)
    input.passwordConfirm.setViewPasswordConfig(passwordConfig)

    input.isPasswordLength.setViewLabel(
      Localize.get(
        "signup_screen_password_rule_length_label",
        mapOf("min" to PASSWORD_MIN_LENGTH, "max" to PASSWORD_MAX_LENGTH)
      )
    )
    input.isPasswordUpper.setViewLabel(Localize.get("signup_screen_password_rule_uppercase_label"))
    input.isPasswordLower.setViewLabel(Localize.get("signup_screen_password_rule_lowercase_label"))
    input.isPasswordNumber.setViewLabel(Localize.get("signup_screen_password_rule_number_label"))
    input.isPasswordSpecial.setViewLabel(
      Localize.get(
        "signup_screen_password_rule_special_character_label",
        mapOf("symbols" to input.allowSpecialList.joinToString(" "))
      )
    )
    input.submitButton.setViewLabel(localizeText.labelSubmitButton)
    input.refreshErrors()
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

    val password: EditTextStateHolder = EditTextStateHolder(
      initialValue = "",
      validator = { value ->
        if (passwordConfirm.isTouched) passwordConfirm.validate()

        val passwordLengthValid = isPasswordLength.validation(value)
        val passwordUpperValid = isPasswordUpper.validation(value)
        val passwordLowerValid = isPasswordLower.validation(value)
        val passwordNumber = isPasswordNumber.validation(value)
        val passwordSpecial = isPasswordSpecial.validation(value)

        return@EditTextStateHolder when {
          value.isEmpty() -> Localize.get("common_error_required")
          listOf(passwordLengthValid, passwordUpperValid, passwordLowerValid, passwordNumber, passwordSpecial).any { !it } -> Localize.get("common_error_password_requirements_not_met")
          else -> null
        }
      }
    )

    val passwordConfirm: EditTextStateHolder = EditTextStateHolder(
      initialValue = "",
      validator = { value ->
        return@EditTextStateHolder when {
          value.isEmpty() -> Localize.get("common_error_required")
          value != password.value -> Localize.get("common_error_password_mismatch")
          else -> null
        }
      }
    )

    val allowSpecialList = getAllowSpecialCharacter()

    val isPasswordLength = TextStatusStateHolder(
      validator = { value -> value.length in PASSWORD_MIN_LENGTH..PASSWORD_MAX_LENGTH }
    )
    val isPasswordUpper = TextStatusStateHolder(
      validator = { value -> REGEX_HAS_ENGLISH_UPPER.toRegex().containsMatchIn(value) }
    )
    val isPasswordLower = TextStatusStateHolder(
      validator = { value -> REGEX_HAS_ENGLISH_LOWER.toRegex().containsMatchIn(value) }
    )
    val isPasswordNumber = TextStatusStateHolder(
      validator = { value -> REGEX_HAS_NUMBER.toRegex().containsMatchIn(value) }
    )
    val isPasswordSpecial = TextStatusStateHolder(
      validator = { value -> value.hasSpecialCharacter(allowSpecialList) }
    )

    private val requiredFields = listOf(personName, email, password, passwordConfirm)
    private val passwordValid = listOf(isPasswordLength, isPasswordUpper, isPasswordLower, isPasswordNumber, isPasswordSpecial)

    fun refreshErrors() {
      requiredFields.filter { it.errorMessage != null }.forEach { it.validate() }
    }

    val submitButton = ButtonStateHolder(
      label = "",
      enabledWhen = {
        requiredFields.all { it.value.isNotBlank() && it.errorMessage == null } && passwordValid.all { it.isCorrect }
      }
    )
  }

  @Stable
  class TextStatusStateHolder(
    private val validator: (String) -> Boolean
  ) : InputStateHolder() {
    var isCorrect by mutableStateOf(false)
      private set

    fun validation(value: String): Boolean {
      val isValid = validator.invoke(value)
      this.isCorrect = isValid
      return isValid
    }
  }

  sealed class State {
    data object Initialize: State()
    data object SignIn: State()
  }

  companion object {
    private const val PASSWORD_MIN_LENGTH = 8
    private const val PASSWORD_MAX_LENGTH = 128
  }
}
