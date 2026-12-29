package com.tw.appdomain.usecase.identity

import com.tw.appdomain.common.BaseUseCase
import com.tw.appdomain.repository.identity.IdentityRepository
import com.tw.appdomain.repository.identity.model.IdentityRegisterVerificationParams
import com.tw.appdomain.repository.identity.model.IdentityRegisterVerificationResult
import kotlinx.coroutines.flow.Flow

class IdentityRegisterVerificationUseCase(
  private val repository: IdentityRepository
): BaseUseCase.WithParams<IdentityRegisterVerificationParams, IdentityRegisterVerificationResult>() {
  override fun onExecute(params: IdentityRegisterVerificationParams): Flow<IdentityRegisterVerificationResult> {
    return repository.registerVerification(params)
  }
}