package com.fausto.network.cats.apihelper

import com.fausto.common.result.FormFieldErrorMessage
import com.fausto.common.result.ResultWrapper
import com.fausto.network.cats.constants.NO_INTERNET_CONNECTION
import com.fausto.network.cats.constants.SERVER_ERROR
import com.fausto.network.cats.exceptions.ApiErrorResponse
import kotlinx.serialization.json.Json
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import java.net.UnknownHostException

suspend fun <T> safeApiCall(apiCall: suspend () -> T): ResultWrapper<T> {
    return try {
        ResultWrapper.Success(apiCall())

    } catch (e: Exception) {

        when (e) {

            is UnknownHostException, is IOException -> {
                ResultWrapper.Error(
                    messageId = apiMessageMapper(NO_INTERNET_CONNECTION)
                )
            }

            is HttpException -> {
                val apiError = e.response()?.parseApiError()

                ResultWrapper.Error(
                    code = apiError?.code,
                    messageId = apiMessageMapper(apiError?.code),
                    formFieldErrorMessage = apiError?.errors?.map {
                        FormFieldErrorMessage(it.field, it.description)
                    } ?: emptyList())
            }

            else -> {
                ResultWrapper.Error(
                    messageId = apiMessageMapper(SERVER_ERROR)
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

    return body() ?: throw Exception()
}