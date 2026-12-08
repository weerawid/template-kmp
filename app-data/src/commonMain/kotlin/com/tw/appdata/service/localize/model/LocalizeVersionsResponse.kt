package com.tw.appdata.service.localize.model

import com.tw.appdata.entity.localize.LocalizePackEntity
import com.tw.appdomain.repository.model.LocalizeDataModel
import com.tw.appdomain.repository.model.LocalizePackModel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
data class LocalizeVersionsResponse(
  @SerialName("lastUpdateAt") val lastUpdateAt: Instant,
  @SerialName("localize") val localize: List<LocalizeLanguageVersion>
)

@Serializable
data class LocalizeLanguageVersion(
  @SerialName("language_code") val languageCode: String,
  @SerialName("version") val version: Long
)


fun LocalizePackResponse.toResult() = LocalizePackModel(
  locale = locale,
  version = version,
  checksum = checksum,
  lastUpdateAt = lastUpdateAt,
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