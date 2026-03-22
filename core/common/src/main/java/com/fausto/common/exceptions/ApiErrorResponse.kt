package com.fausto.common.exceptions

data class ApiErrorResponse(
    val code: String,
    val message: String,
    val errors: List<FieldError>? = emptyList()
)

data class FieldError(
    val field: String,
    val reason: String,
    val metadata: Map<String, String>? = null
)