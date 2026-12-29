package com.tw.appdata.entity.localize

import androidx.room.ColumnInfo
import androidx.room.Entity
import com.tw.appcommon.functional.language.LanguageEnum
import com.tw.appdomain.repository.localize.model.LocalizeDataModel
import com.tw.appdomain.repository.localize.model.LocalizePackModel
import kotlin.time.Clock

@Entity(
  tableName = "tbl_localize_pack",
  primaryKeys = ["localize_key", "locale"]
)
data class LocalizePackEntity (
  @ColumnInfo(name = "localize_key") val localizeKey: String,
  @ColumnInfo(name = "locale") val locale: String,
  @ColumnInfo(name = "localize_value") val localizeValue: String
)

fun List<LocalizePackEntity>.toModel(versionEntity: LocalizeVersionsEntity? = null): LocalizePackModel {
  return LocalizePackModel(
    locale = versionEntity?.locale ?: LanguageEnum.TH.code,
    version = versionEntity?.versions ?: 0,
    checksum = versionEntity?.checksum.orEmpty(),
    lastUpdated = versionEntity?.lastCheckedAt ?: Clock.System.now(),
    localizeList = this.map {
      LocalizeDataModel(
        key = it.localizeKey,
        value = it.localizeValue
      )
    }
  )
}