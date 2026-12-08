package com.tw.appcommon.functional.permissions

import androidx.compose.runtime.Composable


interface PermissionRequest<T> {
  suspend fun getStatus(): T
  suspend fun  requestPermission(): T
  fun openSetting()
}