package com.tw.appdata.libs.cache.utils

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onEach
import kotlin.text.get
import kotlin.text.set
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
class Session<T> constructor(
	private val clock: Clock
) {

	private var data: T? = null
	private var createAt: Long? = null

	fun set(value: T) {
		data = value
		createAt = clock.now().toEpochMilliseconds()
	}

	fun get(): T? {
		return data
	}

	fun has(): Boolean = data != null

	fun clear() {
		data = null
		createAt = null
	}
}

fun <T> Flow<T>.withCache(
	cache: Session<T>,
	ignoreCache: Boolean = false
): Flow<T> {
	val cacheValue = cache.get()
	if (cacheValue != null && !ignoreCache) {
		return flow { emit(cacheValue) }
	}
	return this.onEach { cache.set(it) }
}