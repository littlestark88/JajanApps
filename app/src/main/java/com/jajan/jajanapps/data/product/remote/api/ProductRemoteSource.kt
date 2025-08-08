package com.jajan.jajanapps.data.product.remote.api

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.data.lib.safeApiCall
import com.jajan.jajanapps.data.product.model.response.ProductResponse
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody

class ProductRemoteSource(
    private val productService: IProductService,
) {

    fun postCreateProduct(
        userId: String,
        nameProduct: String,
        priceProduct: Long,
        imageProduct: MultipartBody.Part,
        categoryProduct: String,
    ): Flow<ResultResponse<BaseResponse>> {
        return safeApiCall {
            productService.postCreateProduct(
                userId = userId,
                nameProduct = nameProduct,
                priceProduct = priceProduct,
                imageProduct = imageProduct,
                categoryProduct = categoryProduct
            )
        }
    }

    fun getListProductByStoreId(
        storeId: String
    ): Flow<ResultResponse<ProductResponse>> {
        return safeApiCall {
            productService.getProductListByStoreId(storeId)
        }
    }
//    suspend fun postCreateProduct(
//        userId: String,
//        createProductRequest: CreateProductRequest,
//    ): Flow<SallyResponseResource<BaseResponse>> {
//        return flow {
//            while (true) {
//              val createProduct = productService.postCreateProduct(
//                  userId = userId,
//                  createProductRequest = createProductRequest
//              )
//                emit(createProduct)
//                delay(3000L)
//            }
//        }.asSallyResponseResourceFlow()
//    }
//
//    suspend fun postUpdateProduct(
//        productId: String,
//        createProductRequest: CreateProductRequest,
//    ): Flow<UIState<BaseResponse>> {
//        return flow {
//            emit(apiCall {
//                productService.postUpdateProduct(
//                    productId = productId,
//                    createProductRequest = createProductRequest
//                )
//            })
//        }
//    }
//
//    suspend fun deleteProductById(
//        productId: String,
//    ): Flow<UIState<BaseResponse>> {
//        return flow {
//            emit(apiCall {
//                productService.deleteProductById(
//                    productId
//                )
//            })
//        }
//    }
//

}