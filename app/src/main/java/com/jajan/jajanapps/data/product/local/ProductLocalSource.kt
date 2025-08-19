package com.jajan.jajanapps.data.product.local

import androidx.paging.PagingSource
import androidx.room.Transaction
import androidx.room.withTransaction
import com.jajan.jajanapps.base.local.JajanDatabase
import com.jajan.jajanapps.data.product.model.entity.ProductEntity
import com.jajan.jajanapps.data.product.model.entity.ProductRemoteKeysEntity

class ProductLocalSource(
    private val jajanDatabase: JajanDatabase
) {
    fun getPagingSource(): PagingSource<Int, ProductEntity> {
        return jajanDatabase.productDao().pagingSource()
    }

    @Transaction
    suspend fun clearAndInsert(
        productEntities: List<ProductEntity>,
        productRemoteKeys: List<ProductRemoteKeysEntity>) {
        jajanDatabase.withTransaction {
            jajanDatabase.productRemoteKeysDao().clearRemoteKeys()
            jajanDatabase.productDao().deleteAll()
            jajanDatabase.productRemoteKeysDao().insertAll(productRemoteKeys)
            jajanDatabase.productDao().insertAll(productEntities)
        }
    }

    suspend fun deleteAll() {
        jajanDatabase.withTransaction {
            jajanDatabase.productRemoteKeysDao().clearRemoteKeys()
            jajanDatabase.productDao().deleteAll()
        }
    }

    suspend fun insertAll(
        productEntities: List<ProductEntity>?,
        productRemoteKeys: List<ProductRemoteKeysEntity>?
    ) {
        productRemoteKeys?.let { jajanDatabase.productRemoteKeysDao().insertAll(it) }
        productEntities?.let { jajanDatabase.productDao().insertAll(it) }
    }

    suspend fun getRemoteKeysId(id: String): ProductRemoteKeysEntity? {
        return jajanDatabase.productRemoteKeysDao().getRemoteKeysId(id)
    }
}