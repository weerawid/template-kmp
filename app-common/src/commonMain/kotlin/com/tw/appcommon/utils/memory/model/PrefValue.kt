package com.tw.appcommon.utils.memory.model

expect class PrefValue<T>(
  read: () -> T?,
  write: (T) -> Unit,
) {
  fun getValueOrNull(): T?
  fun getValue(default: T): T
  fun setValue(value: T)
}
