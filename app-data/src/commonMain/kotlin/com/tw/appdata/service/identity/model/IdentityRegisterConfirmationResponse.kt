package com.tw.appdata.service.identity.model

import com.tw.appdomain.repository.identity.model.IdentityRegisterConfirmationResult
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class IdentityRegisterConfirmationResponse (
  @SerialName("status") val status: String,
)

fun IdentityRegisterConfirmationResponse.toModel() = IdentityRegisterConfirmationResult(
  status = status,
)