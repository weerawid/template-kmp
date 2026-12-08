package com.tw.appcommon.libs.serialization

import kotlinx.datetime.LocalDate
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.nullable
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

/** Accepts legacy date formats and treats empty/zero dates as null. Writes yyyyMMdd. */
@OptIn(ExperimentalSerializationApi::class)
object LocalDateSerializer : KSerializer<LocalDate?> {
  override val descriptor = PrimitiveSerialDescriptor("app.LocalDate", PrimitiveKind.STRING).nullable


  override fun serialize(encoder: Encoder, value: LocalDate?) {
    if (value == null) encoder.encodeNull()
    else encoder.encodeString(LocalDate.Formats.ISO_BASIC.format(value))
  }

  override fun deserialize(decoder: Decoder): LocalDate? {
    if (!decoder.decodeNotNullMark()) return decoder.decodeNull()
    val value = decoder.decodeString()
    return if (value.isEmpty() || value == "0000-00-00") null else DateFormats.date(value)
  }
}

/** Same accepted inputs as LocalDateSerializer, but writes yyyy-MM-dd. */
@OptIn(ExperimentalSerializationApi::class)
object LocalDateToIsoLocalDateSerializer : KSerializer<LocalDate?> {
  override val descriptor = PrimitiveSerialDescriptor("app.IsoLocalDate", PrimitiveKind.STRING).nullable
  override fun serialize(encoder: Encoder, value: LocalDate?) {
    if (value == null) encoder.encodeNull() else encoder.encodeString(value.toString())
  }
  override fun deserialize(decoder: Decoder): LocalDate? = LocalDateSerializer.deserialize(decoder)
}