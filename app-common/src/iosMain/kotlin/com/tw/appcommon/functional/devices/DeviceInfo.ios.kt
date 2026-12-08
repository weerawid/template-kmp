package com.tw.appcommon.functional.devices

import com.tw.appcommon.utils.extensions.mapEnumValue
import platform.Foundation.NSBundle

actual class DeviceInfo {
  actual fun getAppName(): String {
    return (NSBundle.mainBundle.objectForInfoDictionaryKey("CFBundleDisplayName") as? String)
      ?: (NSBundle.mainBundle.objectForInfoDictionaryKey("CFBundleName") as? String)
      ?: ""
  }

  actual fun getFlavor(): Flavor {
    return (NSBundle.mainBundle
      .objectForInfoDictionaryKey("AppEnvironment") as? String)
      ?.mapEnumValue<Flavor>() ?: Flavor.RELEASE
  }
}