package com.tw.appcommon.utils.network

import android.net.ConnectivityManager
import android.net.NetworkCapabilities

interface NetworkableV21: Networkable {
	fun getConnectivityManager(): ConnectivityManager
	fun getActiveNetworkCapabilities(): NetworkCapabilities?
}