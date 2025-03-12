package com.jajan.jajanapps.domain.user

import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.domain.base.BaseDomainResponse
import com.jajan.jajanapps.domain.user.model.LoginUser
import com.jajan.jajanapps.domain.user.model.RegisterUser
import kotlinx.coroutines.flow.Flow

interface IUserUseCase {
    suspend fun postUserLogin(email: String, password: String): Flow<ResultResponse<LoginUser>>
    suspend fun postUserRegister(email: String, password: String, phoneNumber: String): Flow<ResultResponse<RegisterUser>>
//    suspend fun postUserChangePhoneNumber(userId: String, oldPhoneNumber: String, newPhoneNumber: String): Flow<UIState<BaseDomainResponse>>
//    suspend fun postUserChangePassword(userId: String, oldPassword:String, newPassword: String): Flow<UIState<BaseDomainResponse>>
//    suspend fun postUserVerification(userId: String, isVerificationUser: Boolean): Flow<UIState<BaseDomainResponse>>
}