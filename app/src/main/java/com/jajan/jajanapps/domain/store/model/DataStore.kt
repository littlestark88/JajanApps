package com.jajan.jajanapps.domain.store.model

data class DataStore(
    var storeId: String,
    var nameStore: String,
    var userId: String,
    var address: String,
    var imageStore: String,
    var isVerificationStore: Boolean,
    var isCreatedStore: Boolean
)
