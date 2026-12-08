package com.tw.appcommon.functional.permissions.notification

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

@Composable
actual fun rememberNotificationPermission(): NotificationPermission =
  remember { IosNotificationPermission() }