package com.jajan.jajanapps.data.product.remote.repository

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.data.product.model.response.ProductResponse
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody

interface IProductRepository {

    suspend fun postCreateProduct(
        userId: String,
        nameProduct: String,
        priceProduct: Long,
        imageProduct: MultipartBody.Part,
        categoryProduct: String
    ): Flow<ResultResponse<BaseResponse>>

//    suspend fun postUpdateProduct(
//        productId: String,
//        createProductRequest: CreateProductRequest
//    ): Flow<UIState<BaseResponse>>
//
//    suspend fun deleteProductById(
//        productId: String
//    ): Flow<UIState<BaseResponse>>
//
    suspend fun getProductListByStoreId(
        storeId: String
    ): Flow<ResultResponse<ProductResponse>>
}