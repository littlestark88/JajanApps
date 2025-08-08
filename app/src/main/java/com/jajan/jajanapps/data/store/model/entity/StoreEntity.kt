package com.jajan.jajanapps.data.store.model.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "store")
data class StoreEntity(
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(name = "storeId")
    var storeId: String = "",

    @ColumnInfo(name = "nameStore")
    var nameStore: String = "",

    @ColumnInfo(name = "userId")
    var userId: String = "",

    @ColumnInfo(name = "address")
    var address: String = "",

    @ColumnInfo(name = "imageStore")
    var imageStore: String = "",

    @ColumnInfo(name = "isVerificationStore")
    var isVerificationStore: Boolean = false,

    @ColumnInfo(name = "isCreatedStore")
    var isCreatedStore: Boolean = false
)
