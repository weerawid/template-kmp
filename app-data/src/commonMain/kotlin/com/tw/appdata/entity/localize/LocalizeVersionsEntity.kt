package com.tw.appdata.entity.localize

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.tw.appdomain.repository.localize.model.LocalizeLanguageVersionModel
import com.tw.appdomain.repository.localize.model.LocalizeVersionsModel
import kotlin.time.Instant

@Entity(tableName = "tbl_localize_versions")
data class LocalizeVersionsEntity(
  @ColumnInfo("locale") @PrimaryKey  val locale: String,
  @ColumnInfo("versions") val versions: Long,
  @ColumnInfo("checksum") val checksum: String?,
  @ColumnInfo("last_checked_at") val lastCheckedAt: Instant
)

fun List<LocalizeVersionsEntity>.toModel(): LocalizeVersionsModel {
  return LocalizeVersionsModel(
    lastUpdated = this.maxBy { it.lastCheckedAt }.lastCheckedAt,
    localize = this.map { l ->
      LocalizeLanguageVersionModel(
        languageCode = l.locale,
        version = l.versions
      )
    }
  )
}