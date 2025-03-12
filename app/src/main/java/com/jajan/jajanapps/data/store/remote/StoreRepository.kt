package com.jajan.jajanapps.data.store.remote

import com.jajan.jajanapps.data.store.model.request.CreateStoreRequest

class StoreRepository(
    private val storeRemoteSource: StoreRemoteSource
): IStoreRepository {

    override suspend fun postCreateStore(
        userId: String,
        createStoreRequest: CreateStoreRequest,
    ) = storeRemoteSource.postCreateStore(userId, createStoreRequest)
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