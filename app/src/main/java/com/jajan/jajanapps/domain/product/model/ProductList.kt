package com.jajan.jajanapps.domain.product.model

import com.google.gson.annotations.SerializedName

data class ProductList(
    var id: String,
    var nameProduct: String,
    var descriptionProduct: String,
    var imageProduct: String,
    var price: Double,
    var categoryProduct: String
)
