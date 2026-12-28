package com.tw.features.home.ui.signup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import com.tw.appcommon.compose.appbar.AppBarType
import com.tw.appcommon.compose.appbar.AppToolsBar
import com.tw.appcommon.compose.button.AppButton
import com.tw.appcommon.compose.edittext.AppEditText
import com.tw.appcommon.compose.text.AppText
import com.tw.appcommon.utils.theme.AppStatusBar
import com.tw.appcommon.utils.theme.AppTheme
import com.tw.appcommon.utils.theme.GetThemeColor
import com.tw.appcommon.utils.theme.colorTransparent
import com.tw.appcommon.utils.theme.getThemeColor
import com.tw.appcommon.utils.theme.spacing3
import com.tw.appcommon.utils.theme.spacing4
import com.tw.appcommon.utils.theme.spacing5
import com.tw.appcommon.utils.theme.spacing7
import com.tw.appcommon.utils.theme.spacing8
import com.tw.appcommon.utils.theme.textSizeH1
import com.tw.appcommon.utils.theme.textSizeSmall
import com.tw.appcommon.utils.theme.textSizeTiny
import com.tw.appcommon.utils.view.edittext.EditTextStateHolder
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SignUpRouteScreen() {
  AppStatusBar(color = colorTransparent, darkIcons = true)

  val vm: SignUpViewModel = koinViewModel()

  LaunchedEffect(vm) {
    vm.initialize()
  }

  SignUpScreenView(
    state = vm.uiState,
    clickSignUpButton = vm::onClickSignUpButtonListener,
    backPressed = vm::navigateBack
  )
}

@Composable
fun SignUpScreenView(
  state: SignUpUiState,
  clickSignUpButton: (() -> Unit) = {},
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
        text = state.localizeText.labelHeaderTitle,
        fontSize = textSizeH1,
        fontWeight = FontWeight.Bold
      )

      RegisterFormContent(
        state = state,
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
        label = state.localizeText.labelSubmitButton,
        onClick = clickSignUpButton,
      )
    }
  }
}

@Composable
private fun RegisterFormContent(
  state: SignUpUiState
) {
  val colorScheme = GetThemeColor()

  Column(
    modifier = Modifier
      .padding(top = spacing8)
      .padding(horizontal = spacing5)
  ) {

    Input(
      modifier = Modifier.padding(top = spacing3),
      input = state.input.personName
    )

    Input(
      modifier = Modifier.padding(top = spacing3),
      input = state.input.email
    )

    Input(
      modifier = Modifier.padding(top = spacing3),
      input = state.input.password
    )

    Input(
      modifier = Modifier.padding(top = spacing3),
      input = state.input.passwordConfirm
    )

    Column(
      modifier = Modifier
        .padding(top = spacing5)
        .padding(horizontal = spacing7)
    ) {
      TextStatus(status = state.input.isPasswordLength)
      TextStatus(status = state.input.isPasswordUpper)
      TextStatus(status = state.input.isPasswordLower)
      TextStatus(status = state.input.isPasswordNumber)
      TextStatus(status = state.input.isPasswordSpecial)
    }

//    AppEditText(
//      modifier = Modifier
//        .padding(top = spacing3),
//      label = "ยืนยันรหัสผ่าน",
//      drawableStart = Res.drawable.ic_lock,
//      value = state.input.passwordConfirm,
//      onValueChange = passwordConfirmChange
//    )
//
//    AppCheckBox(
//      modifier = Modifier
//        .padding(top = spacing3),
//      checked = state.input.acceptConsent,
//      onCheckChange = acceptConsent,
//      labelView = {
//        AppHyperLink(
//          color = MaterialTheme.colorScheme.onBackground,
//          text = "ฉันยอมรับข้อกำหนดการใช้งาน และนโยบายความเป็นส่วนตัว",
//          tags = mapOf("และนโยบายความเป็นส่วนตัว" to tagConsent),
//          onClick = { tag, _ ->
//            when (tag) {
//              tagConsent -> {  }
//            }
//          }
//        )
//      }
//    )
  }
}

@Composable
private fun Input(
  modifier: Modifier = Modifier,
  input: EditTextStateHolder
) {
  AppEditText(
    modifier = modifier,
    input = input
  )
}

@Composable
private fun TextStatus(
  modifier: Modifier = Modifier,
  status: SignUpUiState.TextStatusStateHolder
) {
  val themeColors = GetThemeColor().getThemeColor()

  AppText(
    modifier = modifier,
    text = status.label,
    color = if (status.isCorrect) themeColors.success else themeColors.disabledContent,
    fontSize = textSizeSmall,
    fontWeight = if (status.isCorrect) FontWeight.Bold else FontWeight.Normal
  )
}

@Composable
@Preview(showBackground = true)
private fun Preview() {
  AppTheme(darkTheme = true) {
    SignUpScreenView(
      state = SignUpUiState().apply {
        initialize()
      },
    )
  }
}
