package com.tw.appcommon.utils.network

import android.annotation.SuppressLint
import android.annotation.TargetApi
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build

@SuppressLint("MissingPermission")
@TargetApi(Build.VERSION_CODES.LOLLIPOP)
class NetworkImplV21(
	private val context: Context,
	private val networkable: Networkable
): Networkable by networkable, NetworkableV21 {

	override fun isInternetConnection(): Boolean = getActiveNetworkCapabilities()
		?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
		?: false

	override fun getConnectivityManager(): ConnectivityManager {
		return context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
	}

	override fun getActiveNetworkCapabilities(): NetworkCapabilities? {
		return getConnectivityManager().let { manage ->
			manage.allNetworks
				.mapNotNull {
					manage.getNetworkCapabilities(it)
				}
				.firstOrNull {
					it.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
				}
		}
	}
}