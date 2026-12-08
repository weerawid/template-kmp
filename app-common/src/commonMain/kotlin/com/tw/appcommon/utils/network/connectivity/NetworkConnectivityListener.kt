package com.tw.appcommon.utils.network.connectivity

interface NetworkConnectivityListener {
	fun onConnectedListener()

	fun onDisconnectedListener()
}