package com.tw.appdata.service.identity.model

import com.tw.appdomain.repository.identity.model.IdentityRegisterConfirmationParams
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class IdentityRegisterConfirmationRequest(
  @SerialName("userAccountId") val userAccountId: String,
)

fun IdentityRegisterConfirmationParams.toRequest() = IdentityRegisterConfirmationRequest(
  userAccountId = userAccountId,
)