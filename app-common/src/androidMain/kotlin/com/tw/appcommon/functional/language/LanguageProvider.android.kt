package com.tw.appcommon.functional.language

import android.content.res.Resources
import androidx.core.os.ConfigurationCompat

actual fun getLanguageDevice(): LanguageEnum {
  return LanguageEnum.mapLanguageTag(ConfigurationCompat.getLocales(
    Resources.getSystem().configuration
  )[0]?.toLanguageTag())
}