package com.tw.appcommon.utils.network.connectivity

import kotlinx.cinterop.ExperimentalForeignApi
import platform.Network.*
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue

@OptIn(ExperimentalForeignApi::class)
actual class NetworkConnectivity {
    private var monitor: nw_path_monitor_t? = null
    private var listener: NetworkConnectivityListener? = null
    private var lastState: Boolean? = null
    private var generation = 0

    // All state and callbacks are confined to the main queue.
    actual fun setNetworkConnectivityListener(listener: NetworkConnectivityListener) {
        dispatch_async(dispatch_get_main_queue()) { this.listener = listener }
    }

    actual fun startListener() {
        dispatch_async(dispatch_get_main_queue()) {
            if (monitor == null) {
                val current = nw_path_monitor_create()
                monitor = current
                lastState = null
                val currentGeneration = ++generation
                nw_path_monitor_set_queue(current, dispatch_get_main_queue())
                nw_path_monitor_set_update_handler(current) { path ->
                    if (currentGeneration == generation && monitor != null && path != null) {
                        val connected = nw_path_get_status(path) == nw_path_status_satisfied
                        if (lastState != connected) {
                            lastState = connected
                            if (connected) listener?.onConnectedListener()
                            else listener?.onDisconnectedListener()
                        }
                    }
                }
                nw_path_monitor_start(current)
            }
        }
    }

    actual fun stopListener() {
        dispatch_async(dispatch_get_main_queue()) {
            ++generation
            monitor?.let {
                nw_path_monitor_cancel(it)
                nw_path_monitor_set_update_handler(it, null)
            }
            monitor = null
            listener = null
            lastState = null
        }
    }
}
