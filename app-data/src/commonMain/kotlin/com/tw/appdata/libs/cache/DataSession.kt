package com.tw.appdata.libs.cache

import com.tw.appdata.libs.cache.utils.Session
import com.tw.appdomain.repository.localize.model.LocalizePackModel
import kotlin.reflect.KClass
import kotlin.time.Clock

class DataSession(val clock: Clock) {

	val typedCache = mutableMapOf<KClass<*>, Session<*>>()

	val localize: Session<LocalizePackModel> by createSession()

	private fun <T> createSession() = lazy { Session<T>(clock) }

	@Suppress("UNCHECKED_CAST")
	inline fun <reified T> forType(): Session<T> {
		return typedCache.getOrPut(T::class) { Session<T>(clock) } as Session<T>
	}
}