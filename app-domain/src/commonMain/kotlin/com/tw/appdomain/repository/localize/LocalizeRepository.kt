package com.tw.appdomain.repository.localize

import com.tw.appdomain.repository.localize.model.LocalizeLanguageVersionModel
import com.tw.appdomain.repository.localize.model.LocalizePackModel
import com.tw.appdomain.repository.localize.model.LocalizeVersionsModel
import kotlinx.coroutines.flow.Flow

interface LocalizeRepository {
  fun checkLocalizeVersion(): Flow<LocalizeVersionsModel>
  fun findLocalizeVersion(locale: String): Flow<LocalizeLanguageVersionModel?>
  fun fetchLocalize(locale: String): Flow<LocalizePackModel>
}
