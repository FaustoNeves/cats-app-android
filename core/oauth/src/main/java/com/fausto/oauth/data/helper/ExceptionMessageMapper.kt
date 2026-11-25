package com.fausto.oauth.data.helper

import com.fausto.texts.R

const val BUILD_AUTHORIZATION_URL_ERROR_CODE = "BUILD_AUTHORIZATION_URL_ERROR_CODE"
const val STATE_ERROR_CODE = "STATE_ERROR_CODE"

fun exceptionMessageMapper(code: String): Int {
    return when (code) {
        BUILD_AUTHORIZATION_URL_ERROR_CODE -> R.string.build_authorization_url_error_code
        STATE_ERROR_CODE -> R.string.error_state
        else -> R.string.authorization_server_unavailable
    }
}