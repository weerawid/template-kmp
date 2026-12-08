package com.tw.appcommon.utils.network.connectivity

import android.annotation.SuppressLint
import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import com.tw.appcommon.utils.network.NetworkManager

@SuppressLint("MissingPermission")
actual class NetworkConnectivity(context: Context) {
    private val context = context.applicationContext
    private val manager = this.context.getSystemService(ConnectivityManager::class.java)
    private var listener: NetworkConnectivityListener? = null
    private var started = false
    private var lastState: Boolean? = null
    private val callback = object : ConnectivityManager.NetworkCallback() {
        override fun onCapabilitiesChanged(network: Network, capabilities: NetworkCapabilities) {
            if (network == manager.activeNetwork) {
                update(capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                    capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED))
            }
        }

        override fun onLost(network: Network) {
            update(NetworkManager.build(context).isInternetConnection())
        }
    }

    @Synchronized
    actual fun setNetworkConnectivityListener(listener: NetworkConnectivityListener) {
        this.listener = listener
    }

    @Synchronized
    actual fun startListener() {
        if (started) return
        started = true
        lastState = null
        try {
            manager.registerDefaultNetworkCallback(callback)
        } catch (error: RuntimeException) {
            started = false
            throw error
        }
        update(NetworkManager.build(context).isInternetConnection())
    }

    @Synchronized
    actual fun stopListener() {
        if (!started) return
        started = false
        manager.unregisterNetworkCallback(callback)
        listener = null
        lastState = null
    }

    @Synchronized
    private fun update(connected: Boolean) {
        if (!started || lastState == connected) return
        lastState = connected
        if (connected) listener?.onConnectedListener()
        else listener?.onDisconnectedListener()
    }
}
