package com.jajan.jajanapps.presentation.product.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.domain.base.BaseDomainResponse
import com.jajan.jajanapps.domain.product.IProductUseCase
import com.jajan.jajanapps.domain.product.model.ProductList
import kotlinx.coroutines.flow.Flow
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
    private val _getListProductByStoreId = MutableStateFlow<UIState<Flow<PagingData<ProductList>>>>(UIState.Loading)
    val getListProductByStoreId: StateFlow<UIState<Flow<PagingData<ProductList>>>> = _getListProductByStoreId

    private var _productListFlow: Flow<PagingData<ProductList>>? = null

    fun getListProductFlow(storeId: String): Flow<PagingData<ProductList>> {
        val currentFlow = _productListFlow
        if (currentFlow != null) return currentFlow

        val newFlow = productUseCase.getListProductByStoreId(storeId)
            .cachedIn(viewModelScope)
        _productListFlow = newFlow
        return newFlow
    }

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

    fun getListProductListByStoreId(storeId: String): Flow<UIState<PagingData<ProductList>>> {
        viewModelScope.launch {
            try {
                val pagingFlow = productUseCase
                    .getListProductByStoreId(storeId)
                    .cachedIn(viewModelScope)
                _getListProductByStoreId.value = UIState.Success(pagingFlow)
            } catch (e: Exception) {
                _getListProductByStoreId.value = UIState.Error(e.message ?: "Unknown Error")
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