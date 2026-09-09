package com.fausto.network.cats.apihelper

import com.fausto.network.cats.constants.ACCOUNT_NOT_VERIFIED
import com.fausto.network.cats.constants.BREED_DETAILS_NOT_FOUND
import com.fausto.network.cats.constants.EXTERNAL_SERVICE_FAILURE
import com.fausto.network.cats.constants.FORGOT_PASSWORD_VERIFICATION_RESENT
import com.fausto.network.cats.constants.INVALID_CREDENTIALS
import com.fausto.network.cats.constants.NO_INTERNET_CONNECTION
import com.fausto.network.cats.constants.PASSWORD_RESET_SUCCESSFULLY
import com.fausto.network.cats.constants.PASSWORD_UPDATED
import com.fausto.network.cats.constants.REGISTER_SUCCESSFUL
import com.fausto.network.cats.constants.UPDATE_EMAIL_RESENT
import com.fausto.network.cats.constants.VERIFICATION_EMAIL_RESENT
import com.fausto.texts.R

fun apiMessageMapper(code: String?): Int {
    return when (code) {
        EXTERNAL_SERVICE_FAILURE -> R.string.catalog_external_service_failure
        BREED_DETAILS_NOT_FOUND -> R.string.details_error_requesting_breed_details
        NO_INTERNET_CONNECTION -> R.string.no_internet_connection
        REGISTER_SUCCESSFUL -> R.string.register_verification_email_instructions
        VERIFICATION_EMAIL_RESENT -> R.string.register_resent_verification_email_instructions
        FORGOT_PASSWORD_VERIFICATION_RESENT -> R.string.forgot_password_verification_resent
        PASSWORD_RESET_SUCCESSFULLY -> R.string.reset_password_successfully
        UPDATE_EMAIL_RESENT -> R.string.change_email_verification_resent
        PASSWORD_UPDATED -> R.string.change_password_updated
        INVALID_CREDENTIALS -> R.string.login_email_invalid_credentials
        ACCOUNT_NOT_VERIFIED -> R.string.login_email_account_not_verified
        else -> R.string.something_went_wrong
    }
}