package com.tw.appdata.converter

import androidx.room.TypeConverter
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
class LocalDateTimeConverter {
  @TypeConverter
  fun encode(value: Instant?): String? =
    value?.toString()

  @TypeConverter
  fun decode(value: String?): Instant? =
    value?.let { Instant.parse(it) }
}