package com.tw.share.ui.main

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import com.gyanoba.inspektor.openInspektor
import com.tw.appcommon.compose.alert.AppAlert
import com.tw.appcommon.compose.alert.AppAlertManager
import com.tw.appcommon.compose.floating.FloatingActionButtonDragger
import com.tw.appcommon.compose.navigator.AppNavigatorManager
import com.tw.appcommon.compose.popup.AppNativePopup
import com.tw.appcommon.compose.popup.AppNativePopupManager
import com.tw.appcommon.compose.screen.AppFullScreenLoading
import com.tw.appcommon.compose.toast.AppToast
import com.tw.appcommon.compose.toast.AppToastManager
import com.tw.appcommon.functional.permissions.notification.NotificationPermissionStatus
import com.tw.appcommon.functional.permissions.notification.rememberNotificationPermission
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_network_transaction
import com.tw.appcommon.utils.memory.UserPrefs
import com.tw.appcommon.utils.theme.AppTheme
import com.tw.appcommon.utils.theme.cornerRadius6
import com.tw.appcommon.utils.theme.imageSize32
import com.tw.features.home.ui.home.HomeRoute
import com.tw.share.AppNavHost
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MainRouteScreen() {
  val navController = rememberNavController()
  val vm: MainViewModel = koinViewModel()
  val userPref: UserPrefs = koinInject()
  val toastManager: AppToastManager = koinInject()
  val alertManager: AppAlertManager = koinInject()
  val nativePopupManager: AppNativePopupManager = koinInject()
  val navigator: AppNavigatorManager = koinInject()

  val uiModel by vm.uiModel.collectAsStateWithLifecycle()

  LaunchedEffect(vm) { vm.initialize() }

  LaunchedEffect(navigator.navigator) {
    navigator.navigator.collect { nav ->
      navController.navigate(
        HomeRoute

      )
      when(nav) {
        is AppNavigatorManager.NavCommand.Navigate -> navController.navigate(
          route = nav.route,
          navOptions = nav.navOption,
          navigatorExtras = nav.navExtras
        )
        is AppNavigatorManager.NavCommand.Back -> navController.popBackStack()
      }
    }
  }


  MainViewScreen(
    uiModel = uiModel,
    toastManager = toastManager,
    alertManager = alertManager,
    nativePopupManager = nativePopupManager,
    onClickTryAgainButton = vm::initialize
  ) {
    AppNavHost(navController, userPref.userHash.getValueOrNull())
  }
}


@Composable
fun MainViewScreen(
  uiModel: MainUiModel,
  toastManager: AppToastManager,
  alertManager: AppAlertManager,
  nativePopupManager: AppNativePopupManager,
  onClickTryAgainButton: (()-> Unit),
  content: @Composable () -> Unit
) {
  val permission = rememberNotificationPermission()
  val scope = rememberCoroutineScope()

  scope.launch {
    when (permission.getStatus()) {
      NotificationPermissionStatus.NotRequested -> permission.requestPermission()
      NotificationPermissionStatus.NeedsSettings -> permission.openSetting()
      else -> Unit
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    when (uiModel.uiState) {
      UiState.Initialize -> DisplaySplashScreen()
      UiState.Loading -> AppFullScreenLoading()
      UiState.Error -> DisplayFullScreenError(onClickTryAgainButton)
      UiState.Ready -> SetContentView(
        uiModel = uiModel,
        toastManager = toastManager,
        alertManager = alertManager,
        nativePopupManager = nativePopupManager,
        content = content
      )
      else -> { /* do nothing */ }
    }

    FloatingActionButtonDragger(
      sharp = RoundedCornerShape(cornerRadius6),
      onClick = ::openInspektor
    ) {
      Image(
        modifier = Modifier
          .width(imageSize32)
          .height(imageSize32),
        painter = painterResource(Res.drawable.ic_network_transaction),
        contentDescription = ""
      )
    }
  }
}



@Composable
fun SetContentView(
  uiModel: MainUiModel,
  toastManager: AppToastManager,
  alertManager: AppAlertManager,
  nativePopupManager: AppNativePopupManager,
  content: @Composable () -> Unit
) {
  val toastModel by toastManager.toast.collectAsStateWithLifecycle()
  val alertModel by alertManager.alert.collectAsStateWithLifecycle()
  val nativePopupModel by nativePopupManager.nativePopup.collectAsStateWithLifecycle()

  AppTheme {
    Box(modifier = Modifier.fillMaxSize()) {
      content()
      AppToast(toastModel)
      AppAlert(alertModel)
      AppNativePopup(nativePopupManager, nativePopupModel)
    }
  }
}

//private fun checkPermission(context: Context) {
//  val granted =if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
//    ContextCompat.checkSelfPermission(
//      context,
//      Manifest.permission.POST_NOTIFICATIONS
//    ) == PackageManager.PERMISSION_GRANTED
//  } else {
//    true
//  }
//  viewModel.onNotificationPermissionChecked(granted)
//}

@Composable
@Preview
fun Preview(){
  MainViewScreen(
    uiModel = MainUiModel(
      uiState = UiState.Ready
    ),
    toastManager = AppToastManager(),
    alertManager = AppAlertManager(),
    nativePopupManager = AppNativePopupManager(),
    onClickTryAgainButton = {

    },
    content = {

    }
  )
}