package com.tw.appdomain.repository.localize.model

import kotlin.time.Instant

data class LocalizeVersionsModel(
  val lastUpdated: Instant,
  val localize: List<LocalizeLanguageVersionModel>
)

data class LocalizeLanguageVersionModel(
  val languageCode: String,
  val version: Long
)