package com.tw.share.ui.main

sealed interface UiState {
  data object Initialize: UiState
  data object Loading: UiState
  data object Ready: UiState
  data object Error: UiState
}

data class MainUiModel(
  val uiState: UiState
)
