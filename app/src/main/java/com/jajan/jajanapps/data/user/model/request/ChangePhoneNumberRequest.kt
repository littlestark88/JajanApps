package com.jajan.jajanapps.data.user.model.request

import com.google.gson.annotations.SerializedName

data class ChangePhoneNumberRequest(
    @SerializedName("oldPhoneNumber")
    private var oldPhoneNumber: String? = null,
    @SerializedName("newPhoneNumber")
    private var newPhoneNumber: String? = null
)