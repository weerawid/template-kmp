package com.tw.appdata.dao.localize

import androidx.room.Dao
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.Upsert
import com.tw.appdata.dao.RoomDao
import com.tw.appdata.entity.localize.LocalizeVersionsEntity

@Dao
abstract class LocalizeVersionsDao(database: RoomDatabase) : RoomDao(database, "tbl_localize_versions") {

  @Query("SELECT * FROM tbl_localize_versions WHERE locale = :locale")
  abstract suspend fun getLocaleVersions(locale: String): LocalizeVersionsEntity?

  @Upsert
  abstract suspend fun upsert(rows: LocalizeVersionsEntity)
}