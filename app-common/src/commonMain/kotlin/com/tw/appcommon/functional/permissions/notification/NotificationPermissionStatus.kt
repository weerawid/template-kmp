package com.tw.appcommon.functional.permissions.notification

enum class NotificationPermissionStatus {
  NotRequested,
  Granted,
  Denied,
  NeedsSettings,
  Provisional, // iOS: อนุญาตแบบเงียบ
  Ephemeral,   // iOS App Clip: อนุญาตชั่วคราว
}