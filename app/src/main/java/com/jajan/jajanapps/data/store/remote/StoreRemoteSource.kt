package com.jajan.jajanapps.data.store.remote

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.data.lib.safeApiCall
import com.jajan.jajanapps.data.store.model.request.CreateStoreRequest
import com.jajan.jajanapps.data.store.remote.api.IStoreService
import com.jajan.jajanapps.data.user.model.request.RegisterUserRequest
import kotlinx.coroutines.flow.Flow

class StoreRemoteSource(
    private val storeService: IStoreService
) {

    suspend fun postCreateStore(
        userId: String,
        createStoreRequest: CreateStoreRequest
    ): Flow<ResultResponse<BaseResponse>> {
        return safeApiCall { storeService.postCreateProduct(
            userId = userId,
            createStoreRequest
        ) }
    }
//
//    suspend fun postUpdateStore(
//        userId: String,
//        createStoreRequest: CreateStoreRequest
//    ): Flow<UIState<BaseResponse>> {
//        return flow {
//            emit(apiCall {
//                storeService.postUpdateProduct(
//                    userId = userId,
//                    createStoreRequest = createStoreRequest
//                )
//            })
//        }
//    }
//
//    suspend fun getStoreList(pagingStoreRequest: PagingStoreRequest): Flow<UIState<StoreResponse>> {
//        return flow {
//            emit(apiCall {
//                storeService.getStoreList(pagingStoreRequest)
//            })
//        }
//    }
//
//    suspend fun getStoreListByName(pagingStoreListRequest: ListStoreProductRequest): Flow<UIState<StoreResponse>> {
//        return flow {
//            emit(apiCall {
//                storeService.getStoreProductByName(pagingStoreListRequest)
//            })
//        }
//    }
}