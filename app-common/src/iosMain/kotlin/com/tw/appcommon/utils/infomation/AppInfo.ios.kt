package com.tw.appcommon.utils.infomation

import com.tw.appcommon.utils.infomation.data.PlatformType
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.toKString
import platform.Foundation.NSBundle
import platform.Foundation.NSFileManager
import platform.Foundation.NSURL
import platform.UIKit.UIApplication
import platform.UIKit.UIDevice
import platform.posix.uname
import platform.posix.utsname
import kotlin.experimental.ExperimentalNativeApi

actual class AppInfo {
  actual fun getFingerprintUUID(): String? = getFingerprint()
    .takeIf {
      (isJailbroken() || isSimulator()).not()
    }
    ?.firstOrNull()?.uppercase()

  actual fun getApplicationUUID(): String =
    requireNotNull(NSBundle.mainBundle.bundleIdentifier) {
      "Bundle ID is unavailable"
    }

  actual fun getDeviceUUID(): String =
    requireNotNull(
      UIDevice.currentDevice.identifierForVendor?.UUIDString
    ) {
      "Device ID is unavailable; retry later"
    }


  actual fun getAppVersion(): String = NSBundle.mainBundle.infoDictionary?.get("CFBundleShortVersionString") as? String ?: "1.0.0"

  actual fun getAppBuildNumber(): String = NSBundle.mainBundle.infoDictionary?.get("CFBundleVersion") as? String ?: "1"

  actual fun getOSPlatform(): PlatformType = PlatformType.IOS

  actual fun getOSVersion(): String  = UIDevice.currentDevice.systemVersion

  actual fun getDeviceIdentifier(): String? = getIosHardwareIdentifier().takeIf { !isSimulator() }

  private fun getFingerprint(): String =  UIDevice.currentDevice.identifierForVendor?.UUIDString ?: "unknown-ios"

  @OptIn(ExperimentalNativeApi::class)
  private fun isSimulator(): Boolean {
    return Platform.cpuArchitecture.name.contains("X64") ||
        UIDevice.currentDevice.name.contains("Simulator", ignoreCase = true)
  }

  private fun isJailbroken(): Boolean {
    if (isSimulator()) return true

    val suspiciousPaths = listOf(
      "/Applications/Cydia.app",
      "/Library/MobileSubstrate/MobileSubstrate.dylib",
      "/bin/bash",
      "/usr/sbin/sshd",
      "/etc/apt",
      "/private/var/lib/apt/"
    )
    val fileManager = NSFileManager.defaultManager
    if (suspiciousPaths.any { fileManager.fileExistsAtPath(it) }) return true

    // เช็ก URL Scheme ของ Cydia
    val cydiaUrl = NSURL.URLWithString("cydia://package/com.example.package")
    if (cydiaUrl != null && UIApplication.sharedApplication.canOpenURL(cydiaUrl)) return true

    return false
  }

  @OptIn(ExperimentalForeignApi::class)
  fun getIosHardwareIdentifier(): String {
    memScoped {
      val systemInfo = alloc<utsname>()
      uname(systemInfo.ptr)
      return systemInfo.machine.toKString()
    }
  }
}