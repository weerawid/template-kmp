package com.tw.appcommon.utils.network

import android.annotation.SuppressLint
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkInfo

@SuppressLint("MissingPermission")
class NetworkImpl(val context: Context): Networkable {

	private val connectivityManager: ConnectivityManager by lazy {
		context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
	}

	private val networkInfo: NetworkInfo?
		get() = connectivityManager.activeNetworkInfo

	override fun isInternetConnection(): Boolean = networkInfo?.isConnected ?: false
}
