package com.jajan.jajanapps.data.lib


import com.jajan.jajanapps.base.SallyResponseResource
import com.jajan.jajanapps.base.exception.AppException
import com.jajan.jajanapps.base.exception.ClientException
import com.jajan.jajanapps.base.exception.NetworkException
import com.jajan.jajanapps.base.exception.ServerException
import com.jajan.jajanapps.base.exception.UnknownException
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.CLIENT_ERROR
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.HTTP_UNKNOWN_ERROR
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.NETWORK_ERROR
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.SERVER_ERROR
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.UNKNOWN_ERROR
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onStart
import retrofit2.HttpException
import java.io.IOException

suspend fun <T> asSallyResponseResourceSuspend(apiCall: suspend () -> T): SallyResponseResource<T> {
    return try {
        SallyResponseResource.Loading(true)
        val response = apiCall.invoke()
        SallyResponseResource.Success(response)
    } catch (error: Throwable) {
        val exception = when (error) {
            is HttpException -> {
                when (error.code()) {
                    in 400..499 ->
                        ClientException(
                            message = "${CLIENT_ERROR}: ${error.code()}",
                            cause = error
                        )

                    in 500..599 -> ServerException(
                        message = "${SERVER_ERROR}: ${error.code()}",
                        cause = error
                    )

                    else -> UnknownException(
                        message = "${HTTP_UNKNOWN_ERROR}: ${error.code()}",
                        cause = error
                    )
                }
            }

            is IOException -> NetworkException(
                message = NETWORK_ERROR,
                cause = error
            )

            else -> AppException(
                message = UNKNOWN_ERROR,
                cause = error
            )
        }

        val errorCode = when (error) {
            is HttpException -> {
                when (error.code()) {
                    in 400..499 -> {
                        "#ER${error.code()}"
                    }

                    in 500..599 -> {
                        "#ER${error.code()}"
                    }

                    else -> {
                        "#ER${error.code()}"
                    }
                }
            }

            else -> {
                error.cause?.message.toString()
            }
        }
            SallyResponseResource.Error(exception, errorCode)
    } finally {
        SallyResponseResource.Loading(false)
    }
}

fun <T> Flow<T>.asSallyResponseResourceFlow(): Flow<SallyResponseResource<T>> {
    return this
        .map<T, SallyResponseResource<T>> {
            SallyResponseResource.Success(it)
        }
        .onStart { emit(SallyResponseResource.Loading(true)) }
        .onCompletion { emit(SallyResponseResource.Loading(false)) }
        .catch { error ->
            val exception = when (error) {
                is HttpException -> {
                    when (error.code()) {
                        in 400..499 -> {
                            ClientException(
                                message = "${CLIENT_ERROR}: ${error.code()}",
                                cause = error
                            )
                        }

                        in 500..599 -> {
                            ServerException(
                                message = "${SERVER_ERROR}: ${error.code()}",
                                cause = error
                            )
                        }

                        else -> {
                            UnknownException(
                                message = "${HTTP_UNKNOWN_ERROR}: ${error.code()}",
                                cause = error
                            )
                        }
                    }
                }

                is IOException -> NetworkException(
                    message = NETWORK_ERROR,
                    cause = error
                )

                else -> AppException(
                    message = UNKNOWN_ERROR,
                    cause = error
                )
            }

            val errorCode = when (error) {
                is HttpException -> {
                    when (error.code()) {
                        in 400..499 -> {
                            "#ER${error.code()}"
                        }

                        in 500..599 -> {
                            "#ER${error.code()}"
                        }

                        else -> {
                            "#ER${error.code()}"
                        }
                    }
                }

                else -> {
                    error.cause?.message.toString()
                }
            }
            emit(SallyResponseResource.Error(exception, errorCode))
        }
}