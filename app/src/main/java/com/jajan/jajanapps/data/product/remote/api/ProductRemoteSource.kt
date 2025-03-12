package com.jajan.jajanapps.data.product.remote.api

class ProductRemoteSource(
    private val productService: IProductService,
) {

    //    suspend fun postCreateProduct(
//        userId: String,
//        createProductRequest: CreateProductRequest,
//    ): Flow<SallyResponseResource<BaseResponse>> {
//        return flow {
//            emit(apiCall {
//                productService.postCreateProduct(
//                    userId = userId,
//                    createProductRequest = createProductRequest
//                )
//            })
//        }
//    }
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
//    suspend fun getListProductByStoreId(
//        storeId: String,
//    ): Flow<UIState<ProductResponse>> {
//        return flow {
//            emit(apiCall {
//                productService.getProductListByStoreId(storeId)
//            })
//        }
//    }
}