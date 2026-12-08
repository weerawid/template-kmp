package com.tw.appdomain.repository.model

import kotlin.time.Instant

data class LocalizePackModel(
  val locale: String,
  val version: Long,
  val checksum: String,
  val lastUpdateAt: Instant,
  val localizeList: List<LocalizeDataModel>,
)
data class LocalizeDataModel(
  val key: String,
  val value: String
)