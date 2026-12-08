package com.tw.appdata.service.localize.model

import com.tw.appdomain.repository.model.LocalizeLanguageVersionModel
import com.tw.appdomain.repository.model.LocalizeVersionsModel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
data class LocalizePackResponse(
  @SerialName("locale") val locale: String,
  @SerialName("version") val version: Long,
  @SerialName("checksum") val checksum: String,
  @SerialName("lastUpdateAt") val lastUpdateAt: Instant,
  @SerialName("localizeList") val localizeList: List<LocalizeData>,
)

@Serializable
data class LocalizeData(
  @SerialName("key") val key: String,
  @SerialName("value") val value: String
)


fun LocalizeVersionsResponse.toResult() = LocalizeVersionsModel(
  lastUpdateAt = lastUpdateAt,
  localize = localize.map { it.toResult() }
)

fun LocalizeLanguageVersion.toResult() = LocalizeLanguageVersionModel(
  languageCode = languageCode,
  version = version
)