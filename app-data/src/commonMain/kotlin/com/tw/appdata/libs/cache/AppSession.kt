package com.tw.appdata.libs.cache

import com.tw.appdata.libs.cache.utils.Session
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

class AppSession(private val clock: Clock) {

	val applicationName = createSession<String>()

	private fun <T> createSession() = lazy { Session<T>(clock) }
}