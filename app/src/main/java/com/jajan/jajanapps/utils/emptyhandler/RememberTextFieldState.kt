package com.jajan.jajanapps.utils.emptyhandler

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import java.util.regex.Pattern

@Composable
fun rememberTextFieldState(
    initialText: String = "",
    errorMessage: String = "Field cannot be empty"
): MutableState<TextFieldState> {
    return remember {
        mutableStateOf(TextFieldState(
            text = initialText,
            errorMessage = errorMessage
        ))
    }
}

fun validateField(fieldState: MutableState<TextFieldState>) {
    fieldState.value = fieldState.value.copy(
        isError = fieldState.value.text.isBlank()
    )
}

val emailPattern: Pattern = Pattern.compile(
    "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+"
)

fun validateEmailField(
    emailState: MutableState<TextFieldState>
) {
    val isEmailState = emailState.value.text.isBlank()

    if (isEmailState) {
        emailState.value = emailState.value.copy(
            isError = true,
            errorMessage = "Field email cannot be empty"
        )
    } else if (!emailPattern.matcher(emailState.value.text).matches()) {
        emailState.value = emailState.value.copy(
            isError = true,
            errorMessage = "Invalid email format"
        )
    } else {
        emailState.value = emailState.value.copy(
            isError = false,
            errorMessage = ""
        )
    }
}

fun validateRePassword(
    passwordState: MutableState<TextFieldState>,
    rePasswordState: MutableState<TextFieldState>
) {
    val isPasswordEmpty = passwordState.value.text.isBlank()
    val isRePasswordEmpty = rePasswordState.value.text.isBlank()

    passwordState.value = passwordState.value.copy(
        isError = isPasswordEmpty,
        errorMessage = if (isPasswordEmpty) "Password cannot be empty" else ""
    )

    rePasswordState.value = rePasswordState.value.copy(
        isError = isRePasswordEmpty,
        errorMessage = if (isRePasswordEmpty) "Re-enter Password cannot be empty" else ""
    )

    if (!isPasswordEmpty && !isRePasswordEmpty) {
        val isValid = passwordState.value.text == rePasswordState.value.text
        if (!isValid) {
            passwordState.value = passwordState.value.copy(
                isError = true,
                errorMessage = "Passwords do not match"
            )
            rePasswordState.value = rePasswordState.value.copy(
                isError = true,
                errorMessage = "Passwords do not match"
            )
        }
    }
}

fun validatePassword(
    password: MutableState<TextFieldState>
) {
    val isPasswordEmpty = password.value.text.isBlank()

    password.value = password.value.copy(
        isError = isPasswordEmpty,
        errorMessage = if (isPasswordEmpty) "Password cannot be empty" else ""
    )
}

fun validatePhoneNumber(
    phoneNumber: MutableState<TextFieldState>
) {
    val isPhoneNumberEmpty = phoneNumber.value.text.isBlank()

    if (isPhoneNumberEmpty) {
        phoneNumber.value = phoneNumber.value.copy(
            isError = true,
            errorMessage = "Field Phone Number cannot be empty"
        )
    } else if (phoneNumber.value.text.length <= 10 || phoneNumber.value.text.length >= 16) {
        phoneNumber.value = phoneNumber.value.copy(
            isError = true,
            errorMessage = "Phone number must min 10 and max 16"
        )
    } else {
        phoneNumber.value = phoneNumber.value.copy(
            isError = false,
            errorMessage = ""
        )
    }

}