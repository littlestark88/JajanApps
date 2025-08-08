package com.jajan.jajanapps.domain.product

import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.data.product.remote.repository.IProductRepository
import com.jajan.jajanapps.domain.base.BaseDomainResponse
import com.jajan.jajanapps.domain.product.model.ProductList
import com.jajan.jajanapps.utils.mapper.base.BaseDataMapper
import com.jajan.jajanapps.utils.mapper.product.ProductDataMapper.toProductList
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.transform
import okhttp3.MultipartBody

class ProductInteractor(private var productRepository: IProductRepository) : IProductUseCase {

    override suspend fun postCreateProduct(
        userId: String,
        nameProduct: String,
        priceProduct: Long,
        imageProduct: MultipartBody.Part,
        categoryProduct: String,
    ): Flow<ResultResponse<BaseDomainResponse>> =
        productRepository.postCreateProduct(
            userId,
            nameProduct,
            priceProduct,
            imageProduct,
            categoryProduct
        ).transform { result ->
            when (result) {
                is ResultResponse.Success -> {
                    val productMapper = BaseDataMapper.mapBaseResponse(result.data)
                    emit(ResultResponse.Success(productMapper))
                }
                is ResultResponse.Empty -> emit(ResultResponse.Empty)
                is ResultResponse.Error -> emit(ResultResponse.Error(result.message))
                else -> {}
            }
        }.catch {
            emit(ResultResponse.Error(it.message ?: "Unknown Error"))
        }

    override suspend fun getListProductByStoreId(storeId: String) : Flow<ResultResponse<List<ProductList>>> =
        productRepository.getProductListByStoreId(storeId).transform { result ->
            when (result) {
                is ResultResponse.Success -> {
                    val productListResponse = result.data.productList
                    val mappedList = productListResponse?.map { it.toProductList() }
                    emit(ResultResponse.Success(mappedList ?: emptyList()))
                }
                is ResultResponse.Empty -> emit(ResultResponse.Empty)
                is ResultResponse.Error -> emit(ResultResponse.Error(result.message))
                else -> {}
            }
        }.catch {
            emit(ResultResponse.Error(it.message ?: "Unknown Error"))
        }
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


}