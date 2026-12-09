package com.tw.appcommon.compose.navigator

import androidx.navigation.NavOptions
import androidx.navigation.Navigator
import com.tw.appcommon.common.base.BaseRoute
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

class AppNavigatorManager {
  private val _navigator = Channel<NavCommand>(Channel.BUFFERED)
  val navigator = _navigator.receiveAsFlow()

  suspend fun navigate(route: BaseRoute, options: NavOptions? = null, extras: Navigator.Extras? = null) {
    _navigator.send(NavCommand.Navigate(route, options, extras))
  }

  suspend fun back() {
    _navigator.send(NavCommand.Back)
  }

  sealed class NavCommand {
    data class Navigate(
      val route: BaseRoute,
      val navOption: NavOptions?,
      val navExtras: Navigator.Extras?
    ): NavCommand()
    data object Back: NavCommand()
  }
}