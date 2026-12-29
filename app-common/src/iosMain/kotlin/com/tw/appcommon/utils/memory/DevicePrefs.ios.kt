package com.tw.appcommon.utils.memory

import com.tw.appcommon.utils.memory.model.PrefValue
import com.tw.appcommon.utils.memory.model.Prefs
import com.tw.appcommon.utils.memory.model.prefValue
import kotlinx.serialization.json.Json
import platform.Foundation.NSUserDefaults

actual class DevicePrefs : Prefs("device_prefs") {
  actual var themeMode = prefValue<String>("device_theme_mode")
  actual var language = prefValue<String>(DEVICE_LANGUAGE)
  actual var notificationPermissionReq = prefValue<Boolean>(NOTIFICATION_PERMISSION_REQUESTED)

  companion object {
    private const val DEVICE_LANGUAGE = "device_language"
    private const val NOTIFICATION_PERMISSION_REQUESTED = "notification_permission_requested"
  }
}

