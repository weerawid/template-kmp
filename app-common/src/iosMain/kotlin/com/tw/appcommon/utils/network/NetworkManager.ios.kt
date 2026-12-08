package com.tw.appcommon.utils.network

import kotlinx.cinterop.*
import platform.CoreFoundation.CFRelease
import platform.SystemConfiguration.*
import platform.posix.AF_INET
import platform.posix.memset
import platform.posix.sockaddr_in

/**
 * A synchronous route snapshot, not a guarantee that an HTTP request succeeds.
 * SCNetworkReachability is deprecated by Apple; retained here for the synchronous
 * Networkable contract. NWPathMonitor requires asynchronous state and initialization.
 */
@OptIn(ExperimentalForeignApi::class)
class NetworkManager : Networkable {
    override fun isInternetConnection(): Boolean = memScoped {
        val address = alloc<sockaddr_in>()
        memset(address.ptr, 0, sizeOf<sockaddr_in>().toULong())
        address.sin_len = sizeOf<sockaddr_in>().toUByte()
        address.sin_family = AF_INET.toUByte()
        address.sin_port = 0u
        address.sin_addr.s_addr = 0u

        val reachability = SCNetworkReachabilityCreateWithAddress(null, address.ptr.reinterpret())
            ?: return@memScoped false
        try {
            val flags = alloc<SCNetworkReachabilityFlagsVar>()
            if (!SCNetworkReachabilityGetFlags(reachability, flags.ptr)) return@memScoped false

            val reachable = flags.value and kSCNetworkReachabilityFlagsReachable != 0u
            val requiresConnection = flags.value and kSCNetworkReachabilityFlagsConnectionRequired != 0u
            val automatic = flags.value and (
                kSCNetworkReachabilityFlagsConnectionOnDemand or
                    kSCNetworkReachabilityFlagsConnectionOnTraffic
                ) != 0u
            val requiresIntervention = flags.value and kSCNetworkReachabilityFlagsInterventionRequired != 0u
            reachable && (!requiresConnection || (automatic && !requiresIntervention))
        } finally {
            CFRelease(reachability)
        }
    }
}
