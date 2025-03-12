package com.jajan.jajanapps.domain.product

import com.jajan.jajanapps.data.product.remote.repository.IProductRepository

class ProductInteractor(private var productRepository: IProductRepository): IProductUseCase {
//    override suspend fun postCreateProduct(
//        userId: String,
//        productRequest: CreateProductRequest,
//    ): Flow<BaseDomainResponse> {
//        TODO("Not yet implemented")
//    }
//
////    override suspend fun postCreateProduct(
////        userId: String,
////        productRequest: CreateProductRequest,
////    ): Flow<BaseDomainResponse> {
//////        return productRepository.postCreateProduct(userId, productRequest).map {
//////            it.toDomainBaseResponse()
////        }
//
//    override suspend fun postUpdateProduct(
//        productId: String,
//        productRequest: CreateProductRequest,
//    ): Flow<UIState<BaseDomainResponse>> {
//        TODO("Not yet implemented")
//    }
//
//    override suspend fun deleteProductById(productId: String): Flow<UIState<BaseDomainResponse>> {
//        TODO("Not yet implemented")
//    }
//
//    override suspend fun getListProductByStoreId(storeId: String): Flow<UIState<List<ProductList>>> {
//        TODO("Not yet implemented")
//    }
//}
//
////    override suspend fun postUpdateProduct(
////        productId: String,
////        productRequest: CreateProductRequest,
////    ): Flow<UIState<BaseDomainResponse>> {
////        return productRepository.postUpdateProduct(productId, productRequest).map {
////            when(it) {
////                is UIState.Success -> UIState.Success(it.data.toDomainBaseResponse())
////                is UIState.Empty -> UIState.Empty()
////                else -> UIState.Error(it.message ?: "")
////            }
////        }.onStart { emit(UIState.Loading()) }
////    }
////
////    override suspend fun deleteProductById(productId: String): Flow<UIState<BaseDomainResponse>> {
////        return productRepository.deleteProductById(productId).map {
////            when(it) {
////                is UIState.Success -> UIState.Success(it.data.toDomainBaseResponse())
////                is UIState.Empty -> UIState.Empty()
////                else -> UIState.Error(it.message ?: "")
////            }
////        }.onStart { emit(UIState.Loading()) }
////    }
////
////    override suspend fun getListProductByStoreId(storeId: String): Flow<UIState<List<ProductList>>> {
////        return productRepository.getProductListByStoreId(storeId).map {
////            when(it) {
////                is UIState.Success -> {
////                    if(it.data == null) {
////                        UIState.Empty()
////                    } else {
////                        UIState.Success(it.data.toDomainProduct())
////                    }
////                }
////                is UIState.Empty -> UIState.Empty()
////                else -> UIState.Error(it.message ?: "")
////            }
////        }.onStart { emit(UIState.Loading()) }
////    }

}