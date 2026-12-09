package com.tw.features.home.ui.auth

data class AuthUiModel(
  val state: State = State.Initialize,
  val label: Label = Label(),
  val info: Info = Info(),
  val input: Input = Input(),
) {
  data class Label(
    val labelHeaderTitle: String = "",
    val labelHeaderDesc: String = "",
    val labelUser: String = "",
    val labelPass: String = "",
    val labelForgotPassword: String = "",
    val labelShowPassword: String = "",
    val labelHidePassword: String = "",
    val labelSignInButton: String = "",
  )

  data class Input(val username: String = "", val password: String = "")

  data class Info(val applicationName: String = "")

  sealed class State {
    data object Initialize: State()
    data object SignIn: State()
  }
}
