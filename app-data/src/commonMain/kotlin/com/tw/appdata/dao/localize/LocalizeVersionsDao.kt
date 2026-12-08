package com.tw.appdata.dao.localize

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.tw.appdata.entity.localize.LocalizeVersionsEntity

@Dao
interface LocalizeVersionsDao {
  @Query("SELECT * FROM tbl_localize_versions WHERE locale=:locale")
  suspend fun getLocaleVersions(locale: String): LocalizeVersionsEntity?

  @Upsert
  suspend fun upsert(rows: LocalizeVersionsEntity)
}