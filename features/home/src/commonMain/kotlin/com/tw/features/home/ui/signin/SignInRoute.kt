package com.tw.features.home.ui.signin

import com.tw.appcommon.common.base.BaseRoute
import kotlinx.serialization.Serializable

@Serializable
data class SignInRoute(
  val userHash: String?
): BaseRoute()