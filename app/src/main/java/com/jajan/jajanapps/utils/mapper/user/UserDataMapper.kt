package com.jajan.jajanapps.utils.mapper.user

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.data.user.model.response.UserDataResponse
import com.jajan.jajanapps.data.user.model.response.UserLoginResponse
import com.jajan.jajanapps.data.user.model.response.UserRegisterResponse
import com.jajan.jajanapps.domain.user.model.LoginDataUser
import com.jajan.jajanapps.domain.user.model.LoginUser
import com.jajan.jajanapps.domain.user.model.RegisterUser

object UserDataMapper {
//    fun UserLoginResponse?.toDomainLoginUser() = LoginUser(
//        userId = this?.userId.orEmpty()
//    )

    fun mapToLoginUser(response: UserLoginResponse): LoginUser {
        return LoginUser(
            userId = mapToDataUser(response.data)
        )
    }

    private fun mapToDataUser(response: UserDataResponse?): LoginDataUser {
        return LoginDataUser(
            userId = response?.userId.orEmpty(),
            isVerificationUser = response?.isVerificationUser ?: false
        )
    }
//    fun mapToDataUser(loginUser: LoginUser): LoginDataUser(
//        return LoginDataUser(
//            userId = loginUser.userId
//        )
//    )

    fun mapToRegisterUser(response: UserRegisterResponse): RegisterUser {
        return RegisterUser(
            data = response.data.orEmpty(),
            message = response.message.orEmpty()
        )
    }
}