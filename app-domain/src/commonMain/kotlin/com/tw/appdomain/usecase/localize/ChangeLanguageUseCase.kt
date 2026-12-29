package com.tw.appdomain.usecase.localize

import com.tw.appdomain.common.BaseUseCase
import com.tw.appdomain.repository.localize.LocalizeRepository
import com.tw.appdomain.repository.localize.model.LocalizePackModel
import kotlinx.coroutines.flow.Flow

data class ChangeLanguageParams(val locale: String)

class ChangeLanguageUseCase(
  private val repository: LocalizeRepository
) : BaseUseCase.WithParams<ChangeLanguageParams, LocalizePackModel>() {
  override fun onExecute(params: ChangeLanguageParams): Flow<LocalizePackModel> {
    return repository.fetchLocalize(params.locale)
  }
}
