package com.jajan.jajanapps.base

import com.google.gson.annotations.SerializedName

open class TesResponse(
    @SerializedName("message")
    val message: String? = null,
    @SerializedName("token")
    val token: String? = null,
    @SerializedName("isSuccess")
    val isSuccess: Boolean? = false,
)
