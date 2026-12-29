package com.tw.appdata.libs.localize

import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.allStringResources
import com.tw.appdomain.repository.localize.model.LocalizePackModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.runBlocking
import org.jetbrains.compose.resources.getString

object Localize {
  private val session = MutableStateFlow<LocalizePackModel?>(null)
  val current = session.asStateFlow()

  fun get(key: String, args: Map<String, Any>? = null): String {
    val pack = current.value
    val word = pack?.localizeList?.firstOrNull { it.key == key }?.value
      ?: (Res.allStringResources["${key}_${pack?.locale}"] ?: Res.allStringResources[key])
        ?.let { runBlocking { getString(it) } }
      ?: key
    return if (args.isNullOrEmpty()) word else word.formatArgs(args)
  }

  fun setSession(localizePack: LocalizePackModel) {
    session.value = localizePack
  }

  private fun String.formatArgs(args: Map<String, Any>): String {
    return Regex("""\{\{(\w+)\}\}""").replace(this) { match ->
      args[match.groupValues[1].lowercase()]?.toString() ?: match.value
    }
  }
}