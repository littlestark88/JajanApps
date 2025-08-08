package com.jajan.jajanapps.utils.mapper.store

import com.jajan.jajanapps.data.store.model.entity.StoreEntity
import com.jajan.jajanapps.data.store.model.response.DataStoreResponse
import com.jajan.jajanapps.data.store.model.response.StoreResponse
import com.jajan.jajanapps.data.user.model.response.UserDataResponse
import com.jajan.jajanapps.data.user.model.response.UserLoginResponse
import com.jajan.jajanapps.domain.store.model.DataStore
import com.jajan.jajanapps.domain.store.model.Store
import com.jajan.jajanapps.domain.user.model.LoginDataUser
import com.jajan.jajanapps.domain.user.model.LoginUser

object StoreDataMapper {

//    private fun StoreListResponse.toDomainStoreList(): StoreList {
//        return StoreList(
//            id = id.orEmpty(),
//            nameStore = nameStore.orEmpty(),
//            address = address.orEmpty(),
//            imageStore = imageStore.orEmpty(),
//            isVerificationStore = isVerificationStore ?: false,
//            userId = userId.orEmpty()
//        )
//    }
//

    fun mapStoreResponse(response: StoreResponse): Store {
        return Store(
            data = mapToDataStore(response.dataStoreResponse)
        )
    }

    private fun mapToDataStore(response: DataStoreResponse?): DataStore {
        return DataStore(
            storeId = response?.storeId.orEmpty(),
            nameStore = response?.nameStore.orEmpty(),
            imageStore = response?.imageStore.orEmpty(),
            address = response?.address.orEmpty(),
            isVerificationStore = response?.isVerificationStore ?: false,
            isCreatedStore = response?.isCreatedStore ?: false,
            userId = response?.userId.orEmpty()
        )
    }

    fun mapStoreEntity(response: StoreResponse): StoreEntity {
        return StoreEntity(
            storeId = response.dataStoreResponse?.storeId ?: "",
            nameStore = response.dataStoreResponse?.nameStore ?: "",
            address = response.dataStoreResponse?.address ?: "",
            userId = response.dataStoreResponse?.userId ?: "",
            imageStore = response.dataStoreResponse?.imageStore ?: "",
            isVerificationStore = response.dataStoreResponse?.isVerificationStore ?: false,
            isCreatedStore = response.dataStoreResponse?.isCreatedStore ?: false
        )
    }
}