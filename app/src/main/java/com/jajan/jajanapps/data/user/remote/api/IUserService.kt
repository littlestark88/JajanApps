package com.jajan.jajanapps.data.user.remote.api

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.data.user.model.request.ChangePasswordRequest
import com.jajan.jajanapps.data.user.model.request.ChangePhoneNumberRequest
import com.jajan.jajanapps.data.user.model.request.LoginUserRequest
import com.jajan.jajanapps.data.user.model.request.RegisterUserRequest
import com.jajan.jajanapps.data.user.model.response.UserLoginResponse
import com.jajan.jajanapps.data.user.model.response.UserRegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface IUserService {
    @POST("/api/jajan/v1/auth/login")
    suspend fun postLogin(
        @Body loginUserRequest: LoginUserRequest
    ): UserLoginResponse

    @POST("/api/jajan/v1/auth/register")
    suspend fun postRegister(
        @Body registerUserRequest: RegisterUserRequest
    ): UserRegisterResponse

//    @PUT("/{userId}/change-password")
//    suspend fun postChangePassword(
//        @Path("userId") userId: String,
//        @Body changePasswordRequest: ChangePasswordRequest
//    ): Response<BaseResponse>

//    @POST("/{userId}/change-phone-number")
//    suspend fun postChangePhoneNumber(
//        @Path("userId") userId: String,
//        @Body changePhoneNumberRequest: ChangePhoneNumberRequest
//    ): Response<BaseResponse>

//    @PUT("/{userId}/verification")
//    suspend fun postVerificationUser(
//        @Path("userId") userId: String,
//        @Query("value") value: Boolean
//    ): Response<BaseResponse>
}