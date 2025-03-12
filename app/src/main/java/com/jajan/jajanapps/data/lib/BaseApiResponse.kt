package com.jajan.jajanapps.data.lib

import android.util.Log
import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.base.ResultResponse
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.base.exception.AppException
import com.jajan.jajanapps.base.exception.ClientException
import com.jajan.jajanapps.base.exception.NetworkException
import com.jajan.jajanapps.base.exception.ServerException
import com.jajan.jajanapps.base.exception.UnknownException
import com.jajan.jajanapps.utils.preferences.UserPreferencesKeys.CLIENT_ERROR
import com.jajan.jajanapps.utils.preferences.UserPreferencesKeys.HTTP_UNKNOWN_ERROR
import com.jajan.jajanapps.utils.preferences.UserPreferencesKeys.NETWORK_ERROR
import com.jajan.jajanapps.utils.preferences.UserPreferencesKeys.SERVER_ERROR
import com.jajan.jajanapps.utils.preferences.UserPreferencesKeys.UNKNOWN_ERROR
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import okio.IOException
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOError

//suspend fun <T> apiCall(apiResponse: suspend () -> Response<T>): UIState<T> {
//    try {
//        val response = apiResponse()
//        if (response.isSuccessful) {
//            val body = response.body()
//            body?.let {
//                return UIState.Success(body)
//            }
//        }
//        return error("${response.code()} ${response.message()}")
//    } catch (e: Exception) {
//        return error(e.message ?: e.toString())
//    } catch (e: Throwable) {
//        return error(e.message ?: e.toString())
//    }
//}

//private fun <T> error(errorMessage: String): UIState<T> =
//    UIState.Error(errorMessage)

fun<T: BaseResponse> safeApiCall(apiCall: suspend () -> T): Flow<ResultResponse<T>> = flow {
    val response = apiCall()
    Log.d("safeApi ", "safeApiCall: 1")
    if (response.isSuccess == true && response.message != null) {
        Log.d("safeApi ", "safeApiCall: 2")
        if((response as? List<*>)?.isEmpty() != null) {
            Log.d("safeApi ", "safeApiCall: 3")
            emit(ResultResponse.Empty(response.message))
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
                        message = "$CLIENT_ERROR: ${error.code()}",
                        cause = error
                    )

                in 500..599 -> ServerException(
                    message = "$SERVER_ERROR: ${error.code()}",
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
            message = "1 $UNKNOWN_ERROR",
            cause = error
        )

    }
    Log.d("safeApi ", "safeApiCall: 6")
    emit(ResultResponse.Error(errorMessage.message ?: "Unknown Error2"))
}