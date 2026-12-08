package com.tw.appcommon.functional.permissions.notification

import androidx.compose.runtime.Composable
import com.tw.appcommon.functional.permissions.PermissionRequest


interface NotificationPermission: PermissionRequest<NotificationPermissionStatus> {
  override suspend fun getStatus(): NotificationPermissionStatus
  override suspend fun requestPermission(): NotificationPermissionStatus
  override fun openSetting()
}

@Composable
expect fun rememberNotificationPermission(): NotificationPermission