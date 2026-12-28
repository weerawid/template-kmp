package com.tw.appdata.libs.localize

import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.allStringResources
import com.tw.appdomain.repository.model.LocalizePackModel
import kotlinx.coroutines.runBlocking
import org.jetbrains.compose.resources.getString

object Localize {
  private var localize: LocalizePackModel? = null

  fun get(key: String, args: Map<String, Any>? = null): String {
    val localizePack = localize?.localizeList?.firstOrNull { it.key == key }?.value
    val resourcePack = Res.allStringResources[key]?.let { runBlocking { getString(it) } }
    return (localizePack ?: resourcePack ?: key).let { word ->
      args?.takeIf { it.isNotEmpty() }
        ?.let { textMap -> word.formatArgs(textMap) }
        ?: word
    }
  }

  fun setSession(localizePack: LocalizePackModel) {
    this.localize = localizePack
  }

  private fun String.formatArgs(args: Map<String, Any>): String {
    return Regex("""\{\{(\w+)\}\}""").replace(this) { match ->
      args[match.groupValues[1].lowercase()]?.toString() ?: match.value
    }
  }
}