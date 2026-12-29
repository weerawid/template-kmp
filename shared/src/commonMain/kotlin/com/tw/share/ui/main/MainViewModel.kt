package com.tw.share.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tw.appcommon.functional.devices.DeviceInfo
import com.tw.appcommon.module.LanguageManager
import com.tw.appdata.libs.cache.AppSession
import com.tw.appdata.libs.localize.Localize
import com.tw.appdomain.usecase.localize.FetchLocalizeUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class MainViewModel(
  private val fetchLocalizeUseCase: FetchLocalizeUseCase,
  private val appSession: AppSession,
  private val languages: LanguageManager,
  private val deviceInfo: DeviceInfo
) : ViewModel() {

  private val _uiModel = MutableStateFlow(MainUiModel(UiState.Initialize))
  val uiModel = _uiModel.asStateFlow()
  private var fetchJob: Job? = null

  fun initialize() {
    if (_uiModel.value.uiState == UiState.Ready || fetchJob?.isActive == true) return

    appSession.applicationName.value.set(deviceInfo.getAppName())
    _uiModel.value = MainUiModel(UiState.Loading)
    fetchJob = viewModelScope.launch {
      fetchLocalizeUseCase.build(languages.locale.value.code)
        .catch { _uiModel.value = MainUiModel(UiState.Error) }
        .collect { pack ->
          Localize.setSession(pack)
          _uiModel.value = MainUiModel(UiState.Ready)
        }
    }
  }
}
