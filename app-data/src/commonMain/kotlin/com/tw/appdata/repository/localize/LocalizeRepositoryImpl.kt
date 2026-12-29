package com.tw.appdata.repository.localize

import com.tw.appcommon.module.LanguageManager
import com.tw.appdata.dao.localize.LocalizePackDao
import com.tw.appdata.dao.localize.LocalizeVersionsDao
import com.tw.appdata.entity.localize.LocalizeVersionsEntity
import com.tw.appdata.entity.localize.toModel
import com.tw.appdata.libs.cache.DataSession
import com.tw.appdata.libs.cache.utils.withCache
import com.tw.appdata.libs.localize.Localize
import com.tw.appdata.service.localize.LocalizeService
import com.tw.appdata.service.localize.model.LocalizeActiveRequest
import com.tw.appdata.service.localize.model.LocalizeActiveResponse
import com.tw.appdata.service.localize.model.LocalizePackRequest
import com.tw.appdata.service.localize.model.toEntity
import com.tw.appdata.service.localize.model.toResult
import com.tw.appdomain.repository.LocalizeRepository
import com.tw.appdomain.repository.model.LocalizeLanguageVersionModel
import com.tw.appdomain.repository.model.LocalizePackModel
import com.tw.appdomain.repository.model.LocalizeVersionsModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map


class LocalizeRepositoryImpl(
  private val languageManager: LanguageManager,
  private val localizeVersionsDao: LocalizeVersionsDao,
  private val localizePackDao: LocalizePackDao,
  private val services: LocalizeService,
  private val dataSession: DataSession
): LocalizeRepository {

  override fun applyLanguage(pack: LocalizePackModel) {
    languageManager.setLocale(pack.locale)
    Localize.setSession(pack)
  }

  override fun checkLocalizeVersion(): Flow<LocalizeVersionsModel> {
    return flow {
      val result = services.getLocalizeVersion()
      emit(result.toResult())
    }.flowOn(Dispatchers.IO)
  }

  override fun findLocalizeVersion(locale: String): Flow<LocalizeLanguageVersionModel?> {
    return checkLocalizeVersion().map { remote ->
      remote.localize.firstOrNull { it.languageCode == locale  }
    }
  }

  private fun activeLocalize(locale: String): Flow<LocalizeActiveResponse> {
    return flow {
      val request = LocalizeActiveRequest(locale = locale)
      val result = services.getLocalizeActive(request)
      emit(result)
    }.flowOn(Dispatchers.IO)
  }

  override fun fetchLocalize(locale: String): Flow<LocalizePackModel> {
    return combine(findLocalizeVersion(locale), activeLocalize(locale)) { remote, active ->
      val local = localizeVersionsDao.getLocaleVersions(locale)
      val version = if (local == null || remote == null || remote.version != local.versions || remote.version == 0L) {
        val checksum = local?.checksum?.takeIf { remote != null && remote.version > local.versions }
        val pack = services.getLocalizePack(LocalizePackRequest(locale, checksum)).toResult()
        check(pack.locale == locale)
        localizePackDao.upsertAll(pack.toEntity())
        val updated = LocalizeVersionsEntity(locale, pack.version, pack.checksum, pack.lastUpdated)
        localizeVersionsDao.upsert(updated)
        updated
      } else {
        local
      }

      val activeKeys = active.activeKeys.toSet()
      val rows = localizePackDao.getAll(locale)
      val inactive = rows.map { it.localizeKey }.filterNot { it in activeKeys }
      if (inactive.isNotEmpty()) localizePackDao.deleteSelected(locale, inactive)
      rows.filter { it.localizeKey in activeKeys }.toModel(version)
    }.withCache(dataSession.localize, ignoreCache = dataSession.localize.get()?.locale != locale)
  }
}
