package com.tw.appcommon.utils.memory.model

actual class PrefValue<T> actual constructor(
  private val read: () -> T?,
  private val write: (T) -> Unit,
) {
  actual fun getValueOrNull(): T? = read()
  actual fun getValue(default: T): T = read() ?: default
  actual fun setValue(value: T) {
    write(value)
  }
}
