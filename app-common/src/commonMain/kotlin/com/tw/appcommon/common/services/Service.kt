package com.tw.appcommon.common.services

import io.ktor.http.HttpMethod

abstract class Service<T>(
  open val endpoint: String,
  open val method: HttpMethod,

  open val body: Any? = null
)

