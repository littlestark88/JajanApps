package com.jajan.jajanapps.presentation.store.viewmodel

import android.provider.Contacts.Intents.UI
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.data.store.model.request.CreateStoreRequest
import com.jajan.jajanapps.data.store.model.request.ListStoreProductRequest
import com.jajan.jajanapps.data.store.model.request.PagingStoreRequest
import com.jajan.jajanapps.domain.base.BaseDomainResponse
import com.jajan.jajanapps.domain.store.IStoreUseCase
import com.jajan.jajanapps.domain.store.model.Store
import com.jajan.jajanapps.domain.store.model.StoreList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.MultipartBody

class StoreViewModel(
    private val storeUseCase: IStoreUseCase,
) : ViewModel() {

    private val _postCreateStore = MutableStateFlow<UIState<BaseDomainResponse>>(UIState.Loading)
    val postCreateStore: StateFlow<UIState<BaseDomainResponse>> = _postCreateStore

    private val _getStoreById = MutableStateFlow<UIState<Store>>(UIState.Loading)
    val getStoreById: StateFlow<UIState<Store>> = _getStoreById

    private val _postRegisterStore = MutableStateFlow<UIState<BaseDomainResponse>>(UIState.Loading)
    val postRegisterStore: StateFlow<UIState<BaseDomainResponse>> = _postRegisterStore

    //
//    private val _postUpdateStore: MutableStateFlow<UIState<BaseDomainResponse>> = MutableStateFlow(UIState.Loading())
//    val postUpdateStore: StateFlow<UIState<BaseDomainResponse>> get() = _postUpdateStore
//
//    private val _getStoreList: MutableStateFlow<UIState<List<StoreList>>> = MutableStateFlow(UIState.Loading())
//    val postStoreList: StateFlow<UIState<List<StoreList>>> get() = _getStoreList
//
//    private val _getStoreListByName: MutableStateFlow<UIState<List<StoreList>>> = MutableStateFlow(UIState.Loading())
//    val getStoreListByName: StateFlow<UIState<List<StoreList>>> get() = _getStoreListByName
//
    fun postCreateStore(userId: String, nameStore: String, address: String, imageStore: MultipartBody.Part) {
        viewModelScope.launch {
            _postCreateStore.value = UIState.Loading
            storeUseCase.postCreateStore(
                userId, nameStore, address, imageStore
            ).collect {
                when (it) {
                    is ResultResponse.Success -> _postCreateStore.value = UIState.Success(it.data)
                    is ResultResponse.Empty -> _postCreateStore.value = UIState.Empty
                    is ResultResponse.Error -> _postCreateStore.value = UIState.Error(it.message)
                    else -> {}
                }
            }
        }
    }

    fun getStoreById(userId: String) {
        viewModelScope.launch {
            _getStoreById.value = UIState.Loading
            storeUseCase.getStoreById(userId).collect {
                when (it) {
                    is ResultResponse.Success -> _getStoreById.value = UIState.Success(it.data)
                    is ResultResponse.Empty -> _getStoreById.value = UIState.Empty
                    is ResultResponse.Error -> _getStoreById.value = UIState.Error(it.message)
                    else -> {}
                }
            }
        }
    }

    fun postRegisterStore(userId: String, imagePerson: MultipartBody.Part) {
        viewModelScope.launch {
            _postRegisterStore.value = UIState.Loading
            storeUseCase.postRegisterStore(userId, imagePerson).collect {
                when (it) {
                    is ResultResponse.Success -> _postRegisterStore.value = UIState.Success(it.data)
                    is ResultResponse.Empty -> _postRegisterStore.value = UIState.Empty
                    is ResultResponse.Error ->{
                        Log.d("register store preview", "postRegisterStore: ${it.message}")
                        _postRegisterStore.value = UIState.Error(it.message)
                    }

                    else -> {}
                }
            }
        }
    }
//
//    fun postUpdateStore(userId: String, createStoreRequest: CreateStoreRequest) {
//        viewModelScope.launch {
//            storeUseCase.postUpdateStore(
//                userId, createStoreRequest
//            ).collect {
//                _postUpdateStore
//            }
//        }
//    }
//
//    fun getStoreList(pagingStoreRequest: PagingStoreRequest) {
//        viewModelScope.launch {
//            storeUseCase.getStoreList(
//                pagingStoreRequest
//            ).collect {
//                _postCreateStore
//            }
//        }
//    }
//
//    fun getStoreListByName(listStoreProductRequest: ListStoreProductRequest) {
//        viewModelScope.launch {
//            storeUseCase.getStoreListByName(
//                listStoreProductRequest
//            ).collect {
//                _postCreateStore
//            }
//        }
//    }
    }