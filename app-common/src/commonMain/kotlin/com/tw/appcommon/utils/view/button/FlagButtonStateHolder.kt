package com.tw.appcommon.utils.view.button

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.tw.appcommon.compose.button.FlagItem
import com.tw.appcommon.utils.view.InputStateHolder

class FlagButtonStateHolder: InputStateHolder() {

  var selected by mutableStateOf<FlagItem?>(null)

  var flagList by mutableStateOf<List<FlagItem>?>(null)
    private set

  fun setViewFlagSelected(flagItem: FlagItem) {
    selected = flagItem
  }

  fun setViewFlagList(list: List<FlagItem>) {
    flagList = list
  }
}