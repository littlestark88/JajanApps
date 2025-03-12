package com.jajan.jajanapps.data.user.model.request

import com.google.gson.annotations.SerializedName

data class ChangePasswordRequest(
    @SerializedName("oldPassword")
    private var oldPassword: String? = null,
    @SerializedName("newPassword")
    private var newPassword: String? = null
)