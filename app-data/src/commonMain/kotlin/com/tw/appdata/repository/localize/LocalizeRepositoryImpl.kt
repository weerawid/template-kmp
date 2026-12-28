package com.tw.appdata.repository.localize

import com.tw.appcommon.module.LanguageManager
import com.tw.appdata.dao.localize.LocalizePackDao
import com.tw.appdata.dao.localize.LocalizeVersionsDao
import com.tw.appdata.entity.localize.LocalizeVersionsEntity
import com.tw.appdata.entity.localize.toModel
import com.tw.appdata.libs.cache.DataSession
import com.tw.appdata.libs.cache.utils.withCache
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

  override fun fetchLocalize(): Flow<LocalizePackModel> {
    val locale = languageManager.locale.value.code
    return combine(
      findLocalizeVersion(locale),
      activeLocalize(locale)
    ){ Pair(it[0] as LocalizeLanguageVersionModel?, it[1] as LocalizeActiveResponse?) }
      .map { (remote, active) ->
        var local = localizeVersionsDao.getLocaleVersions(locale)
        val shouldUpdate = local == null || remote == null || remote.version > local.versions
        val shouldReset = local == null || remote == null || remote.version < local.versions || remote.version == 0L

        val result = if (shouldUpdate || shouldReset) {
          if (shouldReset) {
            local = null

            localizeVersionsDao.truncateTable()
            localizePackDao.truncateTable()
          }

          val request = LocalizePackRequest(locale = locale, local?.checksum)
          val localizeModel = services.getLocalizePack(request).toResult()
          val localizeEntity = localizeModel.toEntity()

          val localizeVersion = LocalizeVersionsEntity(
            locale = locale,
            versions = remote?.version ?: 0,
            checksum = localizeModel.checksum,
            lastCheckedAt = localizeModel.lastUpdated
          )

          localizeVersionsDao.upsert(localizeVersion)
          localizePackDao.upsertAll(localizeEntity)

          localizeEntity.toModel(local)
        } else {
          localizePackDao.getAll().toModel(local)
        }

        val localActive = localizePackDao.getAllLocalizeKey(locale)
        val localizeNotActive = localActive.filterNot { it in (active?.activeKeys ?: emptyList()) }

        localizePackDao.deleteSelected(locale,localizeNotActive)
        return@map result
      }.withCache(dataSession.localize)
  }
}