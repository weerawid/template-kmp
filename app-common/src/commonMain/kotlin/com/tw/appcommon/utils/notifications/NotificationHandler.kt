package com.tw.appcommon.utils.notifications

expect class NotificationHandler {
    /**
     * Posts a local notification. onResult reports acceptance, not delivery/display.
     * Android 13+ requires POST_NOTIFICATIONS to be granted by the screen first.
     * iOS requests notification authorization if necessary and supplies a foreground
     * delegate only when the app has not already installed its own delegate.
     */
    fun showSimpleNotification(
        title: String = "Simple Notification",
        message: String = "Message or text with notification",
        onResult: (Boolean) -> Unit = {}
    )
}
