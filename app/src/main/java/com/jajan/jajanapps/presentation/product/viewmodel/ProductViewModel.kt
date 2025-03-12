package com.jajan.jajanapps.presentation.product.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jajan.jajanapps.base.SallyResponseResource
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.data.product.model.request.CreateProductRequest
import com.jajan.jajanapps.domain.base.BaseDomainResponse
import com.jajan.jajanapps.domain.product.IProductUseCase
import com.jajan.jajanapps.domain.product.model.ProductList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductViewModel(
    private val productUseCase: IProductUseCase
): ViewModel() {

//    private val _postCreateProduct: MutableStateFlow<SallyResponseResource<BaseDomainResponse>> = MutableStateFlow(SallyResponseResource.Loading(true))
//    val postCreateProduct: StateFlow<SallyResponseResource<BaseDomainResponse>> get() = _postCreateProduct
//
//    private val _postUpdateProduct: MutableStateFlow<UIState<BaseDomainResponse>> = MutableStateFlow(UIState.Loading())
//    val postUpdateProduct: StateFlow<UIState<BaseDomainResponse>> get() = _postUpdateProduct
//
//    private val _deleteProductById: MutableStateFlow<UIState<BaseDomainResponse>> = MutableStateFlow(UIState.Loading())
//    val deleteProductById: StateFlow<UIState<BaseDomainResponse>> get() = _deleteProductById
//
//    private val _getListProductByStoreId: MutableStateFlow<UIState<List<ProductList>>> = MutableStateFlow(UIState.Loading())
//    val getListProductByStoreId: StateFlow<UIState<List<ProductList>>> get() = _getListProductByStoreId
//
//    fun postCreateProduct(userId: String, createProductRequest: CreateProductRequest) {
//        viewModelScope.launch {
//            productUseCase.postCreateProduct(
//                userId = userId,
//                productRequest = createProductRequest)
//                .collect {
////                    _postCreateProduct.value = it
//                }
//        }
//    }
//
//    fun postUpdateProduct(productId: String, createProductRequest: CreateProductRequest) {
//        viewModelScope.launch {
//            productUseCase.postUpdateProduct(
//                productId = productId,
//                productRequest = createProductRequest)
//                .collect {
////                    _postCreateProduct.value = it
//                }
//        }
//    }
//
//    fun deleteProductById(productId: String) {
//        viewModelScope.launch {
//            productUseCase.deleteProductById(productId)
//                .collect {
//                    _deleteProductById.value = it
//                }
//        }
//    }
//
//    fun getListProductListByStoreId(storeId: String) {
//        viewModelScope.launch {
//            productUseCase.getListProductByStoreId(storeId)
//                .collect {
//                    _getListProductByStoreId.value = it
//                }
//        }
//    }
}