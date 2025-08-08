package com.jajan.jajanapps.data.store.local

import androidx.room.Dao
import androidx.room.Query
import com.jajan.jajanapps.base.local.BaseDao
import com.jajan.jajanapps.data.store.model.entity.StoreEntity

@Dao
abstract class StoreDao: BaseDao<StoreEntity>() {

    @Query("SELECT * FROM store WHERE storeId = :storeId")
    abstract suspend fun getStoreById(storeId: String): StoreEntity
}