package com.tw.appcommon.compose.edittext

data class EditTextPasswordModel(
    val showPasswordLabel: String,
    val hidePasswordLabel: String,
    val passwordChar: Char? = '\u2022',
)
