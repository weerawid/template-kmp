package com.tw.appcommon.utils.memory.model

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import kotlinx.serialization.json.Json

actual abstract class Prefs(val context: Context, key: String) {

  val prefs: SharedPreferences = context.getSharedPreferences(key, Context.MODE_PRIVATE)

  inline fun <reified T> get(key: String): T? =
    prefs.getString(key, null)?.let {
      Json.decodeFromString<T>(it)
    }

  inline fun <reified T> set(key: String, value: T) {
    prefs.edit {
      putString(key, Json.encodeToString<T>(value))
    }
  }

  fun remove(key: String) {
    prefs.edit { remove(key) }
  }
}

inline fun <reified T> Prefs.prefValue(key: String): PrefValue<T> =
  PrefValue(
    read = { get<T>(key) },
    write = { value -> set<T>(key, value) },
  )