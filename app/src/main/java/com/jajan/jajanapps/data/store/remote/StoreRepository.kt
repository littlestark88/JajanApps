package com.jajan.jajanapps.data.store.remote

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.data.store.model.request.CreateStoreRequest
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody

class StoreRepository(
    private val storeRemoteSource: StoreRemoteSource
): IStoreRepository {

    override suspend fun postCreateStore(
        userId: String,
        nameStore: String,
        address: String,
        imageStore: MultipartBody.Part
    ) = storeRemoteSource.postCreateStore(userId, nameStore, address, imageStore)

    override suspend fun getStoreById(userId: String) = storeRemoteSource.getStoreById(userId)

    override suspend fun postRegisterStore(
        userId: String,
        imagePerson: MultipartBody.Part,
    ) = storeRemoteSource.postRegisterStore(userId, imagePerson)
//
//    override suspend fun postUpdateStore(
//        userId: String,
//        createStoreRequest: CreateStoreRequest,
//    ) = storeRemoteSource.postUpdateStore(userId, createStoreRequest)
//
//    override suspend fun getStoreList(pagingStoreRequest: PagingStoreRequest) = storeRemoteSource.getStoreList(pagingStoreRequest)
//
//    override suspend fun getStoreListByName(listStoreProductRequest: ListStoreProductRequest) = storeRemoteSource.getStoreListByName(pagingStoreListRequest = listStoreProductRequest)
}