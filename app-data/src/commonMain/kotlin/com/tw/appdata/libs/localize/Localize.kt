package com.tw.appdata.libs.localize

import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.allStringResources
import com.tw.appdomain.repository.model.LocalizePackModel
import kotlinx.coroutines.runBlocking
import org.jetbrains.compose.resources.getString

object Localize {
  private var localize: LocalizePackModel? = null

  fun get(key: String, vararg args: Pair<String, Any>? = emptyArray()): String {
    val localizePack = localize?.localizeList?.firstOrNull { it.key == key }?.value
    val resourcePack = Res.allStringResources[key]?.let { runBlocking { getString(it) } }
    return (localizePack ?: resourcePack ?: key).let { word ->
      args.takeIf { it.isNotEmpty() }
        ?.let { textMap -> word.formatArgs(*textMap.filterNotNull().toTypedArray()) }
        ?: word
    }
  }

  fun setSession(localizePack: LocalizePackModel) {
    this.localize = localizePack
  }

  private fun String.formatArgs(vararg args: Pair<String, Any>): String {
    val params = args.filterNotNull()
      .associate { (key, value) -> key.lowercase() to value }

    return Regex("""\{\{(\w+)\}\}""").replace(this) { match ->
      params[match.groupValues[1].lowercase()]?.toString() ?: match.value
    }
  }
}