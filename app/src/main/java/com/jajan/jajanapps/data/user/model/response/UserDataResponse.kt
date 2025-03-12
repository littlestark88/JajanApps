package com.jajan.jajanapps.data.user.model.response

import com.google.gson.annotations.SerializedName

data class UserDataResponse (
    @SerializedName("userId")
    var userId: String? = null,

    @SerializedName("verificationUser")
    var isVerificationUser: Boolean? = false
)