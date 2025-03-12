package com.jajan.jajanapps.base

import com.jajan.jajanapps.base.exception.AppException

sealed interface SallyResponseResource<out T> {
    data class Success<T>(val data: T): SallyResponseResource<T>
    data class Error(val exception: AppException, val errorCode: String? =  null):SallyResponseResource<Nothing>
    data class Loading(val status: Boolean) : SallyResponseResource<Nothing>
}