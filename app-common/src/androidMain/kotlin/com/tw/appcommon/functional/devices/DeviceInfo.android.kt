package com.tw.appcommon.functional.devices

import android.content.Context
import com.tw.appcommon.di.AndroidAppAction
import com.tw.appcommon.utils.extensions.mapEnumValue

actual class DeviceInfo(
  private val context: Context,
  private val appAction: AndroidAppAction
) {

  actual fun getAppName() = context.applicationInfo.loadLabel(context.packageManager).toString()

  actual fun getFlavor(): Flavor = appAction.getFlavor().mapEnumValue<Flavor>() ?: Flavor.RELEASE
}