package com.fausto.network.cats.exceptions

import kotlinx.serialization.Serializable

@Serializable
data class ApiErrorResponse(
    val code: String,
    val message: String,
    val errors: List<FieldError>? = null
)

@Serializable
data class FieldError(
    val field: String,
    val reason: String,
    val metadata: Map<String, String>? = null
)