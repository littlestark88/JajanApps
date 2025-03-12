package com.jajan.jajanapps.data.store.model.request

import com.google.gson.annotations.SerializedName

data class PagingStoreRequest(
    @SerializedName("page")
    private var page: Int? = 0,

    @SerializedName("size")
    private var size: Int? = 0
)
