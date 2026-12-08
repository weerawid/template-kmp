package com.tw.appcommon.compose.navigator

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

class AppNavigatorManager {
  private val commands = Channel<Unit>(Channel.BUFFERED)
  val backCommands = commands.receiveAsFlow()

  suspend fun back() {
    commands.send(Unit)
  }
}