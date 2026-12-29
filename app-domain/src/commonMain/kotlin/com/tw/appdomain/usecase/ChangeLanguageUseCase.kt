package com.tw.appdomain.usecase

import com.tw.appdomain.common.BaseUseCase
import com.tw.appdomain.repository.LocalizeRepository
import com.tw.appdomain.repository.model.LocalizePackModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.single

data class ChangeLanguageParams(val locale: String)

class ChangeLanguageUseCase(
  private val repository: LocalizeRepository
) : BaseUseCase.WithParams<ChangeLanguageParams, LocalizePackModel>() {
  override fun onExecute(params: ChangeLanguageParams): Flow<LocalizePackModel> {
    return repository.fetchLocalize(params.locale)
  }
}
