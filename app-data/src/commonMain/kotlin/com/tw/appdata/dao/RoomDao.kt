package com.tw.appdata.dao

import androidx.room.RoomDatabase
import androidx.room.execSQL
import androidx.room.useWriterConnection

abstract class RoomDao(
  private val database: RoomDatabase,
  table: String,
) {
  private val quotedTable = "\"" + table.replace("\"", "\"\"") + "\""

  suspend fun truncateTable() {
    database.useWriterConnection { connection ->
      connection.execSQL("DELETE FROM $quotedTable")
    }
  }
}