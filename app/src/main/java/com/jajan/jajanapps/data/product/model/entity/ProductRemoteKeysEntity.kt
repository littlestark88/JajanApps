package com.jajan.jajanapps.data.product.model.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "remote_keys_product")
data class ProductRemoteKeysEntity (
    @PrimaryKey val id: String,
    val prevKey: Int?,
    val nextKey: Int?

)