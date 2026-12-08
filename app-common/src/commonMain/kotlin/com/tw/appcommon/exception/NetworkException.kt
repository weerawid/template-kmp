package com.tw.appcommon.exception

data class NetworkException(
	val code: String,
	override val message: String? = null
): Exception() {


}