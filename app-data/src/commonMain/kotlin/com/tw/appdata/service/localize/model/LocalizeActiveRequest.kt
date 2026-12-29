package com.tw.appdata.service.localize.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LocalizeActiveRequest(
  @SerialName("locale") val locale: String
)
