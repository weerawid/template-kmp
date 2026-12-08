package com.tw.appcommon.functional.permissions.notification

import com.tw.appcommon.utils.memory.DevicePrefs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import platform.Foundation.NSURL
import platform.UIKit.UIApplication
import platform.UIKit.UIApplicationOpenSettingsURLString
import platform.UserNotifications.UNAuthorizationOptionAlert
import platform.UserNotifications.UNAuthorizationOptionBadge
import platform.UserNotifications.UNAuthorizationOptionSound
import platform.UserNotifications.UNAuthorizationStatusAuthorized
import platform.UserNotifications.UNAuthorizationStatusDenied
import platform.UserNotifications.UNAuthorizationStatusEphemeral
import platform.UserNotifications.UNAuthorizationStatusNotDetermined
import platform.UserNotifications.UNAuthorizationStatusProvisional
import platform.UserNotifications.UNUserNotificationCenter
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

internal class IosNotificationPermission : NotificationPermission {
  private val center = UNUserNotificationCenter.currentNotificationCenter()
  private val prefs = DevicePrefs()
  private var requestInFlight = false

  override suspend fun getStatus(): NotificationPermissionStatus {
    return withContext(Dispatchers.Main.immediate) {
      suspendCancellableCoroutine { continuation ->
        center.getNotificationSettingsWithCompletionHandler { settings ->
          if (continuation.isActive) {
            val status = when (settings?.authorizationStatus) {
              UNAuthorizationStatusNotDetermined -> NotificationPermissionStatus.NotRequested
              UNAuthorizationStatusAuthorized -> NotificationPermissionStatus.Granted
              UNAuthorizationStatusDenied -> NotificationPermissionStatus.NeedsSettings
              UNAuthorizationStatusProvisional -> NotificationPermissionStatus.Provisional
              UNAuthorizationStatusEphemeral -> NotificationPermissionStatus.Ephemeral
              else -> null
            }
            if (status != null) continuation.resume(status)
            else continuation.resumeWithException(
              IllegalStateException("Unknown notification authorization status"),
            )
          }
        }
      }
    }
  }

  override suspend fun requestPermission(): NotificationPermissionStatus =
    withContext(Dispatchers.Main.immediate) {
      check(!requestInFlight) { "A notification request is already in progress" }
      requestInFlight = true
      try {
        suspendCancellableCoroutine<Unit> { continuation ->
          center.requestAuthorizationWithOptions(
            UNAuthorizationOptionAlert or UNAuthorizationOptionSound or
                UNAuthorizationOptionBadge,
          ) { _, error ->
            // Callback อาจมาจาก background queue: state mutation กลับ main
            platform.darwin.dispatch_async(platform.darwin.dispatch_get_main_queue()) {
              requestInFlight = false
              if (error == null) {
                prefs.notificationPermissionReq.setValue(true)
              }
              if (continuation.isActive) {
                if (error != null) continuation.resumeWithException(
                  IllegalStateException(error.localizedDescription),
                ) else continuation.resume(Unit)
              }
            }
          }
        }
        getStatus()
      } catch (error: Exception) {
        // Cancellation ไม่ได้ปิด system dialog; callback จะปลด in-flight ให้เอง
        throw error
      }
    }

  override fun openSetting() {
    val url = checkNotNull(NSURL.URLWithString(UIApplicationOpenSettingsURLString))
    UIApplication.sharedApplication.openURL(url, options = emptyMap<Any?, Any>(), completionHandler = null)
  }
}