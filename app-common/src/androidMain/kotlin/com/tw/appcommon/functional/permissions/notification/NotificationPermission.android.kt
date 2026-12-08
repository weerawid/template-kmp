package com.tw.appcommon.functional.permissions.notification

import android.Manifest
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember

@Composable
actual fun rememberNotificationPermission(): NotificationPermission {
  val activity = checkNotNull(LocalActivity.current) { "Activity is required" }
  val controller = remember(activity) { AndroidNotificationPermission(activity) }
  val launcher = rememberLauncherForActivityResult(
    ActivityResultContracts.RequestPermission(),
  ) { controller.onResult() }

  DisposableEffect(controller, launcher) {
    controller.attach { launcher.launch(Manifest.permission.POST_NOTIFICATIONS) }
    onDispose { controller.dispose() }
  }
  return controller
}