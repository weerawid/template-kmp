package com.tw.appcommon.compose.navigator

import androidx.navigation.NavOptions
import androidx.navigation.Navigator
import com.tw.appcommon.common.base.BaseRoute
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlin.time.Clock

class AppNavigatorManager {
  private val _navigator = Channel<NavCommand>(Channel.BUFFERED)
  val navigator = _navigator.receiveAsFlow()

  var lastTimeMilliSec: Long = 0

  suspend fun navigate(route: BaseRoute, options: NavOptions? = null, extras: Navigator.Extras? = null) {
    actionSafe {
      _navigator.send(NavCommand.Navigate(route, options, extras))
    }
  }

  suspend fun back() {
    actionSafe {
      _navigator.send(NavCommand.Back)
    }
  }

  private suspend fun actionSafe(callback: (suspend () -> Unit)) {
    if (lastTimeMilliSec == 0L || (Clock.System.now().toEpochMilliseconds() - lastTimeMilliSec) > ACTION_TIME) {
      callback.invoke()
      lastTimeMilliSec = Clock.System.now().toEpochMilliseconds()
    }
  }

  companion object {
    private const val ACTION_TIME = 1000L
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