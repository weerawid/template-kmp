package com.tw.appdata.service.identity

import com.tw.appcommon.common.services.Service
import com.tw.appdata.service.identity.model.IdentityRegisterConfirmationRequest
import com.tw.appdata.service.identity.model.IdentityRegisterConfirmationResponse
import com.tw.appdata.service.identity.model.IdentityRegisterVerificationRequest
import com.tw.appdata.service.identity.model.IdentityRegisterVerificationResponse
import com.tw.appdata.service.localize.model.LocalizeActiveRequest
import com.tw.appdata.service.localize.model.LocalizeActiveResponse
import com.tw.appdata.service.localize.model.LocalizePackRequest
import com.tw.appdata.service.localize.model.LocalizePackResponse
import com.tw.appdata.service.localize.model.LocalizeVersionsResponse
import io.ktor.http.HttpMethod

sealed class IdentityApi<T>(
  override val endpoint: String,
  override val method: HttpMethod,
  override val body: Any? = null
) : Service<T>(endpoint, method, body) {

  class PostIdentityRegisterVerification(
    body: IdentityRegisterVerificationRequest
  ): IdentityApi<IdentityRegisterVerificationResponse>(
    endpoint = "/api/identity/v1/register/verification",
    method = HttpMethod.Post,
    body = body
  )

  class PostIdentityRegisterConfirmation(
    body: IdentityRegisterConfirmationRequest
  ): IdentityApi<IdentityRegisterConfirmationResponse>(
    endpoint =  "/api/identity/v1/register/confirmation",
    method = HttpMethod.Post,
    body = body
  )
}

interface IdentityService {
  suspend fun identityRegisterVerification(body: IdentityRegisterVerificationRequest): IdentityRegisterVerificationResponse
  suspend fun identityRegisterConfirmation(body: IdentityRegisterConfirmationRequest): IdentityRegisterConfirmationResponse
}