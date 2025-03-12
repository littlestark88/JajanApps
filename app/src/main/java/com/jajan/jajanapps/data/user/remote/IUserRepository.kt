package com.jajan.jajanapps.data.user.remote

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.data.user.model.response.UserLoginResponse
import com.jajan.jajanapps.data.user.model.response.UserRegisterResponse
import kotlinx.coroutines.flow.Flow

interface IUserRepository {
    suspend fun postLoginUser(
        email: String, password: String
    ): Flow<ResultResponse<UserLoginResponse>>

    suspend fun postRegisterUser(
        email: String, password: String, phoneNumber: String
    ): Flow<ResultResponse<UserRegisterResponse>>

//    suspend fun postChangePasswordUser(
//        userId: String,
//        oldPassword: String,
//        newPassword: String
//    ): Flow<UIState<BaseResponse>>

//    suspend fun postChangePhoneNumberUser(
//        userId: String,
//        oldPhoneNumber: String,
//        newPhoneNumber: String
//    ): Flow<UIState<BaseResponse>>

//    suspend fun postVerificationUser(
//        userId: String,
//        isVerificationUser: Boolean
//    ): Flow<UIState<BaseResponse>>
}