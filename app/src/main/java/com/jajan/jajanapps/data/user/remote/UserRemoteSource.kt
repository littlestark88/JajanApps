package com.jajan.jajanapps.data.user.remote

import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.data.lib.safeApiCall
import com.jajan.jajanapps.data.user.model.request.LoginUserRequest
import com.jajan.jajanapps.data.user.model.request.RegisterUserRequest
import com.jajan.jajanapps.data.user.model.response.UserLoginResponse
import com.jajan.jajanapps.data.user.model.response.UserRegisterResponse
import com.jajan.jajanapps.data.user.remote.api.IUserService
import com.jajan.jajanapps.utils.preferences.UserPreferences
import kotlinx.coroutines.flow.Flow

class UserRemoteSource(
    private val userService: IUserService,
    private val userPreferences: UserPreferences
) {

    suspend fun postUserLogin(email: String, password: String): Flow<ResultResponse<UserLoginResponse>> {
        val userResponse = userService.postLogin(
            LoginUserRequest(
                email = email,
                password = password
            )
        )

//            emit(apiCall { userResponse })

        userPreferences.saveUserResponse(
            userResponse.token ?: "",
            userResponse.data?.userId ?: "",
            isVerificationUser = userResponse.data?.isVerificationUser ?: false
        )
//        return safeApiCall {
//            userService.postLogin(
//                LoginUserRequest(
//                    email = email,
//                    password = password
//                )
//            )
//        }
//        return safeApiCall {
//            val userResponse = userService.postLogin(
//                LoginUserRequest(
//                    email = email,
//                    password = password
//                )
//            )
//            emit(apiCall { userResponse })
//            userPreferences.saveTokenUserId(
//                userResponse.body()?.token ?: "",
//                userResponse.body()?.userId ?: "",
//            )
//        }
        return safeApiCall { userResponse }
    }

    suspend fun postUserRegister(email: String, password: String, phoneNumber: String): Flow<ResultResponse<UserRegisterResponse>> {
        return safeApiCall { userService.postRegister(RegisterUserRequest(
            email = email,
            password = password,
            phoneNumber = phoneNumber
        )) }
    }

//    suspend fun postChangePassword(userId: String, oldPassword: String, newPassword: String): Flow<UIState<BaseResponse>> {
//        return flow {
//            emit(apiCall {
//                userService.postChangePassword(
//                    userId = userId,
//                    ChangePasswordRequest(
//                        oldPassword = oldPassword,
//                        newPassword = newPassword
//                    )
//                )
//            })
//        }
//    }

//    suspend fun postChangePhoneNumber(userId: String, oldPhoneNumber: String, newPhoneNumber: String): Flow<UIState<BaseResponse>> {
//        return flow {
//            emit(apiCall {
//                userService.postChangePhoneNumber(
//                    userId = userId,
//                    ChangePhoneNumberRequest(
//                        oldPhoneNumber = oldPhoneNumber,
//                        newPhoneNumber = newPhoneNumber
//                    )
//                )
//            })
//        }
//    }

//    suspend fun postVerificationUser(userId: String, isVerificationUser: Boolean): Flow<UIState<BaseResponse>> {
//        return flow {
//            emit(apiCall {
//                userService.postVerificationUser(
//                    userId = userId,
//                    value = isVerificationUser
//                )
//            })
//        }
//    }
}