package com.tw.features.home.ui.signup

data class SignUpUiModel(
  val state: State = State.Initialize,
  val label: Label = Label,
  val info: Info = Info,
  val input: Input = Input(),
) {
  data object Label

  data class Input(
    val personName: String = "",
    val email: String = "",
    val password: String = "",
    val passwordConfirm: String = "",
    val acceptConsent: Boolean = false,
  )

  data object Info

  sealed class State {
    data object Initialize: State()
    data object SignIn: State()
  }
}
