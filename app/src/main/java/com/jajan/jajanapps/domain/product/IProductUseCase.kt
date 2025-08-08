package com.jajan.jajanapps.domain.product

import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.domain.base.BaseDomainResponse
import com.jajan.jajanapps.domain.product.model.ProductList
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody

interface IProductUseCase {
    suspend fun postCreateProduct(userId: String, nameProduct: String, priceProduct: Long, imageProduct: MultipartBody.Part, categoryProduct: String): Flow<ResultResponse<BaseDomainResponse>>
//    suspend fun postUpdateProduct(productId: String, productRequest: CreateProductRequest): Flow<UIState<BaseDomainResponse>>
//    suspend fun deleteProductById(productId: String): Flow<UIState<BaseDomainResponse>>
    suspend fun getListProductByStoreId(storeId: String): Flow<ResultResponse<List<ProductList>>>
}