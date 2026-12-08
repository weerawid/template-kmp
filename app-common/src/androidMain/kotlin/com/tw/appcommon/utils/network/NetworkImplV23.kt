package com.tw.appcommon.utils.network

import android.annotation.SuppressLint
import android.annotation.TargetApi
import android.net.NetworkCapabilities
import android.os.Build

@SuppressLint("MissingPermission")
@TargetApi(Build.VERSION_CODES.M)
class NetworkImplV23(
	private val networkable: NetworkableV21
): Networkable, NetworkableV21 by networkable {

	override fun isInternetConnection(): Boolean {
		val capabilities = getActiveNetworkCapabilities() ?: return false
		return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
			capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
	}
	override fun getActiveNetworkCapabilities(): NetworkCapabilities? {
		return getConnectivityManager().let { manage ->
			val activeNetwork = manage.activeNetwork ?: return null
			manage.getNetworkCapabilities(activeNetwork)
		}
	}
}
