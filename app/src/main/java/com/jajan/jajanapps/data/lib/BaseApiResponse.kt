package com.jajan.jajanapps.data.lib

import android.util.Log
import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.base.ResultResponse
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
import kotlinx.coroutines.flow.flow
import java.io.IOException
import retrofit2.HttpException

fun<T: BaseResponse> safeApiCall(apiCall: suspend () -> T): Flow<ResultResponse<T>> = flow {
    val response = apiCall()
    Log.d("safeApi ", "safeApiCall: 1")
    if (response.isSuccess == true && response.message != null) {
        Log.d("safeApi ", "safeApiCall: 2")
        if(response is List<*> && response.isEmpty()) {
            Log.d("safeApi ", "safeApiCall: 3")
            emit(ResultResponse.Empty)
        } else {
            Log.d("safeApi ", "safeApiCall: 4")
            emit(ResultResponse.Success(response))
        }
    } else {
        Log.d("safeApi ", "safeApiCall: 5")
        emit(ResultResponse.Error(response.message ?: "Unknow Error1"))
    }
}.catch { error ->
    val errorMessage = when (error) {
        is HttpException -> {
            when (error.code()) {
                in 400..499 ->
                    ClientException(
                        message = "$CLIENT_ERROR: ${error.message}",
                        cause = error
                    )

                in 500..599 -> ServerException(
                    message = "$SERVER_ERROR: ${error.message}",
                    cause = error
                )
                else -> UnknownException(
                    message = "${HTTP_UNKNOWN_ERROR}: ${error.message()}",
                    cause = error
                )
            }
        }
        is IOException -> NetworkException(
            message = "$NETWORK_ERROR: ${error.message}",
            cause = error
        )
        else -> AppException(
            message = "1 $UNKNOWN_ERROR ${error.message}",
            cause = error
        )

    }
    Log.d("safeApi ", "safeApiCall: 6")
    emit(ResultResponse.Error(errorMessage.message ?: "Unknown Error2"))
}