package com.tw.appdomain.repository.identity.model

data class IdentityRegisterVerificationParams(
  val encryptedRandomKey: String,
  val encryptedPassword: String,
  val email: String,
  val firstName: String,
  val lastName: String,
  val birthDay: String,
  val phoneNo: String,
  val userType: String,
)