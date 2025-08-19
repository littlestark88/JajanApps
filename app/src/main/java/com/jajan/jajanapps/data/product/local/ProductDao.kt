package com.jajan.jajanapps.data.product.local

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import com.jajan.jajanapps.base.local.BaseDao
import com.jajan.jajanapps.data.product.model.entity.ProductEntity

@Dao
interface ProductDao: BaseDao<ProductEntity> {

    @Query("DELETE from product")
    suspend fun deleteAll()
    @Query("SELECT * FROM product")
    fun pagingSource(): PagingSource<Int, ProductEntity>
}