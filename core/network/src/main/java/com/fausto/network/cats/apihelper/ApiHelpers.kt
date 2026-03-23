package com.fausto.network.cats.apihelper

import com.fausto.network.cats.exceptions.ApiErrorResponse
import com.fausto.common.result.ResultWrapper
import kotlinx.serialization.json.Json
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import java.net.UnknownHostException

suspend fun <T> safeApiCall(apiCall: suspend () -> T): ResultWrapper<T> {
    return try {
        ResultWrapper.Success(apiCall())

    } catch (e: Exception) {

        val message = when (e) {

            is UnknownHostException, is IOException -> "You're offline. Check your connection."

            is HttpException -> {
                val apiError = e.response()?.parseApiError()
                apiError?.message ?: "Server error. Try again."
            }

            else -> "Something went wrong"
        }

        ResultWrapper.Error(message)
    }
}

private val json = Json {
    ignoreUnknownKeys = true
}

fun Response<*>.parseApiError(): ApiErrorResponse? {
    return try {
        val errorBody = errorBody()?.string() ?: return null
        json.decodeFromString<ApiErrorResponse>(errorBody)
    } catch (e: Exception) {
        null
    }
}

fun <T> Response<T>.requireBody(): T {
    if (!isSuccessful) {
        throw HttpException(this)
    }

    return body() ?: throw Exception("Response body is null")
}