package com.tw.appdata.service.localize.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LocalizeActiveResponse(
  @SerialName("activeKeys") val activeKeys: List<String>
)
