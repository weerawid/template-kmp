package com.tw.appcommon.utils.network.connectivity

/** One listener per instance; stop monitoring when the consumer is disposed. */
expect class NetworkConnectivity {
    fun setNetworkConnectivityListener(listener: NetworkConnectivityListener)
    fun startListener()
    fun stopListener()
}
