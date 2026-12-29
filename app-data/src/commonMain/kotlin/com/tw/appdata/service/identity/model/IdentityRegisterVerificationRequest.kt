package com.tw.appdata.service.identity.model

import com.tw.appdomain.repository.identity.model.IdentityRegisterVerificationParams
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class IdentityRegisterVerificationRequest(
  @SerialName("encryptedRandomKey") val encryptedRandomKey: String,
  @SerialName("encryptedPassword") val encryptedPassword: String,
  @SerialName("email") val email: String,
  @SerialName("firstName") val firstName: String,
  @SerialName("lastName") val lastName: String,
  @SerialName("birthDay") val birthDay: String,
  @SerialName("phoneNo") val phoneNo: String,
  @SerialName("userType") val userType: String,
)

fun IdentityRegisterVerificationParams.toRequest() = IdentityRegisterVerificationRequest(
  encryptedRandomKey = encryptedRandomKey,
  encryptedPassword = encryptedPassword,
  email = email,
  firstName = firstName,
  lastName = lastName,
  birthDay = birthDay,
  phoneNo = phoneNo,
  userType = userType,
)