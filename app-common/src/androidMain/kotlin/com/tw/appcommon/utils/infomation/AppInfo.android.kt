package com.tw.appcommon.utils.infomation

import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings
import com.tw.appcommon.utils.infomation.data.PlatformType
import java.io.File
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException
import java.util.UUID

actual class AppInfo(private val context: Context) {

  private val packageName = context.packageName
  private val packageManager = context.packageManager

  actual fun getFingerprintUUID(): String? = getFingerprint()
    .takeIf {
      (isRooted() || isEmulator()).not()
    }
    ?.firstOrNull().let  { UUID.nameUUIDFromBytes(it).toString().uppercase() }

  actual fun getApplicationUUID(): String = packageName.toByteArray().let { UUID.nameUUIDFromBytes(it).toString().uppercase() }

  @SuppressLint("HardwareIds")
  actual fun getDeviceUUID(): String =  Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)


  actual fun getAppVersion(): String = getApplicationVersion()


  actual fun getAppBuildNumber(): String = getApplicationBuildVersionNumber()


  actual fun getOSPlatform(): PlatformType = PlatformType.ANDROID

  actual fun getOSVersion(): String = Build.VERSION.RELEASE

  actual fun getDeviceIdentifier(): String? = "${Build.MANUFACTURER} ${Build.MODEL}".takeIf { !isEmulator() }

  private fun getFingerprint(): List<ByteArray> {
    val fingerPrintList = ArrayList<ByteArray>()

    try {
      val packageInfo: PackageInfo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
        packageManager.getPackageInfo(packageName, PackageManager.GET_SIGNING_CERTIFICATES)
      } else {
        packageManager.getPackageInfo(packageName, PackageManager.GET_SIGNATURES)
      }

      val signatures = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
        packageInfo.signingInfo?.apkContentsSigners.orEmpty()
      } else {
        packageInfo.signatures.orEmpty()
      }

      for (signature in signatures) {
        val md: MessageDigest = MessageDigest.getInstance("SHA-256")
        md.update(signature.toByteArray())
        val digest: ByteArray = md.digest()
        fingerPrintList.add(digest)
      }
    } catch (e: PackageManager.NameNotFoundException) {
      e.printStackTrace()
    } catch (e: NoSuchAlgorithmException) {
      e.printStackTrace()
    }

    return fingerPrintList
  }

  private fun isEmulator(): Boolean {
    return (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic"))
        || Build.FINGERPRINT.contains("generic")
        || Build.MODEL.contains("Emulator")
        || Build.MODEL.contains("Android SDK built for x86")
  }

  private fun isRooted(): Boolean {
    val buildTags = Build.TAGS
    if (buildTags != null && buildTags.contains("test-keys")) return true

    val paths = arrayOf(
      "/system/app/Superuser.apk",
      "/sbin/su",
      "/system/bin/su",
      "/system/xbin/su",
      "/data/local/xbin/su",
      "/data/local/bin/su"
    )
    return paths.any { File(it).exists() }
  }

  private fun getApplicationVersion(): String {
    return try {
      val pInfo = context.packageManager.getPackageInfo(context.packageName, 0)
      pInfo.versionName ?: "1.0.0"
    } catch (e: Exception) {
      "1.0.0"
    }
  }

  private fun getApplicationBuildVersionNumber(): String {
    return try {
      val pInfo = context.packageManager.getPackageInfo(context.packageName, 0)
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
        pInfo.longVersionCode.toString()
      } else {
        @Suppress("DEPRECATION")
        pInfo.versionCode.toString()
      }
    } catch (e: Exception) {
      "1"
    }
  }
}