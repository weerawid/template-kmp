package com.tw.features.home.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tw.appcommon.compose.button.AppButton
import com.tw.appcommon.compose.button.ButtonType
import com.tw.appcommon.compose.edittext.AppEditText
import com.tw.appcommon.compose.edittext.EditTextPasswordModel
import com.tw.appcommon.compose.text.AppText
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_noodle
import com.tw.appcommon.utils.theme.*
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AuthRouteScreen(userHash: String?)  {
  val vm: AuthViewModel = koinViewModel()
  val state by vm.uiState.collectAsStateWithLifecycle()

  LaunchedEffect(vm) {
    vm.initialize(userHash)
  }

  AuthScreenView(
    state = state,
    onUsernameChange = vm::onUsernameChange,
    onPasswordChange = vm::onPasswordChange,
    onSignIn = vm::onClickButtonSignInListener,
    onForgotPassword = vm::onClickForgotPasswordListener
  )
}

@Composable
fun AuthScreenView(
  state: AuthUiModel,
  onUsernameChange: (String) -> Unit,
  onPasswordChange: (String) -> Unit,
  onSignIn: () -> Unit,
  onForgotPassword: () -> Unit,
) {
  val colors = GetThemeColor()
  val focusManager = LocalFocusManager.current

  Box(
    modifier = Modifier
    .fillMaxSize()
    .background(colors.background)
  ) {
    Column(
      modifier = Modifier
        .statusBarsPadding()
        .fillMaxSize()
        .clickable(
          interactionSource = remember { MutableInteractionSource() },
          indication = null,
          onClick = { focusManager.clearFocus() },
        )
        .padding(horizontal = spacing5),
      verticalArrangement = Arrangement.Top,
    ) {
      Row(
        modifier = Modifier.padding(top = spacing6),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Icon(
          painter = painterResource(Res.drawable.ic_noodle),
          contentDescription = ""
        )
        AppText(
          text = state.info.applicationName,
          modifier = Modifier.padding(start = spacing3),
          color = colors.onSurface,
          fontSize = textSizeH1,
          fontWeight = FontWeight.Bold,
          letterSpacing = (-2).sp
        )
      }

      AppText(
        text = state.label.labelHeaderTitle,
        modifier = Modifier.fillMaxWidth().padding(top = spacing10),
        color = colors.onSurface,
        fontSize = textSizeH1,
        fontWeight = FontWeight.Bold,
        lineHeight = 0.5f,
      )
      AppText(
        text = state.label.labelHeaderDesc,
        modifier = Modifier.fillMaxWidth().padding(top = spacing4),
        color = colors.onSurfaceVariant,
        fontSize = textSizeBody,
      )

      HorizontalDivider(modifier = Modifier.padding(top = spacing7))

      AppEditText(
        value = state.input.username,
        onValueChange = onUsernameChange,
        modifier = Modifier.fillMaxWidth().padding(top = spacing5),
        label = state.label.labelUser,
      )
      AppEditText(
        value = state.input.password,
        onValueChange = onPasswordChange,
        modifier = Modifier.fillMaxWidth().padding(top = spacing5),
        label = state.label.labelPass,
        password = EditTextPasswordModel(
          showPasswordLabel = state.label.labelShowPassword,
          hidePasswordLabel = state.label.labelHidePassword,
        ),
      )
      AppButton(
        label = state.label.labelForgotPassword,
        modifier = Modifier.align(Alignment.End).padding(top = spacing3),
        type = ButtonType.TEXT,
        fontSize = textSizeSmall,
        onClick = onForgotPassword,
      )
      AppButton(
        label = state.label.labelSignInButton,
        modifier = Modifier.fillMaxWidth().padding(top = spacing4),
        onClick = onSignIn,
      )
    }
  }
}

@Composable
@Preview(showBackground = true)
private fun Preview() {
  AuthScreenView(
    state = AuthUiModel(
      label = AuthUiModel.Label(
        labelHeaderTitle = "Welcome.\nLet’s get started together.",
        labelHeaderDesc = "Sign in to continue.",
        labelUser = "Username",
        labelPass = "Password",
        labelForgotPassword = "Forgot password?",
        labelShowPassword = "Show",
        labelHidePassword = "Hide",
        labelSignInButton = "Sign in",
      ),
      info = AuthUiModel.Info(applicationName = "KinKan"),
      input = AuthUiModel.Input(),
    ),
    onUsernameChange = {},
    onPasswordChange = {},
    onSignIn = {},
    onForgotPassword = {},
  )
}
