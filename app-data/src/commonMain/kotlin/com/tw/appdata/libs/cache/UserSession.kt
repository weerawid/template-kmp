package com.tw.appdata.libs.cache

import com.tw.appdata.libs.cache.utils.Session
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
class UserSession(private val clock: Clock) {
	private fun <T> createSession() = lazy { Session<T>(clock) }
}