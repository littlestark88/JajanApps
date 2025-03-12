package com.jajan.jajanapps.domain.store.model

data class StoreList(
    var id: String,
    var nameStore: String,
    var address: String,
    var imageStore: String,
    var isVerificationStore: Boolean,
    var userId: String
)
