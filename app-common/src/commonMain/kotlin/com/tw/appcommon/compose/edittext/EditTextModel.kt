package com.tw.appcommon.compose.edittext

import org.jetbrains.compose.resources.DrawableResource

data class EditTextPasswordModel(
    val showPasswordLabel: String,
    val hidePasswordLabel: String,
    val showPasswordDrawable: DrawableResource? = null,
    val hidePasswordDrawable: DrawableResource? = null,
    val passwordChar: Char? = '\u2022',
)
