package com.tw.appdomain.repository.model

import kotlin.time.Instant

data class LocalizeVersionsModel(
  val lastUpdateAt: Instant,
  val localize: List<LocalizeLanguageVersionModel>
)

data class LocalizeLanguageVersionModel(
  val languageCode: String,
  val version: Long
)