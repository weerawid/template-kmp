package com.tw.appdata.service.localize

import com.tw.appcommon.common.base.BaseService
import com.tw.appcommon.utils.network.Networkable
import com.tw.appdata.service.localize.model.LocalizeActiveRequest
import com.tw.appdata.service.localize.model.LocalizeActiveResponse
import com.tw.appdata.service.localize.model.LocalizePackRequest
import com.tw.appdata.service.localize.model.LocalizePackResponse
import com.tw.appdata.service.localize.model.LocalizeVersionsResponse
import io.ktor.client.HttpClient

class LocalizeServiceImpl(
  private val baseUrl: String,
  private val httpClient: HttpClient,
  networkable: Networkable
): BaseService(networkable), LocalizeService {
  override suspend fun getLocalizeVersion(): LocalizeVersionsResponse {
    return httpClient.execute(baseUrl, LocalizeApi.GetLocalizeVersions)
  }

  override suspend fun getLocalizePack(body: LocalizePackRequest): LocalizePackResponse {
    return httpClient.execute(baseUrl, LocalizeApi.GetLocalizePack(body))
  }

  override suspend fun getLocalizeActive(body: LocalizeActiveRequest): LocalizeActiveResponse {
    return httpClient.execute(baseUrl, LocalizeApi.GetLocalizeActive(body))
  }
}
