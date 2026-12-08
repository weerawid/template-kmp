package com.tw.appcommon.libs.serialization

import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.*
import kotlinx.serialization.encoding.*
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

/** Replaces the UTC wire format of the old ZonedDateTime adapters; region is not retained. */
@OptIn(ExperimentalTime::class)
object InstantSerializer : KSerializer<Instant> {
  override val descriptor = PrimitiveSerialDescriptor("app.UtcInstant", PrimitiveKind.STRING)
  override fun serialize(encoder: Encoder, value: Instant) {
    encoder.encodeString(Instant.fromEpochSeconds(value.epochSeconds).toString())
  }
  override fun deserialize(decoder: Decoder): Instant {
    val value = decoder.decodeString()
    return try {
      DateFormats.components(value).toInstantUsingOffset()
    } catch (_: IllegalArgumentException) {
      Instant.fromEpochSeconds(0)
    }
  }
}