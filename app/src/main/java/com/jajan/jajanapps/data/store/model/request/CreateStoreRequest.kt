package com.jajan.jajanapps.data.store.model.request

import com.google.gson.annotations.SerializedName

data class CreateStoreRequest(
    @SerializedName("nameStore")
    private var nameStore: String? = null,

    @SerializedName("address")
    private var address: String? = null,

    @SerializedName("imageStore")
    private var imageStore: String? = null
)
