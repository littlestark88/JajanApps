package com.jajan.jajanapps.data.store.remote.api

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.data.store.model.response.StoreResponse
import okhttp3.MultipartBody
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path

interface IStoreService {

    @Multipart
    @POST("/api/jajan/v1/store/{userId}/create")
    suspend fun postCreateStore(
        @Path("userId") userId: String,
        @Part("nameStore") nameStore: String,
        @Part("address") address: String,
        @Part imageStore: MultipartBody.Part
    ): BaseResponse

    @GET("/api/jajan/v1/store/{userId}/get")
    suspend fun getStoreById(
        @Path("userId") userId: String
    ): StoreResponse

    @Multipart
    @POST("/api/jajan/v1/registration-store/{userId}/create")
    suspend fun postRegisterStore(
        @Path("userId") userId: String,
        @Part imagePerson: MultipartBody.Part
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