package com.jajan.jajanapps.data.store.remote.api

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.data.store.model.request.CreateStoreRequest
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Path

interface IStoreService {

    @POST("/api/jajan/v1/store/{userId}/create")
    suspend fun postCreateProduct(
        @Path("userId") userId: String,
        @Body createStoreRequest: CreateStoreRequest
    ): BaseResponse
//
//    @POST("/{userId}/update")
//    suspend fun postUpdateProduct(
//        @Path("userId") userId: String,
//        @Body createStoreRequest: CreateStoreRequest
//    ): Response<BaseResponse>
//
//    @GET("/list")
//    suspend fun getStoreList(
//        pagingStoreRequest: PagingStoreRequest
//    ): Response<StoreResponse>
//
//    @GET("/list-store-product-by-name")
//    suspend fun getStoreProductByName(
//        listStoreProductRequest: ListStoreProductRequest
//    ): Response<StoreResponse>
}