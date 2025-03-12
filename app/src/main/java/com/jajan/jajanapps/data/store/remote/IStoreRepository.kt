package com.jajan.jajanapps.data.store.remote

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.data.store.model.request.CreateStoreRequest
import kotlinx.coroutines.flow.Flow

interface IStoreRepository {

    suspend fun postCreateStore(
        userId: String,
        createStoreRequest: CreateStoreRequest
    ): Flow<ResultResponse<BaseResponse>>
//
//    suspend fun postUpdateStore(
//        userId: String,
//        createStoreRequest: CreateStoreRequest
//    ): Flow<UIState<BaseResponse>>
//
//    suspend fun getStoreList(
//        pagingStoreRequest: PagingStoreRequest
//    ): Flow<UIState<StoreResponse>>
//
//    suspend fun getStoreListByName(
//        listStoreProductRequest: ListStoreProductRequest
//    ): Flow<UIState<StoreResponse>>
}