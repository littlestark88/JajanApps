package com.jajan.jajanapps.data.store.remote

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.base.ResponseWithoutData
import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.data.store.model.request.CreateStoreRequest
import com.jajan.jajanapps.data.store.model.response.StoreResponse
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody

interface IStoreRepository {

    suspend fun postCreateStore(
        userId: String,
        nameStore: String,
        address: String,
        imageStore: MultipartBody.Part
    ): Flow<ResultResponse<BaseResponse>>

    suspend fun getStoreById(
        userId: String
    ): Flow<ResultResponse<StoreResponse>>

    suspend fun postRegisterStore(
        userId: String,
        imagePerson: MultipartBody.Part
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