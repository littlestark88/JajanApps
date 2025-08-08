package com.jajan.jajanapps.domain.store

import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.data.store.model.request.CreateStoreRequest
import com.jajan.jajanapps.data.store.model.request.ListStoreProductRequest
import com.jajan.jajanapps.data.store.model.request.PagingStoreRequest
import com.jajan.jajanapps.domain.base.BaseDomainResponse
import com.jajan.jajanapps.domain.store.model.Store
import com.jajan.jajanapps.domain.store.model.StoreList
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody

interface IStoreUseCase {
    suspend fun postCreateStore(userId: String, nameStore: String, address: String, imageStore: MultipartBody.Part): Flow<ResultResponse<BaseDomainResponse>>
    suspend fun getStoreById(userId: String): Flow<ResultResponse<Store>>
    suspend fun postRegisterStore(userId: String, imagePerson: MultipartBody.Part): Flow<ResultResponse<BaseDomainResponse>>
//    suspend fun postUpdateStore(userId: String, createStoreRequest: CreateStoreRequest): Flow<UIState<BaseDomainResponse>>
//    suspend fun getStoreList(pagingStoreRequest: PagingStoreRequest): Flow<UIState<List<StoreList>>>
//    suspend fun getStoreListByName(listStoreProductRequest: ListStoreProductRequest): Flow<UIState<List<StoreList>>>
}