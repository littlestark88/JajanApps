package com.jajan.jajanapps.data.user.model.request

import com.google.gson.annotations.SerializedName

data class LoginUserRequest(
    @SerializedName("email")
    private var email: String? = null,
    @SerializedName("password")
    private var password: String? = null
)