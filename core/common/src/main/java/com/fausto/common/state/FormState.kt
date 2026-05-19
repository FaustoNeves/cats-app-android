package com.fausto.common.state

class FormState(val formFieldErrors: Map<String, String> = emptyMap()) {
    fun hasError(field: String): Boolean = formFieldErrors.containsKey(field)
    fun getErrorMessage(field: String): String? = formFieldErrors[field]
}
