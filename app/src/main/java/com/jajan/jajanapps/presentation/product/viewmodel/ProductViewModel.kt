package com.jajan.jajanapps.presentation.product.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.domain.base.BaseDomainResponse
import com.jajan.jajanapps.domain.product.IProductUseCase
import com.jajan.jajanapps.domain.product.model.ProductList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.MultipartBody

class ProductViewModel(
    private val productUseCase: IProductUseCase,
) : ViewModel() {

    private val _postCreateProduct = MutableStateFlow<UIState<BaseDomainResponse>>(UIState.Loading)
    val postCreateProduct: StateFlow<UIState<BaseDomainResponse>> = _postCreateProduct

    //
//    private val _postUpdateProduct: MutableStateFlow<UIState<BaseDomainResponse>> = MutableStateFlow(UIState.Loading())
//    val postUpdateProduct: StateFlow<UIState<BaseDomainResponse>> get() = _postUpdateProduct
//
//    private val _deleteProductById: MutableStateFlow<UIState<BaseDomainResponse>> = MutableStateFlow(UIState.Loading())
//    val deleteProductById: StateFlow<UIState<BaseDomainResponse>> get() = _deleteProductById
//
    private val _getListProductByStoreId = MutableStateFlow<UIState<List<ProductList>>>(UIState.Loading)
    val getListProductByStoreId: StateFlow<UIState<List<ProductList>>> = _getListProductByStoreId

    fun postCreateProduct(
        userId: String,
        nameProduct: String,
        priceProduct: Long,
        imageProduct: MultipartBody.Part,
        categoryProduct: String,
    ) {
        viewModelScope.launch {
            productUseCase.postCreateProduct(
                userId = userId,
                nameProduct = nameProduct,
                priceProduct = priceProduct,
                imageProduct = imageProduct,
                categoryProduct = categoryProduct
            )
                .collect {
                    when (it) {
                        is ResultResponse.Success -> _postCreateProduct.value =
                            UIState.Success(it.data)

                        is ResultResponse.Empty -> _postCreateProduct.value =
                            UIState.Empty

                        is ResultResponse.Error -> _postCreateProduct.value =
                            UIState.Error(it.message)

                        else -> {}
                    }
                }
        }
    }

    fun getListProductListByStoreId(storeId: String) {
        viewModelScope.launch {
            productUseCase.getListProductByStoreId(storeId)
                .collect {
                    when (it) {
                        is ResultResponse.Success -> _getListProductByStoreId.value =
                            UIState.Success(it.data)
                        is ResultResponse.Empty -> _getListProductByStoreId.value =
                            UIState.Empty
                        is ResultResponse.Error -> _getListProductByStoreId.value =
                            UIState.Error(it.message)

                        else -> {}
                    }
                }
        }
    }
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


}