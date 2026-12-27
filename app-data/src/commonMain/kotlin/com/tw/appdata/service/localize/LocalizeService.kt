package com.tw.appdata.service.localize

import com.tw.appcommon.common.services.Service
import com.tw.appdata.service.localize.model.LocalizeActiveRequest
import com.tw.appdata.service.localize.model.LocalizeActiveResponse
import com.tw.appdata.service.localize.model.LocalizePackRequest
import com.tw.appdata.service.localize.model.LocalizePackResponse
import com.tw.appdata.service.localize.model.LocalizeVersionsResponse
import io.ktor.http.HttpMethod

sealed class LocalizeApi<T>(
  override val endpoint: String,
  override val method: HttpMethod,
  override val body: Any? = null
) : Service<T>(endpoint, method, body) {

  object GetLocalizeVersions: LocalizeApi<LocalizeVersionsResponse>(
    endpoint = "/api/prelogin/v1/localize/versions",
    method = HttpMethod.Get
  )

  class GetLocalizePack(
    body: LocalizePackRequest
  ): LocalizeApi<LocalizePackResponse>(
    endpoint =  "/api/prelogin/v1/localize/pack",
    method = HttpMethod.Post,
    body = body
  )

  class GetLocalizeActive(
    body: LocalizeActiveRequest
  ): LocalizeApi<LocalizeActiveResponse>(
    endpoint =  "/api/prelogin/v1/localize/active",
    method = HttpMethod.Post,
    body = body
  )
}

interface LocalizeService {
  suspend fun getLocalizeVersion(): LocalizeVersionsResponse
  suspend fun getLocalizePack(body: LocalizePackRequest): LocalizePackResponse
  suspend fun getLocalizeActive(body: LocalizeActiveRequest): LocalizeActiveResponse
}