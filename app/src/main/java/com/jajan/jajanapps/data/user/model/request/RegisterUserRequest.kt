package com.jajan.jajanapps.data.user.model.request

import com.google.gson.annotations.SerializedName

data class RegisterUserRequest(
    @SerializedName("email")
    private var email: String? = null,
    @SerializedName("password")
    private var password: String? = null,
    @SerializedName("phoneNumber")
    private var phoneNumber: String? = null
)