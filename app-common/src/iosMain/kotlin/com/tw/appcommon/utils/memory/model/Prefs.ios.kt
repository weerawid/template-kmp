package com.tw.appcommon.utils.memory.model

import kotlinx.serialization.json.Json
import platform.Foundation.NSUserDefaults

actual abstract class Prefs(key: String) {
  val prefs = NSUserDefaults(suiteName = key)

  inline fun <reified T> get(key: String): T? =
    prefs.stringForKey(key)?.let {
      Json.decodeFromString<T>(it)
    }

  inline fun <reified T> set(key: String, value: T) {
    prefs.setObject(Json.encodeToString<T>(value), forKey = key)
  }

  fun remove(key: String) {
    prefs.removeObjectForKey(key)
  }
}

inline fun <reified T> Prefs.prefValue(key: String): PrefValue<T> =
  PrefValue(
    read = { get<T>(key) },
    write = { value -> set<T>(key, value) },
  )
