package com.jajan.jajanapps.data.store.remote

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.base.ResponseWithoutData
import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.data.lib.safeApiCall
import com.jajan.jajanapps.data.store.model.request.CreateStoreRequest
import com.jajan.jajanapps.data.store.model.response.StoreResponse
import com.jajan.jajanapps.data.store.remote.api.IStoreService
import com.jajan.jajanapps.utils.preferences.ResponsePreferences
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody

class StoreRemoteSource(
    private val storeService: IStoreService,
    private val storeReferences: ResponsePreferences
) {

    fun postCreateStore(
        userId: String,
        nameStore: String,
        address: String,
        imageStore: MultipartBody.Part,
    ): Flow<ResultResponse<BaseResponse>> {
        return safeApiCall {
            storeService.postCreateStore(
                userId = userId,
                nameStore,
                address,
                imageStore
            )
        }
    }

    suspend fun getStoreById(
        userId: String,
    ): Flow<ResultResponse<StoreResponse>> {
        val storeResponse = storeService.getStoreById(userId)

        storeReferences.saveStoreId(
            storeResponse.dataStoreResponse?.storeId?: ""
        )

        return safeApiCall { storeResponse }
    }

    fun postRegisterStore(
        userId: String,
        imagePerson: MultipartBody.Part,
    ): Flow<ResultResponse<BaseResponse>> {
        return safeApiCall {
            storeService.postRegisterStore(
                userId = userId,
                imagePerson = imagePerson
            )
        }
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