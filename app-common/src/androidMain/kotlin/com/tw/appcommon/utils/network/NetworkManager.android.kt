package com.tw.appcommon.utils.network

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build

@SuppressLint("ObsoleteSdkInt")
class NetworkManager(
	private val networkable: Networkable
): Networkable by networkable {

	companion object {
		 fun build(context: Context): NetworkManager {
			val appContext = context.applicationContext
			val networkable = NetworkImpl(appContext)
			val networkableV21 = NetworkImplV21(appContext, networkable)
			val networkableV23 = NetworkImplV23(networkableV21)
			return NetworkManager(when {
				Build.VERSION.SDK_INT >= Build.VERSION_CODES.M -> networkableV23
				Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP -> networkableV21
				else  -> networkable
			})
		}
	}
}
