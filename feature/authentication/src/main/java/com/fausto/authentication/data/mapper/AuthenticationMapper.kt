package com.fausto.authentication.data.mapper

import com.fausto.authentication.data.dto.request.ResetPasswordDTO
import com.fausto.authentication.data.dto.response.LoginResponseDTO
import com.fausto.authentication.data.dto.response.VerificationResponseDTO
import com.fausto.authentication.domain.model.LoginModel
import com.fausto.authentication.domain.model.ResetPasswordModel
import com.fausto.authentication.domain.model.VerificationModel

fun VerificationResponseDTO.toModel(): VerificationModel = VerificationModel(message = message)

fun LoginResponseDTO.toModel(): LoginModel = LoginModel(accessToken = accessToken)

fun ResetPasswordDTO.toModel(): ResetPasswordModel =
    ResetPasswordModel(token = token, newPassword = newPassword)