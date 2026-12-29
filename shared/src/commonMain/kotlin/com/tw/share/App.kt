package com.tw.share

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.tw.appcommon.module.ThemeManager
import com.tw.appcommon.module.ThemeMode
import com.tw.appcommon.utils.theme.AppStatusBarHost
import com.tw.appcommon.utils.theme.AppTheme
import com.tw.appdata.di.appDataModule
import com.tw.share.config.AppConfig
import com.tw.share.di.appModule
import com.tw.share.di.coreModule
import com.tw.share.di.featureModule
import com.tw.share.di.platformModule
import com.tw.share.ui.main.MainRouteScreen
import org.koin.compose.KoinApplication
import org.koin.compose.koinInject
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.koinConfiguration

@Composable
fun App(config: KoinAppDeclaration? = null) {
  KoinApplication(configuration = koinConfiguration(declaration = {
    config?.invoke(this)
    modules(
      platformModule,
      coreModule,
      appModule,
      appDataModule(AppConfig.BASE_HOST_API),
      featureModule
    )
  }), content = {
    val theme = koinInject<ThemeManager>()
    val dark = when (theme.themeMode.collectAsState().value) {
      ThemeMode.SYSTEM -> isSystemInDarkTheme()
      ThemeMode.LIGHT -> false
      ThemeMode.DARK -> true
    }
    AppTheme(darkTheme = dark) {
      AppStatusBarHost { MainRouteScreen() }
    }
  })
}
