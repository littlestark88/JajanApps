package com.jajan.jajanapps.domain.product

import com.jajan.jajanapps.base.SallyResponseResource
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.data.product.model.request.CreateProductRequest
import com.jajan.jajanapps.domain.base.BaseDomainResponse
import com.jajan.jajanapps.domain.product.model.Product
import com.jajan.jajanapps.domain.product.model.ProductList
import kotlinx.coroutines.flow.Flow

interface IProductUseCase {
//    suspend fun postCreateProduct(userId: String, productRequest: CreateProductRequest): Flow<BaseDomainResponse>
//    suspend fun postUpdateProduct(productId: String, productRequest: CreateProductRequest): Flow<UIState<BaseDomainResponse>>
//    suspend fun deleteProductById(productId: String): Flow<UIState<BaseDomainResponse>>
//    suspend fun getListProductByStoreId(storeId: String): Flow<UIState<List<ProductList>>>
}