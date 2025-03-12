package com.jajan.jajanapps.data.user.model.response

import com.google.gson.annotations.SerializedName
import com.jajan.jajanapps.base.BaseResponse

data class UserRegisterResponse(
    @SerializedName("data")
    val data: String? = null
): BaseResponse()
