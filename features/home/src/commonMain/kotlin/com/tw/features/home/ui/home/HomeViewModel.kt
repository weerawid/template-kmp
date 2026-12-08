package com.tw.features.home.ui.home

import androidx.lifecycle.viewModelScope
import com.tw.appcommon.common.base.BaseViewModel
import com.tw.appcommon.utils.network.connectivity.NetworkConnectivity
import com.tw.appdata.libs.cache.AppSession
import com.tw.appdata.libs.localize.Localize
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HomeViewModel(
	private val networkConnectivity: NetworkConnectivity,
	private val appSession: AppSession
): BaseViewModel(){

	private val _uiState = MutableStateFlow(HomeUiModel())
	val uiState = _uiState.asStateFlow()

	suspend fun initialize() {

	}
}
