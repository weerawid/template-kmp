package com.tw.appdata.repository.localize

import kotlinx.coroutines.flow.MutableStateFlow
import com.tw.appdata.libs.cache.DataSession
import com.tw.appdomain.repository.localize.model.LocalizeDataModel
import com.tw.appdomain.repository.localize.model.LocalizePackModel
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Clock

class LocalizeReaderImplTest {
  private val locale = MutableStateFlow("th")
  private val dataSession = DataSession(Clock.System)
  private val reader = LocalizeReaderImpl(locale, dataSession)

  @Test
  fun returnsTranslationFromCurrentCache() = runTest {
    cache("th", "สวัสดี")
    assertEquals("สวัสดี", reader.getLocalize("hello"))
    cache("th", "ยินดีต้อนรับ")
    assertEquals("ยินดีต้อนรับ", reader.getLocalize("hello"))
  }

  @Test
  fun returnsKeyWhenCacheIsEmpty() = runTest {
    assertEquals("hello", reader.getLocalize("hello"))
  }

  @Test
  fun returnsKeyWhenTranslationIsMissing() = runTest {
    cache("th", "สวัสดี")
    assertEquals("missing", reader.getLocalize("missing"))
  }

  @Test
  fun doesNotReturnTranslationFromPreviousLanguage() = runTest {
    cache("th", "สวัสดี")
    locale.value = "en"
    assertEquals("hello", reader.getLocalize("hello"))
    cache("en", "Hello")
    assertEquals("Hello", reader.getLocalize("hello"))
  }

  private fun cache(locale: String, value: String) {
    dataSession.localize.set(LocalizePackModel(
      locale = locale,
      version = 1,
      checksum = "checksum",
      lastUpdated = Clock.System.now(),
      localizeList = listOf(LocalizeDataModel("hello", value))
    ))
  }
}
