package com.tw.appdata.service.identity

import com.tw.appcommon.common.base.BaseService
import com.tw.appcommon.utils.network.Networkable
import com.tw.appdata.service.identity.model.IdentityRegisterConfirmationRequest
import com.tw.appdata.service.identity.model.IdentityRegisterConfirmationResponse
import com.tw.appdata.service.identity.model.IdentityRegisterVerificationRequest
import com.tw.appdata.service.identity.model.IdentityRegisterVerificationResponse
import com.tw.appdata.service.localize.LocalizeApi
import com.tw.appdata.service.localize.LocalizeApi.GetLocalizeVersions.body
import com.tw.appdata.service.localize.model.LocalizeActiveRequest
import com.tw.appdata.service.localize.model.LocalizeActiveResponse
import com.tw.appdata.service.localize.model.LocalizePackRequest
import com.tw.appdata.service.localize.model.LocalizePackResponse
import com.tw.appdata.service.localize.model.LocalizeVersionsResponse
import io.ktor.client.HttpClient

class IdentityServiceImpl(
  private val baseUrl: String,
  private val httpClient: HttpClient,
  networkable: Networkable
): BaseService(networkable), IdentityService {

  override suspend fun identityRegisterVerification(body: IdentityRegisterVerificationRequest): IdentityRegisterVerificationResponse {
    return httpClient.execute(baseUrl, IdentityApi.PostIdentityRegisterVerification(body))
  }

  override suspend fun identityRegisterConfirmation(body: IdentityRegisterConfirmationRequest): IdentityRegisterConfirmationResponse {
    return httpClient.execute(baseUrl, IdentityApi.PostIdentityRegisterConfirmation(body))
  }
}
