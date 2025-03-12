package com.jajan.jajanapps.base

sealed class UIState<out T> {
    data class Success<T>(val data: T): UIState<T> ()
    data class Empty(val message: String) : UIState<Nothing> ()
    data object Loading: UIState<Nothing>()
    data class Error(val message: String): UIState<Nothing>()
    data object Idle : UIState<Nothing>()
}