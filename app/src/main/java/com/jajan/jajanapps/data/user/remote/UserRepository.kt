package com.jajan.jajanapps.data.user.remote

import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.data.lib.safeApiCall
import kotlinx.coroutines.flow.Flow

class UserRepository(
    private val userRemoteSource: UserRemoteSource
): IUserRepository {

    override suspend fun postLoginUser(
        email: String,
        password: String,
    ) = userRemoteSource.postUserLogin(email, password)

    override suspend fun postRegisterUser(
        email: String,
        password: String,
        phoneNumber: String,
    ) = userRemoteSource.postUserRegister(email, password, phoneNumber)

//    override suspend fun postRegisterUser(
//        email: String,
//        password: String,
//        phoneNumber: String,
//    ) = safeApiCall { userRemoteSource.postUserRegister(email, password, phoneNumber) }

//    override suspend fun postChangePasswordUser(
//        userId: String,
//        oldPassword: String,
//        newPassword: String,
//    ) = userRemoteSource.postChangePassword(userId, oldPassword, newPassword)
//
//    override suspend fun postChangePhoneNumberUser(
//        userId: String,
//        oldPhoneNumber: String,
//        newPhoneNumber: String,
//    ) = userRemoteSource.postChangePhoneNumber(
//        userId, oldPhoneNumber, newPhoneNumber
//    )
//
//    override suspend fun postVerificationUser(
//        userId: String,
//        isVerificationUser: Boolean,
//    ) = userRemoteSource.postVerificationUser(userId, isVerificationUser)
}