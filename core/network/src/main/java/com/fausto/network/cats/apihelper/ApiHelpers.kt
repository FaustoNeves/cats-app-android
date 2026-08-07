package com.fausto.network.cats.apihelper

import com.fausto.common.result.FormFieldErrorMessage
import com.fausto.common.result.ResultWrapper
import com.fausto.network.cats.exceptions.ApiErrorResponse
import kotlinx.serialization.json.Json
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import java.net.UnknownHostException

/**
 * Whenever you have any http request exception, just checkout this class
 * */
suspend fun <T> safeApiCall(apiCall: suspend () -> T): ResultWrapper<T> {
    return try {
        ResultWrapper.Success(apiCall())

    } catch (e: Exception) {

        when (e) {

            is UnknownHostException, is IOException -> {
                ResultWrapper.Error(
                    message = "You're offline. Check your connection.", code = null
                )
            }

            is HttpException -> {
                val apiError = e.response()?.parseApiError()

                ResultWrapper.Error(
                    message = apiError?.message ?: "Server error. Try again.",
                    code = apiError?.code,
                    formFieldErrorMessage = apiError?.errors?.map {
                        FormFieldErrorMessage(it.field, it.description)
                    } ?: emptyList())
            }

            else -> {
                ResultWrapper.Error(
                    message = "Something went wrong", code = null
                )
            }
        }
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

fun <T> Response<T>.isRequestSuccessful(): Boolean {
    if (raw().isSuccessful) {
        return this.isSuccessful
    } else throw HttpException(this)
}

fun <T> Response<T>.validateRequestAndFetchBody(): T {
    if (!isSuccessful) {
        throw HttpException(this)
    }

    return body() ?: throw Exception("Response body is null")
}