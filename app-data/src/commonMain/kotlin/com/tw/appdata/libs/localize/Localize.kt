package com.tw.appdata.libs.localize

import com.tw.appdomain.repository.model.LocalizePackModel

object Localize {
  private var localize: LocalizePackModel? = null

  fun get(key: String) = localize?.localizeList?.first { it.key == key }?.value ?: key

  fun setSession(localizePack: LocalizePackModel) {
    this.localize = localizePack
  }
}