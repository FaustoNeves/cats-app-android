package com.fausto.oauth.data.helper

import com.fausto.texts.R

const val BUILD_AUTHORIZATION_URL_ERROR_CODE = "BUILD_AUTHORIZATION_URL_ERROR_CODE"

fun exceptionMessageMapper(code: String) {
    when (code) {
        BUILD_AUTHORIZATION_URL_ERROR_CODE -> R.string.build_authorization_url_error_code
    }
}