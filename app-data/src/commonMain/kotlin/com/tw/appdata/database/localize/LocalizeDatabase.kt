package com.tw.appdata.database.localize

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.ConstructedBy
import androidx.room.RoomDatabaseConstructor
import com.tw.appdata.converter.LocalDateTimeConverter
import com.tw.appdata.dao.localize.LocalizePackDao
import com.tw.appdata.dao.localize.LocalizeVersionsDao
import com.tw.appdata.entity.localize.LocalizePackEntity
import com.tw.appdata.entity.localize.LocalizeVersionsEntity

@ConstructedBy(LocalizeDatabaseConstructor::class)
@Database(
  entities = [
    LocalizePackEntity::class,
    LocalizeVersionsEntity::class
  ],
  version = 2
)
@TypeConverters(LocalDateTimeConverter::class)
abstract class LocalizeDatabase: RoomDatabase() {
  abstract fun getLocalizeVersionsDao(): LocalizeVersionsDao
  abstract fun getLocalizePackDao(): LocalizePackDao
}

@Suppress("KotlinNoActualForExpect")
expect object LocalizeDatabaseConstructor :
  RoomDatabaseConstructor<LocalizeDatabase> {
  override fun initialize(): LocalizeDatabase
}