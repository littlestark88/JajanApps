package com.jajan.jajanapps.data.product.remote.remotemediator

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import com.jajan.jajanapps.data.product.local.ProductLocalSource
import com.jajan.jajanapps.data.product.model.entity.ProductEntity
import com.jajan.jajanapps.data.product.model.entity.ProductRemoteKeysEntity
import com.jajan.jajanapps.data.product.remote.api.IProductService
import com.jajan.jajanapps.utils.mapper.product.ProductDataMapper.toProductEntity
import com.jajan.jajanapps.utils.preferences.ResponsePreferences

@OptIn(ExperimentalPagingApi::class)
class ProductRemoteMediator(
    private val productService: IProductService,
    private val localSource: ProductLocalSource,
    private val responsePreferences: ResponsePreferences
) : RemoteMediator<Int, ProductEntity>() {


    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, ProductEntity>,
    ): MediatorResult {
        val page  = when (loadType) {
            LoadType.REFRESH -> {
                val remoteKeys = getRemoteKeyClosestToCurrentPosition(state)
                remoteKeys?.nextKey?.minus(1) ?: 1
            }
            LoadType.PREPEND -> {
                val remoteKeys = getRemoteKeyForFirstItem(state)
                val prevKey = remoteKeys?.prevKey
                    ?: return MediatorResult.Success(endOfPaginationReached = remoteKeys != null)
                prevKey
            }
            LoadType.APPEND -> {
                val remoteKeys = getRemoteKeyForLastItem(state)
                val nextKey = remoteKeys?.nextKey
                    ?: return MediatorResult.Success(endOfPaginationReached = remoteKeys != null)
                nextKey
            }
        }
        try {
            val response = productService.getProductListByStoreId(
                page = page,
                size = state.config.pageSize,
                storeId =responsePreferences.getStoreId() ?: ""
            )
            val endOfPaginationReached = response.productList.isNullOrEmpty()

            val productEntities = response.productList?.map {
                it.toProductEntity()
            }

            if (productEntities?.isNotEmpty() == true) {
                val prevKey = if (page == 1) null else page - 1
                val nextKey = if (endOfPaginationReached) null else page + 1
                val remoteKeys = productEntities.map {
                    ProductRemoteKeysEntity(id = it.id, prevKey = prevKey, nextKey = nextKey)
                }

                if (loadType == LoadType.REFRESH) {
                    localSource.clearAndInsert(productEntities, remoteKeys)
                } else {
                    localSource.insertAll(productEntities, remoteKeys)
                }
            }

            return MediatorResult.Success(endOfPaginationReached = endOfPaginationReached)
        } catch (e: Exception) {
            return MediatorResult.Error(e)
        }
    }

    private suspend fun getRemoteKeyForLastItem(state: PagingState<Int, ProductEntity>): ProductRemoteKeysEntity? {
        return state.pages.lastOrNull { it.data.isNotEmpty() }?.data?.lastOrNull()?.let { data ->
            localSource.getRemoteKeysId(data.id)
        }
    }

    private suspend fun getRemoteKeyForFirstItem(state: PagingState<Int, ProductEntity>): ProductRemoteKeysEntity? {
        return state.pages.firstOrNull { it.data.isNotEmpty() }?.data?.firstOrNull()?.let { data ->
            localSource.getRemoteKeysId(data.id)
        }
    }

    private suspend fun getRemoteKeyClosestToCurrentPosition(state: PagingState<Int, ProductEntity>): ProductRemoteKeysEntity? {
        return state.anchorPosition?.let { position ->
            state.closestItemToPosition(position)?.id?.let { id ->
                localSource.getRemoteKeysId(id)
            }
        }
    }

//    override suspend fun initialize(): InitializeAction {
//        return InitializeAction.LAUNCH_INITIAL_REFRESH
//    }
}