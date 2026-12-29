package com.tw.appdata.repository.identity

import com.tw.appcommon.module.LanguageManager
import com.tw.appdata.dao.localize.LocalizePackDao
import com.tw.appdata.dao.localize.LocalizeVersionsDao
import com.tw.appdata.entity.localize.LocalizeVersionsEntity
import com.tw.appdata.entity.localize.toModel
import com.tw.appdata.libs.cache.DataSession
import com.tw.appdata.libs.cache.utils.withCache
import com.tw.appdata.service.identity.IdentityService
import com.tw.appdata.service.identity.model.toModel
import com.tw.appdata.service.identity.model.toRequest
import com.tw.appdata.service.localize.LocalizeService
import com.tw.appdata.service.localize.model.LocalizeActiveRequest
import com.tw.appdata.service.localize.model.LocalizeActiveResponse
import com.tw.appdata.service.localize.model.LocalizePackRequest
import com.tw.appdata.service.localize.model.toEntity
import com.tw.appdata.service.localize.model.toResult
import com.tw.appdomain.repository.identity.IdentityRepository
import com.tw.appdomain.repository.identity.model.IdentityRegisterConfirmationParams
import com.tw.appdomain.repository.identity.model.IdentityRegisterConfirmationResult
import com.tw.appdomain.repository.identity.model.IdentityRegisterVerificationParams
import com.tw.appdomain.repository.identity.model.IdentityRegisterVerificationResult
import com.tw.appdomain.repository.localize.LocalizeRepository
import com.tw.appdomain.repository.localize.model.LocalizeLanguageVersionModel
import com.tw.appdomain.repository.localize.model.LocalizePackModel
import com.tw.appdomain.repository.localize.model.LocalizeVersionsModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map


class IdentityRepositoryImpl(
  private val services: IdentityService,
): IdentityRepository {
  override fun registerVerification(params: IdentityRegisterVerificationParams): Flow<IdentityRegisterVerificationResult> {
    return flow { emit(services.identityRegisterVerification(params.toRequest()).toModel()) }
  }

  override fun registerConfirmation(params: IdentityRegisterConfirmationParams): Flow<IdentityRegisterConfirmationResult> {
    return flow { emit(services.identityRegisterConfirmation(params.toRequest()).toModel()) }
  }
}
