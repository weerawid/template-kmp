package com.tw.appcommon.utils.memory

import com.tw.appcommon.utils.memory.model.PrefValue

expect class DevicePrefs {
  var themeMode: PrefValue<String>
  var language: PrefValue<String>
  var notificationPermissionReq: PrefValue<Boolean>
}

