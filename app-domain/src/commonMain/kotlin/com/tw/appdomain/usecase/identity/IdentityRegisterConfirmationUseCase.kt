package com.tw.appdomain.usecase.identity

import com.tw.appdomain.common.BaseUseCase
import com.tw.appdomain.repository.identity.IdentityRepository
import com.tw.appdomain.repository.identity.model.IdentityRegisterConfirmationParams
import com.tw.appdomain.repository.identity.model.IdentityRegisterConfirmationResult
import kotlinx.coroutines.flow.Flow

class IdentityRegisterConfirmationUseCase(
  private val repository: IdentityRepository
): BaseUseCase.WithParams<IdentityRegisterConfirmationParams, IdentityRegisterConfirmationResult>() {
  override fun onExecute(params: IdentityRegisterConfirmationParams): Flow<IdentityRegisterConfirmationResult> {
    return repository.registerConfirmation(params)
  }
}