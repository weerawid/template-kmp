package com.tw.appcommon.functional.language

import com.tw.appcommon.utils.extensions.mapEnumValue

enum class LanguageEnum(val code: String) {
  TH("th"),
  EN("en");


  companion object {
    fun mapLanguageTag(tag: String?): LanguageEnum {
      val code = tag?.indexOf("-")?.let { if (it > -1) tag.split("-")[0] else tag }
      return code?.mapEnumValue<LanguageEnum>() ?: TH
    }
  }
}