package com.tw.appcommon.common.base

import com.tw.appcommon.common.services.Service
import com.tw.appcommon.exception.ErrorException
import com.tw.appcommon.exception.NetworkException
import com.tw.appcommon.utils.network.Networkable
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.request
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpMethod
import io.ktor.http.contentType
import kotlinx.serialization.json.Json

abstract class BaseService(
	private val network: Networkable
) {

	suspend inline fun <reified Response> HttpClient.execute(
		baseUrl: String,
		api: Service<Response>,
	): Response {
		validate()
		val request = request("${baseUrl.trimEnd('/')}${api.endpoint}") {
			method = api.method
			contentType(ContentType.Application.Json)
			if (method == HttpMethod.Post) setBody(api.body)
		}


		return request.body<Response>()
	}

	fun validate() {
		checkNetwork()
	}

	private fun checkNetwork(){
		takeIf { !network.isInternetConnection() }?.also {
			throw NetworkException(code = ErrorException.CM90000_NETWORK_DISCONNECTED)
		}
	}
}