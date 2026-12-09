package com.tw.features.home.ui.auth

import com.tw.appcommon.common.base.BaseRoute
import kotlinx.serialization.Serializable

@Serializable
data class AuthRoute(
  val userHash: String?
): BaseRoute()