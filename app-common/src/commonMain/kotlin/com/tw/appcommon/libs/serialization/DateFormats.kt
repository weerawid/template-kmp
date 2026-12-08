package com.tw.appcommon.libs.serialization

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.UtcOffset
import kotlinx.datetime.format.DateTimeComponents
import kotlinx.datetime.format.char
import kotlinx.serialization.SerializationException

internal object DateFormats {
  private val dayFirst = LocalDate.Format { day(); monthNumber(); year() }
  private val zoned = DateTimeComponents.Format {
    date(LocalDate.Formats.ISO)
    char('T')
    time(LocalTime.Formats.ISO)
    offset(UtcOffset.Formats.ISO)
    char('['); timeZoneId(); char(']')
  }
  private val offsetDateTime = DateTimeComponents.Format {
    date(LocalDate.Formats.ISO)
    char('T')
    time(LocalTime.Formats.ISO)
    offset(UtcOffset.Formats.ISO)
  }
  private val dateWithOffset = DateTimeComponents.Format {
    date(LocalDate.Formats.ISO)
    offset(UtcOffset.Formats.ISO)
  }

  fun components(value: String): DateTimeComponents {
    val parsed = if ('[' in value) zoned.parse(value) else offsetDateTime.parse(value)
    parsed.timeZoneId?.let { TimeZone.of(it) }
    return parsed
  }

  fun date(value: String, allowDayFirst: Boolean = true): LocalDate {
    val parsers = listOf<() -> LocalDate>(
      { LocalDate.parse(value, LocalDate.Formats.ISO_BASIC) },
      { components(value).toLocalDate() },
      { LocalDate.parse(value) },
      { dateWithOffset.parse(value).toLocalDate() }
    ) + if (allowDayFirst) listOf({ LocalDate.parse(value, dayFirst) }) else emptyList()
    for (parse in parsers) {
      try { return parse() } catch (_: IllegalArgumentException) { }
    }
    throw SerializationException("Unable to parse LocalDate '$value'")
  }
}