package com.fausto.authentication.data.mapper

import com.fausto.authentication.data.dto.response.LoginResponseDTO
import com.fausto.authentication.data.dto.response.UpdateCredentialsResponseDTO
import com.fausto.authentication.data.dto.response.VerificationResponseDTO
import com.fausto.authentication.domain.model.LoginModel
import com.fausto.authentication.domain.model.UpdateCredentialsModel
import com.fausto.authentication.domain.model.VerificationModel

fun VerificationResponseDTO.toModel(): VerificationModel = VerificationModel(message = message)

fun LoginResponseDTO.toModel(): LoginModel = LoginModel(token = token)

fun UpdateCredentialsResponseDTO.toModel(): UpdateCredentialsModel =
    UpdateCredentialsModel(token = token, message = message)