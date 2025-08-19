package com.jajan.jajanapps.data.product.remote.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.jajan.jajanapps.data.product.local.ProductLocalSource
import com.jajan.jajanapps.data.product.remote.api.IProductService
import com.jajan.jajanapps.data.product.remote.api.ProductRemoteSource
import com.jajan.jajanapps.data.product.remote.remotemediator.ProductRemoteMediator
import com.jajan.jajanapps.domain.product.model.ProductList
import com.jajan.jajanapps.utils.mapper.product.ProductDataMapper.toProduct
import com.jajan.jajanapps.utils.preferences.ResponsePreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import okhttp3.MultipartBody

class ProductRepository(
    private val productRemoteSource: ProductRemoteSource,
    private val productLocalSource: ProductLocalSource,
    private val productService: IProductService,
    private val responsePreferences: ResponsePreferences,
) : IProductRepository {

    override suspend fun postCreateProduct(
        userId: String,
        nameProduct: String,
        priceProduct: Long,
        imageProduct: MultipartBody.Part,
        categoryProduct: String,
    ) = productRemoteSource.postCreateProduct(
        userId,
        nameProduct,
        priceProduct,
        imageProduct,
        categoryProduct
    )

    //
////    override suspend fun postCreateProduct(
////        userId: String,
////        createProductRequest: CreateProductRequest,
////    ) = productRemoteSource.postCreateProduct(userId, createProductRequest).asSallyResponseResourceFlow()
//
//    //    override suspend fun postUpdateProduct(
////        productId: String,
////        createProductRequest: CreateProductRequest,
////    ) = productRemoteSource.postUpdateProduct(productId, createProductRequest)
////
////    override suspend fun deleteProductById(productId: String) = productRemoteSource.deleteProductById(productId)
////
    @OptIn(ExperimentalPagingApi::class)
    override fun getProductListByStoreId(
        storeId: String,
    ): Flow<PagingData<ProductList>> {
        val pagingSourceFactory = { productLocalSource.getPagingSource() }

        return Pager(
            config = PagingConfig(
                pageSize = 5,
                initialLoadSize = 15
            ),
            remoteMediator = ProductRemoteMediator(
                productService,
                localSource = productLocalSource,
                responsePreferences
            ),
            pagingSourceFactory = pagingSourceFactory
        ).flow.map { pagingData ->
            pagingData.map { it.toProduct() }
        }
    }


}