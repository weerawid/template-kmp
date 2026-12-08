package com.tw.appdata.service.localize.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LocalizePackRequest(
  @SerialName("locale") val locale: String,
  @SerialName("checksum") val checksum: String?
)
