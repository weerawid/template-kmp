package com.tw.appdomain.repository.identity.model

data class IdentityRegisterVerificationResult (
  val encryptUserAccountId: String,
  val email: String,
  val firstName: String,
  val lastName: String,
  val birthDay: String,
  val phoneNo: String,
  val userType: String,
)
