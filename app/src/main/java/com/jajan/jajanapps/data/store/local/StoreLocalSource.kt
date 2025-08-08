package com.jajan.jajanapps.data.store.local

import com.jajan.jajanapps.data.store.model.entity.StoreEntity

class StoreLocalSource(
    private val storeDao: StoreDao
) {

    suspend fun insertStore(storeEntity: StoreEntity) {
        storeDao.insert(storeEntity)
    }

}