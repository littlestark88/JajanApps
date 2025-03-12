package com.jajan.jajanapps.data.user.model.response

import com.google.gson.annotations.SerializedName
import com.jajan.jajanapps.base.BaseResponse

data class UserLoginResponse(
    @SerializedName("data")
    var data: UserDataResponse? = null
): BaseResponse()
