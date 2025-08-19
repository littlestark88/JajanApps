package com.jajan.jajanapps.data.product.model.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "product")
data class ProductEntity (
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(name = "id")
    var id: String = "",

    @ColumnInfo(name = "nameProduct")
    var nameProduct: String = "",

    @ColumnInfo(name = "price")
    var price: Double = 0.0,

    @ColumnInfo(name = "imageProduct")
    var imageProduct: String = "",

    @ColumnInfo(name = "categoryProduct")
    var categoryProduct: String = ""
)