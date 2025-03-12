package com.jajan.jajanapps.base

sealed class ResultResponse<out T> {
    data class Success<T>(val data: T): ResultResponse<T>()
    data class Empty(val message: String = "No Data Found"): ResultResponse<Nothing>()
    data class Error(val message: String): ResultResponse<Nothing>()
}