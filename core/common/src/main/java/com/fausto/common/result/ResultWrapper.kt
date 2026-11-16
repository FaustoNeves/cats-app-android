package com.fausto.common.result

sealed class ResultWrapper<out T> {
    data class Success<T>(val data: T) : ResultWrapper<T>()
    data class Error(
        val code: String? = null,
        val messageId: Int? = null,
        val formFieldErrorMessage: List<FormFieldErrorMessage> = emptyList()
    ) : ResultWrapper<Nothing>()
}