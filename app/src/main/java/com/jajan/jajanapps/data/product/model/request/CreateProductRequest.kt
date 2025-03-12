package com.jajan.jajanapps.data.product.model.request

import com.google.gson.annotations.SerializedName

data class CreateProductRequest(
    @SerializedName("nameProduct")
    private var nameProduct: String? = null,


    @SerializedName("descriptionProduct")
    private var descriptionProduct: String? = null,


    @SerializedName("imageStore")
    private var imageStore: String? = null,

    @SerializedName("priceProduct")
    private var priceProduct: Double? = 0.0,

    @SerializedName("categoryProduct")
    private var categoryProduct: String? = null
)