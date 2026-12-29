package com.tw.appdomain.repository

import com.tw.appdomain.repository.model.LocalizeLanguageVersionModel
import com.tw.appdomain.repository.model.LocalizePackModel
import com.tw.appdomain.repository.model.LocalizeVersionsModel
import kotlinx.coroutines.flow.Flow

interface LocalizeRepository {
  fun checkLocalizeVersion(): Flow<LocalizeVersionsModel>
  fun findLocalizeVersion(locale: String): Flow<LocalizeLanguageVersionModel?>
  fun fetchLocalize(locale: String): Flow<LocalizePackModel>
  fun applyLanguage(pack: LocalizePackModel)
}
