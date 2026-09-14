package com.fausto.network.cats.apihelper

import com.fausto.network.cats.constants.ACCOUNT_NOT_VERIFIED
import com.fausto.network.cats.constants.BREED_DETAILS_NOT_FOUND
import com.fausto.network.cats.constants.EXTERNAL_SERVICE_FAILURE
import com.fausto.network.cats.constants.FORGOT_PASSWORD_VERIFICATION_RESENT
import com.fausto.network.cats.constants.INVALID_CREDENTIALS
import com.fausto.network.cats.constants.INVALID_PASSWORD
import com.fausto.network.cats.constants.NO_INTERNET_CONNECTION
import com.fausto.network.cats.constants.PASSWORD_MISMATCH
import com.fausto.network.cats.constants.PASSWORD_RESET_SUCCESSFULLY
import com.fausto.network.cats.constants.PASSWORD_UPDATED
import com.fausto.network.cats.constants.REGISTER_SUCCESSFUL
import com.fausto.network.cats.constants.TOKEN_EXPIRED
import com.fausto.network.cats.constants.UPDATE_EMAIL_RESENT
import com.fausto.network.cats.constants.USER_NOT_FOUND
import com.fausto.network.cats.constants.VALIDATION_ERROR
import com.fausto.network.cats.constants.VERIFICATION_EMAIL_RESENT
import com.fausto.texts.R.string

fun apiMessageMapper(code: String?): Int {
    return when (code) {
        EXTERNAL_SERVICE_FAILURE -> string.catalog_external_service_failure
        BREED_DETAILS_NOT_FOUND -> string.details_error_requesting_breed_details
        NO_INTERNET_CONNECTION -> string.no_internet_connection
        REGISTER_SUCCESSFUL -> string.register_verification_email_instructions
        VERIFICATION_EMAIL_RESENT -> string.register_resent_verification_email_instructions
        FORGOT_PASSWORD_VERIFICATION_RESENT -> string.forgot_password_verification_resent
        PASSWORD_RESET_SUCCESSFULLY -> string.reset_password_successfully
        UPDATE_EMAIL_RESENT -> string.change_email_verification_resent
        PASSWORD_UPDATED -> string.change_password_updated
        INVALID_CREDENTIALS -> string.login_email_invalid_credentials
        ACCOUNT_NOT_VERIFIED -> string.login_email_account_not_verified
        PASSWORD_MISMATCH -> string.register_passwords_do_not_match
        TOKEN_EXPIRED -> string.account_session_expired
        USER_NOT_FOUND -> string.account_user_not_found
        INVALID_PASSWORD -> string.account_invalid_password
        VALIDATION_ERROR -> string.validation_error
        else -> string.something_went_wrong
    }
}