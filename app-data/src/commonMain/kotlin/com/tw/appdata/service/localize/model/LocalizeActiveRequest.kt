package com.tw.appdata.service.localize.model

import com.tw.appdata.entity.localize.LocalizePackEntity
import com.tw.appdomain.repository.model.LocalizeDataModel
import com.tw.appdomain.repository.model.LocalizePackModel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
data class LocalizeActiveRequest(
  @SerialName("locale") val locale: String
)
