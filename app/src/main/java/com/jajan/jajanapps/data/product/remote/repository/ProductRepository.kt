package com.jajan.jajanapps.data.product.remote.repository

import com.jajan.jajanapps.data.product.remote.api.ProductRemoteSource
import okhttp3.MultipartBody

class ProductRepository(
    private val productRemoteSource: ProductRemoteSource
): IProductRepository {

    override suspend fun postCreateProduct(
        userId: String,
        nameProduct: String,
        priceProduct: Long,
        imageProduct: MultipartBody.Part,
        categoryProduct: String,
    ) = productRemoteSource.postCreateProduct(userId, nameProduct, priceProduct, imageProduct, categoryProduct)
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
    override suspend fun getProductListByStoreId(
        storeId: String
    ) = productRemoteSource.getListProductByStoreId(storeId)

} 