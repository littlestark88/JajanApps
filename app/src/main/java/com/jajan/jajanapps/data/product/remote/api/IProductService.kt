package com.jajan.jajanapps.data.product.remote.api


import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.data.product.model.response.ProductResponse
import okhttp3.MultipartBody
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface IProductService {
    @Multipart
    @POST("/api/jajan/v1/product/{userId}/create")
    suspend fun postCreateProduct(
        @Path("userId") userId: String,
        @Part("nameProduct") nameProduct: String,
        @Part("priceProduct") priceProduct: Long,
        @Part imageProduct: MultipartBody.Part,
        @Part("categoryProduct") categoryProduct: String
    ): BaseResponse
//
//    @PUT("/{productId}/update")
//    suspend fun postUpdateProduct(
//        @Path("productId") productId: String,
//        @Body createProductRequest: CreateProductRequest
//    ): Response<BaseResponse>
//
//    @DELETE("/{productId}/delete")
//    suspend fun deleteProductById(
//        @Path("productId") productId: String
//    ): Response<BaseResponse>
//
    @GET("/api/jajan/v1/product/{storeId}/list")
    suspend fun getProductListByStoreId(
    @Path("storeId") storeId: String,
    @Query("size") size: Int? = 5,
    @Query("page") page: Int? = 0,
    ): ProductResponse
}