package com.tw.appcommon.utils.memory

import com.tw.appcommon.utils.memory.model.PrefValue

expect class UserPrefs {
  var userHash: PrefValue<String>
}