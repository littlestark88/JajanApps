package com.jajan.jajanapps.data.product.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.jajan.jajanapps.data.product.model.entity.ProductRemoteKeysEntity

@Dao
interface ProductRemoteKeysDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(remoteKey: List<ProductRemoteKeysEntity>)

    @Query("SELECT * FROM remote_keys_product WHERE id = :id")
    suspend fun getRemoteKeysId(id: String): ProductRemoteKeysEntity?

    @Query("DELETE FROM remote_keys_product")
    suspend fun clearRemoteKeys()

}