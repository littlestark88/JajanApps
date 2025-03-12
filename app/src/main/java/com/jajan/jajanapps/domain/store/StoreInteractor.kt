package com.jajan.jajanapps.domain.store

import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.data.store.model.request.CreateStoreRequest
import com.jajan.jajanapps.data.store.remote.IStoreRepository
import com.jajan.jajanapps.domain.base.BaseDomainResponse
import com.jajan.jajanapps.utils.mapper.base.BaseDataMapper
import com.jajan.jajanapps.utils.mapper.store.StoreDataMapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.transform

class StoreInteractor(private var storeRepository: IStoreRepository) : IStoreUseCase {

    override suspend fun postCreateStore(
        userId: String,
        createStoreRequest: CreateStoreRequest,
    ): Flow<ResultResponse<BaseDomainResponse>> =
        storeRepository.postCreateStore(userId, createStoreRequest).transform { result ->
            when (result) {
                is ResultResponse.Success -> {
                    val storeMapper = BaseDataMapper.mapBaseResponse(result.data)
                    emit(ResultResponse.Success(storeMapper))
                }

                is ResultResponse.Empty -> emit(ResultResponse.Empty(result.message))
                is ResultResponse.Error -> emit(ResultResponse.Error(result.message))
            }
        }.catch {
            emit(ResultResponse.Error(it.message ?: "Unknown Error"))
        }

//
//    override suspend fun postUpdateStore(
//        userId: String,
//        createStoreRequest: CreateStoreRequest,
//    ): Flow<UIState<BaseDomainResponse>> {
//        return storeRepository.postUpdateStore(userId, createStoreRequest).map {
//            when(it) {
//                is UIState.Success -> UIState.Success(it.data.toDomainBaseResponse())
//                is UIState.Empty -> UIState.Empty()
//                else -> UIState.Error(it.message ?: "")
//            }
//        }.onStart { emit(UIState.Loading()) }
//    }
//
//    override suspend fun getStoreList(pagingStoreRequest: PagingStoreRequest): Flow<UIState<List<StoreList>>> {
//        return storeRepository.getStoreList(pagingStoreRequest).map {
//            when(it) {
//                is UIState.Success -> {
//                    if(it.data == null) {
//                        UIState.Empty()
//                    } else {
//                        UIState.Success(it.data.toDomainStore())
//                    }
//                }
//                is UIState.Empty -> UIState.Empty()
//                else -> UIState.Error(it.message ?: "")
//            }
//        }.onStart { emit(UIState.Loading()) }
//    }
//
//    override suspend fun getStoreListByName(listStoreProductRequest: ListStoreProductRequest): Flow<UIState<List<StoreList>>> {
//        return storeRepository.getStoreListByName(listStoreProductRequest).map {
//            when(it) {
//                is UIState.Success -> {
//                    if(it.data == null) {
//                        UIState.Empty()
//                    } else {
//                        UIState.Success(it.data.toDomainStore())
//                    }
//                }
//                is UIState.Empty -> UIState.Empty()
//                else -> UIState.Error(it.message ?: "")
//            }
//        }.onStart { emit(UIState.Loading()) }
//    }
}