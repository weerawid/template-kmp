package com.tw.appcommon.utils.network

interface Networkable {
	/** Current connectivity snapshot, not a guarantee that a particular server is reachable. */
	fun isInternetConnection(): Boolean
}
