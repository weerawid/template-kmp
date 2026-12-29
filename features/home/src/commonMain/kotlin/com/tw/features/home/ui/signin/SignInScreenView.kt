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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.tw.appcommon.compose.button.AppButton
import com.tw.appcommon.compose.button.AppFlagButton
import com.tw.appcommon.compose.edittext.AppEditText
import com.tw.appcommon.compose.text.AppHyperLink
import com.tw.appcommon.compose.text.AppText
import com.tw.appcommon.functional.language.LanguageEnum
import com.tw.appcommon.module.ThemeMode
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_store_logo
import com.tw.appcommon.resources.img_hero_landing_login
import com.tw.appcommon.utils.extensions.mapEnumValue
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
import com.tw.appcommon.utils.view.button.FlagButtonStateHolder
import com.tw.appcommon.utils.view.edittext.EditTextStateHolder
import com.tw.appdata.libs.localize.Localize
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SignInRouteScreen(userHash: String?) {
  AppStatusBar(color = colorTransparent, darkIcons = true)

  val vm: SignInViewModel = koinViewModel()

  val layoutPreferences = layoutPreferences(
    state = vm.uiState,
    onLanguage = vm::onClickChangeLanguage,
    onTheme = vm::onChangeTheme
  )

  val layoutHeaderSection = layoutSignInHeaderSection(layoutPreferences)

  val layoutSignInForm = layoutSignInFormSection(
    state = vm.uiState,
    onClickSignIn = vm::onClickButtonSignInListener,
    onClickForgotPassword = vm::onClickForgotPasswordListener
  )
  val layoutHyperlinkSignUp= layoutHyperlinkSignUp(
    state = vm.uiState,
    onClickForgotPassword = vm::onClickSignUpListener
  )

  LaunchedEffect(vm) {
    vm.initialize(userHash)
  }

  Box(Modifier.fillMaxSize()) {
    SignInScreenLayout(
      layoutHeaderSection = layoutHeaderSection,
      layoutSignInForm = layoutSignInForm,
      layoutHyperlinkSignUp = layoutHyperlinkSignUp
    )

    val isLoading by vm.isLoading.collectAsState()
    if (isLoading) {
      CircularProgressIndicator(Modifier.align(Alignment.Center))
    }
  }
}

@Composable
fun SignInScreenLayout(
  layoutHeaderSection: @Composable (overlap: Dp) -> Unit,
  layoutSignInForm: @Composable () -> Unit,
  layoutHyperlinkSignUp: @Composable () -> Unit,
) {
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
      layoutHeaderSection(overlap)
      layoutSignInForm()
    }

    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(bottom = spacing7),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center
    ) {
      layoutHyperlinkSignUp()
    }
  }
}

private fun layoutSignInHeaderSection(
  layoutPreferences: @Composable (() -> Unit)
) = @Composable { overlap: Dp ->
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
    Box(
      modifier = Modifier
        .align(Alignment.TopStart)
        .statusBarsPadding()
        .padding(top = spacing4, start = spacing4)
    ) {
      layoutPreferences()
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

private fun layoutPreferences(
  state: SignInUiState,
  onLanguage: (LanguageEnum) -> Unit,
  onTheme: (ThemeMode) -> Unit,
) = @Composable {
  Surface(
    shape = CircleShape,
    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
    shadowElevation = 2.dp,
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
    ) {
      AppLanguageButton(
        state = state.input.language,
        onLanguageChange = onLanguage
      )

      VerticalDivider(
        modifier = Modifier.height(20.dp),
        color = MaterialTheme.colorScheme.outlineVariant
      )

      AppThemeButton(
        state = state.input.theme,
        onThemeChange = onTheme
      )
    }
  }
}

@Composable
fun AppLanguageButton(
  state: FlagButtonStateHolder,
  onLanguageChange: (LanguageEnum) -> Unit,
) {
  AppFlagButton(
    state = state,
    onSelectedListener = { flagItem ->
      onLanguageChange(LanguageEnum.mapLanguageTag(flagItem.tag))
    }
  )
}

@Composable
fun AppThemeButton(
  state: FlagButtonStateHolder,
  onThemeChange: (ThemeMode) -> Unit,
) {
  AppFlagButton(
    state = state,
    onSelectedListener = { flagItem ->
      flagItem.tag.mapEnumValue<ThemeMode>()?.let {
        onThemeChange(it)
      }
    }
  )
}

private fun layoutSignInFormSection(
  state: SignInUiState,
  onClickSignIn: () -> Unit,
  onClickForgotPassword: () -> Unit,
) = @Composable {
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
        onClick = onClickForgotPassword,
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
      onClick = onClickSignIn,
    )
  }
}

private fun layoutHyperlinkSignUp(
  state: SignInUiState,
  onClickForgotPassword: (() -> Unit)
) = @Composable {
  val tagRegister = "REGISTER"

  val colors = MaterialTheme.colorScheme

  AppHyperLink(
    color = colors.onBackground,
    text = "${state.localizeText.labelForgotLabel} ${state.localizeText.labelForgotHyperLink}",
    tags = mapOf(state.localizeText.labelForgotHyperLink to tagRegister),
    onClick = { tag, _ ->
      when (tag) {
        tagRegister -> { onClickForgotPassword.invoke() }
      }
    }
  )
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
    val state = remember { SignInUiState().apply { initView() } }
    val preferences = layoutPreferences(state = state, {}, {})
    SignInScreenLayout(
      layoutHeaderSection = layoutSignInHeaderSection(preferences),
      layoutSignInForm = layoutSignInFormSection(state, {}, {}),
      layoutHyperlinkSignUp = layoutHyperlinkSignUp(state, {})
    )
  }
}
