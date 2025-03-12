package com.jajan.jajanapps.utils.emptyhandler

data class TextFieldState(
    var text: String = "",
    var isError: Boolean = false,
    var errorMessage: String = "Field cannot be empty"
)
