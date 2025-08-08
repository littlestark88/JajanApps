package com.jajan.jajanapps.domain.user

import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.data.user.remote.IUserRepository
import com.jajan.jajanapps.domain.user.model.LoginUser
import com.jajan.jajanapps.domain.user.model.RegisterUser
import com.jajan.jajanapps.utils.mapper.user.UserDataMapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.transform

class UserInteractor(
    private var userRepository: IUserRepository,
) : IUserUseCase {

    override suspend fun postUserLogin(
        email: String,
        password: String,
    ): Flow<ResultResponse<LoginUser>> =
        userRepository.postLoginUser(email, password).transform { result ->
            when (result) {

                is ResultResponse.Success -> {
                    val userLoginMapper = UserDataMapper.mapToLoginUser(result.data)
                    emit(ResultResponse.Success(userLoginMapper))
                }

                is ResultResponse.Empty -> emit(ResultResponse.Empty)
                is ResultResponse.Loading -> emit(ResultResponse.Loading)
                is ResultResponse.Error -> emit(ResultResponse.Error(result.message))
            }
        }.catch {
            emit(ResultResponse.Error(it.message ?: "Unknown Error Login"))
        }


    override suspend fun postUserRegister(
        email: String,
        password: String,
        phoneNumber: String,
    ): Flow<ResultResponse<RegisterUser>> =
        userRepository.postRegisterUser(email, password, phoneNumber).transform { result ->
            when (result) {
                is ResultResponse.Success -> {
                    val userRegisterMapper = UserDataMapper.mapToRegisterUser(result.data)
                    emit(ResultResponse.Success(userRegisterMapper))
                }

                is ResultResponse.Empty -> emit(ResultResponse.Empty)
                is ResultResponse.Loading -> emit(ResultResponse.Loading)
                is ResultResponse.Error -> emit(ResultResponse.Error(result.message))
            }
        }.catch {
            emit(ResultResponse.Error(it.message ?: "Unknown Error"))
        }

//    override suspend fun postUserChangePhoneNumber(
//        userId: String,
//        oldPhoneNumber: String,
//        newPhoneNumber: String,
//    ): Flow<UIState<BaseDomainResponse>> {
//        return userRepository.postChangePhoneNumberUser(userId, oldPhoneNumber, newPhoneNumber).map {
//            when(it) {
//                is UIState.Success -> UIState.Success(it.data.toDomainBaseResponse())
//                is UIState.Empty -> UIState.Empty()
//                else -> UIState.Error(it.message ?: "")
//            }
//        }.onStart { emit(UIState.Loading()) }
//    }
//
//    override suspend fun postUserChangePassword(
//        userId: String,
//        oldPassword: String,
//        newPassword: String,
//    ): Flow<UIState<BaseDomainResponse>> {
//        return userRepository.postChangePasswordUser(userId, oldPassword, newPassword).map {
//            when(it) {
//                is UIState.Success -> UIState.Success(it.data.toDomainBaseResponse())
//                is UIState.Empty -> UIState.Empty()
//                else -> UIState.Error(it.message ?: "")
//            }
//        }.onStart { emit(UIState.Loading()) }
//    }
//
//    override suspend fun postUserVerification(
//        userId: String,
//        isVerificationUser: Boolean,
//    ): Flow<UIState<BaseDomainResponse>> {
//        return userRepository.postVerificationUser(userId, isVerificationUser).map {
//            when(it) {
//                is UIState.Success -> UIState.Success(it.data.toDomainBaseResponse())
//                is UIState.Empty -> UIState.Empty()
//                else -> UIState.Error(it.message ?: "")
//            }
//        }.onStart { emit(UIState.Loading()) }
//    }
}