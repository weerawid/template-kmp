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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tw.appcommon.compose.button.AppButton
import com.tw.appcommon.compose.edittext.AppEditText
import com.tw.appcommon.compose.preferences.AppLanguageButton
import com.tw.appcommon.compose.preferences.AppThemeButton
import com.tw.appcommon.compose.text.AppHyperLink
import com.tw.appcommon.compose.text.AppText
import com.tw.appcommon.functional.language.LanguageEnum
import com.tw.appcommon.module.ThemeMode
import com.tw.appcommon.resources.Res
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
import com.tw.appcommon.utils.theme.textSizeMedium
import com.tw.appcommon.utils.view.edittext.EditTextStateHolder
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SignInRouteScreen(userHash: String?) {
  AppStatusBar(color = colorTransparent, darkIcons = true)

  val vm: SignInViewModel = koinViewModel()

  LaunchedEffect(vm) {
    vm.initialize(userHash)
  }

  SignInScreenView(
    state = vm.uiState,
    onSignIn = vm::onClickButtonSignInListener,
    onForgotPassword = vm::onClickForgotPasswordListener,
    preferences = {
      val language by vm.language.collectAsStateWithLifecycle()
      val theme by vm.themeMode.collectAsStateWithLifecycle()
      val changing by vm.changingLanguage.collectAsStateWithLifecycle()
      val failed by vm.languageChangeFailed.collectAsStateWithLifecycle()
      SignInPreferences(
        language, theme, vm.uiState.localizeText, changing, failed,
        vm::onClickChangeLanguage, vm::onChangeTheme
      )
    }
  )
}

@Composable
fun SignInScreenView(
  state: SignInUiState,
  onSignIn: () -> Unit,
  onForgotPassword: () -> Unit,
  preferences: @Composable () -> Unit = {},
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
      SignInHeroSection(overlap, preferences)
      SignInFormSection(
        state = state,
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
        text = "${state.localizeText.labelForgotLabel} ${state.localizeText.labelForgotHyperLink}",
        tags = mapOf(state.localizeText.labelForgotHyperLink to tagRegister),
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
private fun SignInHeroSection(overlap: Dp, preferences: @Composable () -> Unit) {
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
    Box(Modifier.align(Alignment.TopEnd).statusBarsPadding().padding(horizontal = spacing4)) {
      preferences()
    }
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
private fun SignInPreferences(
  language: LanguageEnum,
  theme: ThemeMode,
  labels: SignInUiState.LocalizeText,
  changing: Boolean,
  failed: Boolean,
  onLanguage: (LanguageEnum) -> Unit,
  onTheme: (ThemeMode) -> Unit
) {
  Column(horizontalAlignment = Alignment.End) {
    Row(horizontalArrangement = Arrangement.spacedBy(spacing3)) {
      AppLanguageButton(language = language, changing = changing, onLanguageChange = onLanguage)
      AppThemeButton(theme = theme, labelFor = labels::themeLabel, onThemeChange = onTheme)
    }
    if (failed) {
      Surface(color = MaterialTheme.colorScheme.errorContainer, shape = MaterialTheme.shapes.small) {
        Text(labels.languageError, Modifier.padding(spacing3))
      }
    }
  }
}

@Composable
private fun SignInFormSection(
  state: SignInUiState,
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
        text = state.localizeText.labelHeaderTitle,
        fontSize = textSizeH1,
        fontWeight = FontWeight.Bold,
        color = colors.primary
      )

      AppText(
        modifier = Modifier
          .padding(top = spacing3),
        text = state.localizeText.labelHeaderDesc,
        color = colors.onSurface
      )
    }

    Column (
      modifier = Modifier
        .padding(top = spacing11)
    ) {

      Input(
        modifier = Modifier.fillMaxWidth().padding(top = spacing5),
        input = state.input.username
      )
      Input(
        modifier = Modifier.fillMaxWidth().padding(top = spacing5),
        input = state.input.password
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
          text = state.localizeText.labelForgotLabel,
          color = colors.primary,
          fontSize = textSizeMedium,
        )
      }
    }

    AppButton(
      label = state.localizeText.labelSignInButton,
      modifier = Modifier.fillMaxWidth().padding(top = spacing4),
      onClick = onSignIn,
    )
  }
}

@Composable
private fun Input(
  modifier: Modifier = Modifier,
  input: EditTextStateHolder
) {
  AppEditText(
    modifier = modifier,
    state = input,
  )
}

@Composable
@Preview(showBackground = true)
private fun Preview() {
  AppTheme(darkTheme = true) {
    SignInScreenView(
      state = SignInUiState().apply {
        initialize()
      },
      onSignIn = {},
      onForgotPassword = {},
    )
  }
}
