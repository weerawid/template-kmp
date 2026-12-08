package com.tw.appcommon.utils.notifications

import platform.Foundation.NSUUID
import platform.darwin.NSObject
import platform.UserNotifications.*
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue

actual class NotificationHandler {
  private val center = UNUserNotificationCenter.currentNotificationCenter()
  // The notification center keeps its delegate weakly; retain our fallback here.
  private val foregroundDelegate = ForegroundNotificationDelegate()

  init {
    // Respect an existing delegate (for example, one installed by push messaging).
    if (center.delegate == null) center.delegate = foregroundDelegate
  }

  actual fun showSimpleNotification(title: String, message: String, onResult: (Boolean) -> Unit) {
    center.requestAuthorizationWithOptions(UNAuthorizationOptionAlert or UNAuthorizationOptionSound) { granted, error ->
      if (!granted || error != null) {
        dispatch_async(dispatch_get_main_queue()) { onResult(false) }
      } else {
        val content = UNMutableNotificationContent().apply {
          setTitle(title)
          setBody(message)
          setSound(UNNotificationSound.defaultSound())
        }
        val request = UNNotificationRequest.requestWithIdentifier(
          identifier = NSUUID().UUIDString,
          content = content,
          trigger = null
        )
        center.addNotificationRequest(request) { schedulingError ->
          dispatch_async(dispatch_get_main_queue()) {
            onResult(schedulingError == null)
          }
        }
      }
    }
  }
}

private class ForegroundNotificationDelegate : NSObject(), UNUserNotificationCenterDelegateProtocol {
  override fun userNotificationCenter(
    center: UNUserNotificationCenter,
    willPresentNotification: UNNotification,
    withCompletionHandler: (UNNotificationPresentationOptions) -> Unit
  ) {
    withCompletionHandler(UNNotificationPresentationOptionBanner or UNNotificationPresentationOptionSound)
  }
}
