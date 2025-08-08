package com.jajan.jajanapps.data.store.model.response

import com.google.gson.annotations.SerializedName

data class DataStoreResponse(
    @SerializedName("id")
    var storeId: String? = null,

    @SerializedName("nameStore")
    var nameStore: String? = null,

    @SerializedName("userId")
    var userId: String? = null,

    @SerializedName("imageStore")
    var imageStore: String? = null,

    @SerializedName("address")
    var address: String? = null,

    @SerializedName("isVerificationStore")
    var isVerificationStore: Boolean? = false,

    @SerializedName("isCreatedStore")
    var isCreatedStore: Boolean? = false
)
