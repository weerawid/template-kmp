package com.tw.features.home.ui.auth

import kotlinx.serialization.Serializable

@Serializable
data class AuthRoute(
  val userHash: String?
)