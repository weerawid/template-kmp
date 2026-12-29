package com.tw.appdata.service.localize.model

import com.tw.appdata.entity.localize.LocalizePackEntity
import com.tw.appdomain.repository.localize.model.LocalizeDataModel
import com.tw.appdomain.repository.localize.model.LocalizePackModel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
data class LocalizeVersionsResponse(
  @SerialName("lastUpdated") val lastUpdated: Instant,
  @SerialName("localize") val localize: List<LocalizeLanguageVersion>
)

@Serializable
data class LocalizeLanguageVersion(
  @SerialName("languageCode") val languageCode: String,
  @SerialName("version") val version: Long
)


fun LocalizePackResponse.toResult() = LocalizePackModel(
  locale = locale,
  version = version,
  checksum = checksum,
  lastUpdated = lastUpdated,
  localizeList = localizeList.map { it.toResult() }
)

fun LocalizeData.toResult() = LocalizeDataModel(
  key = key,
  value = value
)

fun LocalizePackModel.toEntity(): List<LocalizePackEntity> {
  return this.localizeList.map { localize ->
    LocalizePackEntity(
      localizeKey = localize.key,
      locale = locale,
      localizeValue = localize.value
    )
  }
}