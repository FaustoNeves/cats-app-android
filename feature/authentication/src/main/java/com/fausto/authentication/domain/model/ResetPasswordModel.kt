package com.fausto.authentication.domain.model

data class ResetPasswordModel(val token: String, val newPassword: String)