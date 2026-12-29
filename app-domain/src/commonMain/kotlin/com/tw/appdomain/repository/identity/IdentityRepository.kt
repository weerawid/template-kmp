package com.tw.appdomain.repository.identity

import com.tw.appdomain.repository.identity.model.IdentityRegisterConfirmationParams
import com.tw.appdomain.repository.identity.model.IdentityRegisterConfirmationResult
import com.tw.appdomain.repository.identity.model.IdentityRegisterVerificationParams
import com.tw.appdomain.repository.identity.model.IdentityRegisterVerificationResult
import kotlinx.coroutines.flow.Flow

interface IdentityRepository {
  fun registerVerification(params: IdentityRegisterVerificationParams): Flow<IdentityRegisterVerificationResult>
  fun registerConfirmation(params: IdentityRegisterConfirmationParams): Flow<IdentityRegisterConfirmationResult>
}