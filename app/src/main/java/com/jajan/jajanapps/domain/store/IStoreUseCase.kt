package com.jajan.jajanapps.domain.store

import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.data.store.model.request.CreateStoreRequest
import com.jajan.jajanapps.data.store.model.request.ListStoreProductRequest
import com.jajan.jajanapps.data.store.model.request.PagingStoreRequest
import com.jajan.jajanapps.domain.base.BaseDomainResponse
import com.jajan.jajanapps.domain.store.model.StoreList
import kotlinx.coroutines.flow.Flow

interface IStoreUseCase {
    suspend fun postCreateStore(userId: String, createStoreRequest: CreateStoreRequest): Flow<ResultResponse<BaseDomainResponse>>
//    suspend fun postUpdateStore(userId: String, createStoreRequest: CreateStoreRequest): Flow<UIState<BaseDomainResponse>>
//    suspend fun getStoreList(pagingStoreRequest: PagingStoreRequest): Flow<UIState<List<StoreList>>>
//    suspend fun getStoreListByName(listStoreProductRequest: ListStoreProductRequest): Flow<UIState<List<StoreList>>>
}