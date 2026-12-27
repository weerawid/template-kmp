package com.tw.appdata.libs.localize

import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.allStringResources
import com.tw.appdomain.repository.model.LocalizePackModel
import org.jetbrains.compose.resources.getString

object Localize {
  private var localize: LocalizePackModel? = null

  suspend fun get(key: String): String {
    val localizePack = localize?.localizeList?.firstOrNull { it.key == key }?.value
    val resourcePack = Res.allStringResources[key]?.let { getString(it) }
    return localizePack ?: resourcePack ?: key
  }

  fun setSession(localizePack: LocalizePackModel) {
    this.localize = localizePack
  }
}