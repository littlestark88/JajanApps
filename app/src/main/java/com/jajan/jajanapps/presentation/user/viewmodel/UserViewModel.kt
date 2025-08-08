package com.jajan.jajanapps.presentation.user.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.domain.user.IUserUseCase
import com.jajan.jajanapps.domain.user.model.LoginUser
import com.jajan.jajanapps.domain.user.model.RegisterUser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UserViewModel(
    private val userUseCase: IUserUseCase,
) : ViewModel() {

    private val _postUserLogin = MutableStateFlow<UIState<LoginUser>>(UIState.Loading)
    val postUserLogin: StateFlow<UIState<LoginUser>> = _postUserLogin

    private val _postUserRegister = MutableStateFlow<UIState<RegisterUser>>(UIState.Loading)
    val postUserRegister: StateFlow<UIState<RegisterUser>> = _postUserRegister

//    private val _postUserChangePassword: MutableStateFlow<UIState<BaseDomainResponse>> = MutableStateFlow(UIState.Loading())
//    val postUserChangePassword: StateFlow<UIState<BaseDomainResponse>> get() = _postUserChangePassword
//
//    private val _postUserChangePhoneNumber: MutableStateFlow<UIState<BaseDomainResponse>> = MutableStateFlow(UIState.Loading())
//    val postUserChangePhoneNumber: StateFlow<UIState<BaseDomainResponse>> get() = _postUserChangePhoneNumber
//
//    private val _postUserVerification: MutableStateFlow<UIState<BaseDomainResponse>> = MutableStateFlow(UIState.Loading())
//    val postUserVerification: StateFlow<UIState<BaseDomainResponse>> get() = _postUserVerification
//
//    fun postUserLogin(email: String, password: String) {
//        viewModelScope.launch {
//            userUseCase.postUserLogin(email, password)
//                .collect {
//                    _postUserLogin.value = it
//                }
//        }
//    }

    fun postUserLogin(email: String, password: String) {
        viewModelScope.launch {
            _postUserLogin.value = UIState.Loading
            userUseCase.postUserLogin(email, password)
                .collect { resultResponse ->
                    when (resultResponse) {
                        is ResultResponse.Success ->{
                            _postUserLogin.value =
                                UIState.Success(resultResponse.data)
                        }

                        is ResultResponse.Empty -> _postUserLogin.value =
                            UIState.Empty

                        is ResultResponse.Error -> _postUserLogin.value =
                            UIState.Error(resultResponse.message)

                        else -> {}
                    }
                }
        }
    }

    fun postUserRegister(email: String, password: String, phoneNumber: String) {
        viewModelScope.launch {
            _postUserRegister.value = UIState.Loading
            userUseCase.postUserRegister(email, password, phoneNumber)
                .collect { resultResponse ->
                    when (resultResponse) {
                        is ResultResponse.Success -> _postUserRegister.value =
                            UIState.Success(resultResponse.data)

                        is ResultResponse.Empty -> _postUserRegister.value =
                            UIState.Empty

                        is ResultResponse.Error -> _postUserRegister.value =
                            UIState.Error(resultResponse.message)

                        else -> {}
                    }
                }
        }
    }

//    fun postUserChangePassword(userId: String, oldPassword: String, newPassword: String) {
//        viewModelScope.launch {
//            userUseCase.postUserChangePassword(userId, oldPassword, newPassword)
//                .collect{
//                    _postUserChangePassword.value = it
//                }
//        }
//    }
//
//    fun postUserChangePhoneNumber(userId: String, oldPhoneNumber: String, newPhoneNumber: String) {
//        viewModelScope.launch {
//            userUseCase.postUserChangePhoneNumber(userId, oldPhoneNumber, newPhoneNumber)
//                .collect{
//                    _postUserChangePassword.value = it
//                }
//        }
//    }
//
//    fun postUserVerification(userId: String, isVerificationUser: Boolean) {
//        viewModelScope.launch {
//            userUseCase.postUserVerification(userId, isVerificationUser)
//                .collect{
//                    _postUserVerification.value = it
//                }
//        }
//    }
}