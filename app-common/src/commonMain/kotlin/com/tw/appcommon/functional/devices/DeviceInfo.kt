package com.tw.appcommon.functional.devices

expect class DeviceInfo {
  fun getAppName(): String
  fun getFlavor(): Flavor
}