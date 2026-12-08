package com.tw.appcommon.functional.language

import platform.Foundation.NSLocale
import platform.Foundation.preferredLanguages

actual fun getLanguageDevice(): LanguageEnum {
  return LanguageEnum.mapLanguageTag(NSLocale.preferredLanguages.firstOrNull() as? String)
}