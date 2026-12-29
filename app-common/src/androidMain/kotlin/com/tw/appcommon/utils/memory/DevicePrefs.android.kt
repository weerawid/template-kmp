package com.tw.appcommon.utils.memory

import android.content.Context
import com.tw.appcommon.utils.memory.model.Prefs
import com.tw.appcommon.utils.memory.model.prefValue

actual class DevicePrefs(context: Context): Prefs(context, "device_prefs") {

  actual var themeMode = prefValue<String>("device_theme_mode")
  actual var language = this.prefValue<String>(DEVICE_LANGUAGE)

  actual var notificationPermissionReq = this.prefValue<Boolean>(NOTIFICATION_PERMISSION_REQUESTED)


  companion object {
    private const val DEVICE_LANGUAGE = "device_language"
    private const val NOTIFICATION_PERMISSION_REQUESTED = "notification_permission_requested"
  }
}