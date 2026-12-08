package com.tw.appcommon.utils.infomation

import com.tw.appcommon.utils.infomation.data.PlatformType

expect class AppInfo {

  fun getFingerprintUUID(): String?

  fun getApplicationUUID(): String

  fun getDeviceUUID(): String

  fun getAppVersion(): String

  fun getAppBuildNumber(): String

  fun getOSPlatform(): PlatformType

  fun getOSVersion(): String

  fun getDeviceIdentifier(): String?
}