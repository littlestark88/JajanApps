package com.jajan.jajanapps.base

import com.google.gson.annotations.SerializedName

open class BaseResponse(
    @SerializedName("message")
    val message: String? = null,
    @SerializedName("token")
    val token: String? = null,
    @SerializedName("success")
    val isSuccess: Boolean? = false
)