package com.jajan.jajanapps.data.product.model.response

import com.google.gson.annotations.SerializedName

data class ProductListResponse(
    @SerializedName("id")
    var id: String? = null,

    @SerializedName("nameProduct")
    var nameProduct: String? = null,

    @SerializedName("descriptionProduct")
    var descriptionProduct: String? = null,

    @SerializedName("imageProduct")
    var imageProduct: String? = null,

    @SerializedName("price")
    var price: Double? = 0.0,

    @SerializedName("")
    var categoryProduct: String? = null
)
