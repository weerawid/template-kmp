package com.tw.appdata.dao.localize

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.Transaction
import androidx.room.Upsert
import com.tw.appdata.dao.RoomDao
import com.tw.appdata.entity.localize.LocalizePackEntity

@Dao
abstract class LocalizePackDao(database: RoomDatabase): RoomDao(database, "tbl_localize_pack") {
  @Query("SELECT * FROM tbl_localize_pack WHERE locale = :locale")
  abstract suspend fun getAll(locale: String): List<LocalizePackEntity>

  @Query("SELECT * FROM tbl_localize_pack WHERE locale=:local AND localize_key=:key")
  abstract suspend fun getLocalize(key: String, local: String): List<LocalizePackEntity>

  @Upsert
  abstract suspend fun upsertAll(rows: List<LocalizePackEntity>)

  @Query("""
        DELETE FROM tbl_localize_pack
        WHERE `localize_key` IN (:keys)
          AND locale = :locale
    """)
  abstract suspend fun deleteSelected(locale: String, keys: List<String>)

  @Query("SELECT localize_key FROM tbl_localize_pack WHERE locale = :locale")
  abstract suspend fun getAllLocalizeKey(locale: String): List<String>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  abstract suspend fun insertAll(rows: List<LocalizePackEntity>)
}
