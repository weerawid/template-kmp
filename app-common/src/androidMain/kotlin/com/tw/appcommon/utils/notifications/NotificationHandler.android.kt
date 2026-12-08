package com.tw.appcommon.utils.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.tw.appcommon.R
import kotlin.random.Random

actual class NotificationHandler(context: Context) {
	private val context = context.applicationContext
	private val notificationManager = context.getSystemService(NotificationManager::class.java)
	private val notificationChannelID = "notification_channel_id"

	// SIMPLE NOTIFICATION
	actual fun showSimpleNotification(title: String, message: String, onResult: (Boolean) -> Unit) {
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
			ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
		) {
			onResult(false)
			return
		}
		notificationManager.createNotificationChannel(
			NotificationChannel(notificationChannelID, "General", NotificationManager.IMPORTANCE_HIGH)
		)
		if (!notificationManager.areNotificationsEnabled() ||
			notificationManager.getNotificationChannel(notificationChannelID)?.importance == NotificationManager.IMPORTANCE_NONE
		) {
			onResult(false)
			return
		}
		val notification = NotificationCompat.Builder(context, notificationChannelID)
			.setContentTitle(title)
			.setContentText(message)
			.setSmallIcon(R.drawable.ic_launcher_background)
			.setPriority(NotificationCompat.PRIORITY_HIGH)
			.setAutoCancel(true)
			.build()  // finalizes the creation

		val accepted = try {
			notificationManager.notify(Random.nextInt(), notification)
			true
		} catch (_: SecurityException) {
			false
		}
		onResult(accepted)
	}
}
