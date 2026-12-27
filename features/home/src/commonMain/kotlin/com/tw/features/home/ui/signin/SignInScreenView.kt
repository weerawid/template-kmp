package com.tw.features.home.ui.signin

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tw.appcommon.compose.button.AppButton
import com.tw.appcommon.compose.edittext.AppEditText
import com.tw.appcommon.compose.edittext.EditTextPasswordModel
import com.tw.appcommon.compose.text.AppHyperLink
import com.tw.appcommon.compose.text.AppText
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_email
import com.tw.appcommon.resources.ic_eye_close
import com.tw.appcommon.resources.ic_eye_open
import com.tw.appcommon.resources.ic_lock
import com.tw.appcommon.resources.ic_store_logo
import com.tw.appcommon.resources.img_hero_landing_login
import com.tw.appcommon.utils.theme.AppStatusBar
import com.tw.appcommon.utils.theme.AppTheme
import com.tw.appcommon.utils.theme.colorTransparent
import com.tw.appcommon.utils.theme.imageSize256
import com.tw.appcommon.utils.theme.imageSize80
import com.tw.appcommon.utils.theme.spacing11
import com.tw.appcommon.utils.theme.spacing3
import com.tw.appcommon.utils.theme.spacing4
import com.tw.appcommon.utils.theme.spacing5
import com.tw.appcommon.utils.theme.spacing6
import com.tw.appcommon.utils.theme.spacing7
import com.tw.appcommon.utils.theme.textSizeH1
import com.tw.appcommon.utils.theme.textSizeSmall
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SignInRouteScreen(userHash: String?) {
  AppStatusBar(color = colorTransparent, darkIcons = true)

  val vm: SignInViewModel = koinViewModel()
  val state by vm.uiState.collectAsStateWithLifecycle()

  LaunchedEffect(vm) {
    vm.initialize(userHash)
  }

  SignInScreenView(
    state = state,
    onUsernameChange = vm::onUsernameChange,
    onPasswordChange = vm::onPasswordChange,
    onSignIn = vm::onClickButtonSignInListener,
    onForgotPassword = vm::onClickForgotPasswordListener
  )
}

@Composable
fun SignInScreenView(
  state: SignInUiModel,
  onUsernameChange: (String) -> Unit,
  onPasswordChange: (String) -> Unit,
  onSignIn: () -> Unit,
  onForgotPassword: () -> Unit,
) {
  val tagRegister = "REGISTER"

  val colors = MaterialTheme.colorScheme
  val focusManager = LocalFocusManager.current
  val overlap = spacing5

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(colors.background)
      .navigationBarsPadding()
      .imePadding()
      .pointerInput(focusManager) {
        detectTapGestures(onTap = { focusManager.clearFocus() })
      }
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.SpaceBetween
  ) {
    Column(
      verticalArrangement = Arrangement.spacedBy(-overlap)
    ) {
      SignInHeroSection(overlap)
      SignInFormSection(
        state = state,
        onUsernameChange = onUsernameChange,
        onPasswordChange = onPasswordChange,
        onSignIn = onSignIn,
        onForgotPassword = onForgotPassword
      )
    }

    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(bottom = spacing7),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center
    ) {
      AppHyperLink(
        color = colors.onBackground,
        text = "${state.label.labelForgotLabel} ${state.label.labelForgotHyperLink}",
        tags = mapOf(state.label.labelForgotHyperLink to tagRegister),
        onClick = { tag, _ ->
          when (tag) {
            tagRegister -> { onForgotPassword.invoke() }
          }
        }
      )
    }
  }
}

@Composable
private fun SignInHeroSection(overlap: Dp) {
  Box(
    modifier = Modifier.fillMaxWidth(),
    contentAlignment = Alignment.BottomCenter
  ) {
    Image(
      painter = painterResource(Res.drawable.img_hero_landing_login),
      contentDescription = null,
      alignment = Alignment.BottomCenter,
      contentScale = ContentScale.Crop,
      modifier = Modifier.fillMaxWidth().height(imageSize256)
    )
    Column(
      modifier = Modifier
        .padding(bottom = overlap + spacing3),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(spacing4)
    ) {
      Icon(
        modifier = Modifier.size(imageSize80),
        painter = painterResource(Res.drawable.ic_store_logo),
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary
      )
    }
  }
}

@Composable
private fun SignInFormSection(
  state: SignInUiModel,
  onUsernameChange: (String) -> Unit,
  onPasswordChange: (String) -> Unit,
  onSignIn: () -> Unit,
  onForgotPassword: () -> Unit,
) {
  val colors = MaterialTheme.colorScheme

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = spacing6)
      .padding(bottom = spacing5),
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    ProvideTextStyle(LocalTextStyle.current.copy(textAlign = TextAlign.Center)) {
      AppText(
        text = state.label.labelHeaderTitle,
        fontSize = textSizeH1,
        fontWeight = FontWeight.Bold,
        color = colors.primary
      )

      AppText(
        modifier = Modifier
          .padding(top = spacing3),
        text = state.label.labelHeaderDesc,
        color = colors.onSurface
      )
    }

    Column (
      modifier = Modifier
        .padding(top = spacing11)
    ) {
      AppEditText(
        value = state.input.username,
        onValueChange = onUsernameChange,
        modifier = Modifier.fillMaxWidth().padding(top = spacing5),
        label = state.label.labelUser,
        drawableStart = Res.drawable.ic_email,

      )
      AppEditText(
        value = state.input.password,
        onValueChange = onPasswordChange,
        modifier = Modifier.fillMaxWidth().padding(top = spacing5),
        label = state.label.labelPass,
        drawableStart = Res.drawable.ic_lock,
        password = EditTextPasswordModel(
          showPasswordLabel = state.label.labelShowPassword,
          hidePasswordLabel = state.label.labelHidePassword,
          showPasswordDrawable = Res.drawable.ic_eye_open,
          hidePasswordDrawable = Res.drawable.ic_eye_close
        ),
      )
    }

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.End
    ) {
      TextButton(
        modifier = Modifier,
        onClick = onForgotPassword,
      ) {
        AppText(
          text = state.label.labelForgotLabel,
          color = colors.primary,
          fontSize = textSizeSmall,
        )
      }
    }

    AppButton(
      label = state.label.labelSignInButton,
      modifier = Modifier.fillMaxWidth().padding(top = spacing4),
      onClick = onSignIn,
    )
  }
}

@Composable
@Preview(showBackground = true)
private fun Preview() {
  AppTheme(darkTheme = true) {
    SignInScreenView(
      state = SignInUiModel(
        label = SignInUiModel.Label(
          labelHeaderTitle = "Store",
          labelHeaderDesc = "ช้อปง่าย ส่งไว มั่นใจทุกคำสั่งซื้อ",
          labelUser = "Email",
          labelPass = "Password",
          labelForgotLabel = "Forgot password?",
          labelShowPassword = "Show",
          labelHidePassword = "Hide",
          labelSignInButton = "Sign in",
        ),
        info = SignInUiModel.Info(applicationName = "Store"),
        input = SignInUiModel.Input(),
      ),
      onUsernameChange = {},
      onPasswordChange = {},
      onSignIn = {},
      onForgotPassword = {},
    )
  }
}
