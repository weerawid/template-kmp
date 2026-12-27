package com.tw.features.home.ui.signup

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tw.appcommon.compose.appbar.AppBarType
import com.tw.appcommon.compose.appbar.AppToolsBar
import com.tw.appcommon.compose.button.AppButton
import com.tw.appcommon.compose.checkbox.AppCheckBox
import com.tw.appcommon.compose.edittext.AppEditText
import com.tw.appcommon.compose.text.AppHyperLink
import com.tw.appcommon.compose.text.AppText
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_email
import com.tw.appcommon.resources.ic_lock
import com.tw.appcommon.resources.ic_person
import com.tw.appcommon.utils.theme.AppStatusBar
import com.tw.appcommon.utils.theme.AppTheme
import com.tw.appcommon.utils.theme.colorTransparent
import com.tw.appcommon.utils.theme.spacing3
import com.tw.appcommon.utils.theme.spacing4
import com.tw.appcommon.utils.theme.spacing5
import com.tw.appcommon.utils.theme.spacing6
import com.tw.appcommon.utils.theme.spacing7
import com.tw.appcommon.utils.theme.spacing8
import com.tw.appcommon.utils.theme.textSizeH1
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SignUpRouteScreen() {
  AppStatusBar(color = colorTransparent, darkIcons = true)

  val vm: SignUpViewModel = koinViewModel()
  val state by vm.uiState.collectAsStateWithLifecycle()

  LaunchedEffect(vm) {
    vm.initialize()
  }

  SignUpScreenView(
    state = state,
    personNameChange = vm::onPersonNameChange,
    emailChange = vm::onEmailChange,
    passwordChange = vm::onPasswordChange,
    passwordConfirmChange = vm::onPasswordConfirmChange,
    acceptConsent = vm::onAcceptConsent,
    backPressed = vm::navigateBack
  )
}

@Composable
fun SignUpScreenView(
  state: SignUpUiModel,
  personNameChange: ((String) -> Unit) = {},
  emailChange: ((String) -> Unit) = {},
  passwordChange: ((String) -> Unit) = {},
  passwordConfirmChange: ((String) -> Unit) = {},
  acceptConsent: ((Boolean) -> Unit) = {},
  backPressed: (()-> Unit) = {}
) {
  val colors = MaterialTheme.colorScheme
  val focusManager = LocalFocusManager.current
  val overlap = spacing5

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(colors.background)
      .statusBarsPadding()
      .navigationBarsPadding()
      .imePadding(),
  ) {
    AppToolsBar(
      appBarType = AppBarType.LEADING,
      containerColor = colorTransparent,
      leadingColor = colors.onBackground
    ) {
      backPressed.invoke()
    }

    Column(
      modifier = Modifier
        .weight(1f)
        .verticalScroll(rememberScrollState())
        .padding(bottom = spacing4),
      verticalArrangement = Arrangement.spacedBy(-overlap)
    ) {

      AppText(
        modifier = Modifier
          .padding(top = spacing5, start = spacing5),
        text = "สมัครสมาชิก",
        fontSize = textSizeH1,
        fontWeight = FontWeight.Bold
      )

      RegisterFormContent(
        state = state,
        personNameChange = personNameChange,
        emailChange = emailChange,
        passwordChange = passwordChange,
        passwordConfirmChange = passwordConfirmChange,
        acceptConsent = acceptConsent
      )
    }

    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = spacing4)
        .padding(bottom = spacing7, top = spacing3)
    ) {
      AppButton(
        modifier = Modifier,
        label = "สมัครสมาชิก",
        onClick = {},
      )
    }
  }
}

@Composable
private fun RegisterFormContent(
  state: SignUpUiModel,
  personNameChange: ((String) -> Unit) = {},
  emailChange: ((String) -> Unit) = {},
  passwordChange: ((String) -> Unit) = {},
  passwordConfirmChange: ((String) -> Unit) = {},
  acceptConsent: ((Boolean) -> Unit) = {},
) {
  val tagConsent = "CONSENT"

  Column(
    modifier = Modifier
      .padding(top = spacing8)
      .padding(horizontal = spacing5)
  ) {
    AppEditText(
      label = "ชื่อ - นามสกุล",
      drawableStart = Res.drawable.ic_person,
      value = state.input.personName,
      onValueChange = personNameChange
    )

    AppEditText(
      modifier = Modifier
        .padding(top = spacing5),
      label = "อีเมล์",
      drawableStart = Res.drawable.ic_email,
      value = state.input.email,
      onValueChange = emailChange
    )

    AppEditText(
      modifier = Modifier
        .padding(top = spacing5),
      label = "รหัสผ่าน",
      drawableStart = Res.drawable.ic_lock,
      value = state.input.password,
      onValueChange = passwordChange
    )

    AppEditText(
      modifier = Modifier
        .padding(top = spacing5),
      label = "ยืนยันรหัสผ่าน",
      drawableStart = Res.drawable.ic_lock,
      value = state.input.passwordConfirm,
      onValueChange = passwordConfirmChange
    )

    AppCheckBox(
      modifier = Modifier
        .padding(top = spacing6),
      checked = state.input.acceptConsent,
      onCheckChange = acceptConsent,
      labelView = {
        AppHyperLink(
          color = MaterialTheme.colorScheme.onBackground,
          text = "ฉันยอมรับข้อกำหนดการใช้งาน และนโยบายความเป็นส่วนตัว",
          tags = mapOf("และนโยบายความเป็นส่วนตัว" to tagConsent),
          onClick = { tag, _ ->
            when (tag) {
              tagConsent -> {  }
            }
          }
        )
      }
    )
  }
}

@Composable
@Preview(showBackground = true)
private fun Preview() {
  AppTheme(darkTheme = true) {
    SignUpScreenView(
      state = SignUpUiModel(),
    )
  }
}
