package com.tw.appcommon.libs.serialization

import kotlinx.datetime.YearMonth
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.descriptors.*
import kotlinx.serialization.encoding.*

object YearMonthSerializer : KSerializer<YearMonth> {
  override val descriptor = PrimitiveSerialDescriptor("app.YearMonth", PrimitiveKind.STRING)
  override fun serialize(encoder: Encoder, value: YearMonth) = encoder.encodeString(value.toString())
  override fun deserialize(decoder: Decoder): YearMonth {
    val value = decoder.decodeString()
    try { return YearMonth.parse(value) } catch (_: IllegalArgumentException) { }
    try {
      val date = DateFormats.date(value, allowDayFirst = false)
      return YearMonth(date.year, date.month)
    } catch (error: IllegalArgumentException) {
      throw SerializationException("Unable to parse YearMonth '$value'", error)
    }
  }
}