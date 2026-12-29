package com.tw.appdata.service.identity.model

import com.tw.appdomain.repository.identity.model.IdentityRegisterVerificationResult
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class IdentityRegisterVerificationResponse (
  @SerialName("encryptUserAccountId") val encryptUserAccountId: String,
  @SerialName("email") val email: String,
  @SerialName("firstName") val firstName: String,
  @SerialName("lastName") val lastName: String,
  @SerialName("birthDay") val birthDay: String,
  @SerialName("phoneNo") val phoneNo: String,
  @SerialName("userType") val userType: String,
)

fun IdentityRegisterVerificationResponse.toModel() = IdentityRegisterVerificationResult(
  encryptUserAccountId = encryptUserAccountId,
  email = email,
  firstName = firstName,
  lastName = lastName,
  birthDay = birthDay,
  phoneNo = phoneNo,
  userType = userType,
)