package com.tw.appdomain.usecase.localize

import com.tw.appdomain.common.BaseUseCase
import com.tw.appdomain.repository.localize.LocalizeRepository
import com.tw.appdomain.repository.localize.model.LocalizePackModel
import kotlinx.coroutines.flow.Flow

class FetchLocalizeUseCase(
  private val repository: LocalizeRepository
): BaseUseCase.WithParams<String, LocalizePackModel>() {

  override fun onExecute(params: String): Flow<LocalizePackModel> {
    return repository.fetchLocalize(params)
  }
}