package com.tw.appcommon.functional.permissions.notification

import android.Manifest
import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import com.tw.appcommon.utils.memory.DevicePrefs
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlin.coroutines.resume

class AndroidNotificationPermission(private val activity: Activity): NotificationPermission {
  private val prefs = DevicePrefs(activity.applicationContext)

  private var launchRequest: (() -> Unit)? = null
  private var pending: CancellableContinuation<NotificationPermissionStatus>? = null
  private var requestInFlight = false

  override suspend fun getStatus() = withContext(Dispatchers.Main.immediate) { readStatus() }

  override suspend fun requestPermission(): NotificationPermissionStatus {
    return withContext(Dispatchers.Main.immediate) {
      check(!requestInFlight) { "A notification request is already in progress" }
      val launch = checkNotNull(launchRequest) { "Permission UI is not attached" }
      val status = readStatus()
      if (Build.VERSION.SDK_INT < 33 || status == NotificationPermissionStatus.Granted) {
        return@withContext status
      }
      suspendCancellableCoroutine { continuation ->
        pending = continuation
        requestInFlight = true
        prefs.notificationPermissionReq.setValue(true)
        try {
          launch()
        } catch (error: Exception) {
          requestInFlight = false
          pending = null
          continuation.cancel(error)
        }
      }
    }
  }

  fun attach(launch: () -> Unit) { launchRequest = launch }

  fun dispose() {
    launchRequest = null
    pending?.cancel(io.ktor.utils.io.CancellationException("Permission UI left composition"))
    pending = null
    requestInFlight = false
  }

  fun onResult() {
    requestInFlight = false
    val continuation = pending
    pending = null
    if (continuation?.isActive == true) continuation.resume(readStatus())
  }

  override fun openSetting() {
    val details = Intent(
      Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
      "package:${activity.packageName}".toUri(),
    )
    val intent = Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
    intent.putExtra(Settings.EXTRA_APP_PACKAGE, activity.packageName)

    try {
      activity.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
      activity.startActivity(details)
    }
  }

  private fun readStatus(): NotificationPermissionStatus {
    val enabled = NotificationManagerCompat.from(activity).areNotificationsEnabled()
    val permission = Manifest.permission.POST_NOTIFICATIONS
    val sdk33PermissionGranted = Build.VERSION.SDK_INT >= 33 &&
      ContextCompat.checkSelfPermission(activity, permission) == PackageManager.PERMISSION_GRANTED

    return when {
      Build.VERSION.SDK_INT < 33 && enabled -> NotificationPermissionStatus.Granted
      Build.VERSION.SDK_INT < 33 -> NotificationPermissionStatus.NeedsSettings
      sdk33PermissionGranted && enabled -> NotificationPermissionStatus.Granted
      sdk33PermissionGranted -> NotificationPermissionStatus.NeedsSettings
      ActivityCompat.shouldShowRequestPermissionRationale(activity, permission) -> NotificationPermissionStatus.Denied
      !prefs.notificationPermissionReq.getValue(false) -> NotificationPermissionStatus.NotRequested
      else -> NotificationPermissionStatus.Denied
    }
  }
}
