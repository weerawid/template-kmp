package com.tw.appdomain.usecase

import com.tw.appdomain.common.BaseUseCase
import com.tw.appdomain.repository.LocalizeRepository
import com.tw.appdomain.repository.model.LocalizePackModel
import kotlinx.coroutines.flow.Flow

class FetchLocalizeUseCase(
  private val repository: LocalizeRepository
): BaseUseCase.WithParams<String, LocalizePackModel>() {

  override fun onExecute(params: String): Flow<LocalizePackModel> {
    return repository.fetchLocalize(params)
  }
}