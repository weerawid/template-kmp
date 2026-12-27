package com.tw.share.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tw.appcommon.functional.devices.DeviceInfo
import com.tw.appdata.libs.cache.AppSession
import com.tw.appdata.libs.localize.Localize
import com.tw.appdomain.usecase.FetchLocalizeUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch


class MainViewModel(
  private val fetchLocalizeUseCase: FetchLocalizeUseCase,
  private val appSession: AppSession,
  private val deviceInfo: DeviceInfo
) : ViewModel() {

  private val _uiModel = MutableStateFlow(MainUiModel(UiState.Initialize))
  val uiModel = _uiModel.asStateFlow()
  private var fetchJob: Job? = null

  fun initialize() {
    appSession.applicationName.value.set(deviceInfo.getAppName())

    fetchLocalize()
  }

  private fun fetchLocalize() {
    if (fetchJob?.isActive == true) return

    _uiModel.value = MainUiModel(UiState.Loading)
    fetchJob = viewModelScope.launch {
      fetchLocalizeUseCase.build()
        .catch { _uiModel.value = MainUiModel(UiState.Error) }
        .collect { localize ->
          Localize.setSession(localize)
          _uiModel.value = MainUiModel(UiState.Ready)
        }
    }
  }
}


