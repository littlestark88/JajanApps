package com.jajan.jajanapps.data.store.model.request

import com.google.gson.annotations.SerializedName
import okhttp3.MultipartBody
import retrofit2.http.Multipart
import retrofit2.http.Part

data class CreateStoreRequest(

    @SerializedName("nameStore")
    @Part
    private var nameStore: String? = null,

    @Part
    @SerializedName("address")
    private var address: String? = null,

    @SerializedName("imageStore")
    @Part
    private var imageStore: MultipartBody.Part? = null
)
