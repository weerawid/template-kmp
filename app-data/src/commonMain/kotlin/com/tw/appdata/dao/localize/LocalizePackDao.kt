package com.tw.appdata.dao.localize

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.tw.appdata.entity.localize.LocalizePackEntity

@Dao
interface LocalizePackDao {
  @Query("SELECT * FROM tbl_localize_pack")
  suspend fun getAll(): List<LocalizePackEntity>

  @Query("SELECT * FROM tbl_localize_pack WHERE locale=:local AND localize_key=:key")
  suspend fun getLocalize(key: String, local: String): List<LocalizePackEntity>

  @Upsert
  suspend fun upsertAll(rows: List<LocalizePackEntity>)

  @Query("""
        DELETE FROM tbl_localize_pack
        WHERE `localize_key` IN (:keys)
          AND locale = :locale
    """)
  suspend fun deleteSelected(locale: String, keys: List<String>)

  @Query("SELECT localize_key FROM tbl_localize_pack WHERE locale = :locale")
  suspend fun getAllLocalizeKey(locale: String): List<String>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertAll(rows: List<LocalizePackEntity>)
}
