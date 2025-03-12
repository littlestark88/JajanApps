package com.jajan.jajanapps.data.product.remote.repository

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.base.SallyResponseResource
import com.jajan.jajanapps.data.lib.asSallyResponseResourceFlow
import com.jajan.jajanapps.data.product.model.request.CreateProductRequest
import com.jajan.jajanapps.data.product.remote.api.ProductRemoteSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProductRepository(
    private val productRemoteSource: ProductRemoteSource
): IProductRepository {

//    override suspend fun postCreateProduct(
//        userId: String,
//        createProductRequest: CreateProductRequest,
//    ) = productRemoteSource.postCreateProduct(userId, createProductRequest).map {
//        it
//    }

//    override suspend fun postCreateProduct(
//        userId: String,
//        createProductRequest: CreateProductRequest,
//    ) = productRemoteSource.postCreateProduct(userId, createProductRequest).asSallyResponseResourceFlow()

//    override suspend fun postUpdateProduct(
//        productId: String,
//        createProductRequest: CreateProductRequest,
//    ) = productRemoteSource.postUpdateProduct(productId, createProductRequest)
//
//    override suspend fun deleteProductById(productId: String) = productRemoteSource.deleteProductById(productId)
//
//    override suspend fun getProductListByStoreId(
//        storeId: String
//    ) = productRemoteSource.getListProductByStoreId(storeId)
} 