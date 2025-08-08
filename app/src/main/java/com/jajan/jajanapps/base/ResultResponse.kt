package com.jajan.jajanapps.base

sealed class ResultResponse<out T> {
    data class Success<out T>(val data: T): ResultResponse<T>()
    object Empty: ResultResponse<Nothing>()
    object Loading: ResultResponse<Nothing>()
    data class Error(val message: String): ResultResponse<Nothing>()
}