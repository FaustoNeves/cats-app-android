package com.fausto.authentication.data.mapper

import com.fausto.authentication.data.dto.response.AccessTokenDTO
import com.fausto.authentication.data.dto.response.ForgotPasswordDTO
import com.fausto.authentication.data.dto.response.LoginResponseDTO
import com.fausto.authentication.data.dto.response.RegisterResponseDTO
import com.fausto.authentication.data.dto.response.ResendVerificationDTO
import com.fausto.authentication.data.dto.response.ResetPasswordDTO
import com.fausto.authentication.data.dto.response.UpdateCredentialsResponseDTO
import com.fausto.authentication.data.dto.response.UserProfileResponseDTO
import com.fausto.authentication.domain.model.AccessTokenModel
import com.fausto.authentication.domain.model.ForgotPasswordModel
import com.fausto.authentication.domain.model.LoginModel
import com.fausto.authentication.domain.model.RegisterModel
import com.fausto.authentication.domain.model.ResendVerificationModel
import com.fausto.authentication.domain.model.ResetPasswordModel
import com.fausto.authentication.domain.model.UpdateCredentialsModel
import com.fausto.authentication.domain.model.UserProfileModel
import com.fausto.network.cats.apihelper.apiMessageMapper

fun RegisterResponseDTO.toModel(): RegisterModel = RegisterModel(messageId = apiMessageMapper(code))

fun LoginResponseDTO.toModel(): LoginModel = LoginModel(token = token)

fun ResendVerificationDTO.toModel(): ResendVerificationModel =
    ResendVerificationModel(messageId = apiMessageMapper(code))

fun ForgotPasswordDTO.toModel(): ForgotPasswordModel =
    ForgotPasswordModel(messageId = apiMessageMapper(code))

fun ResetPasswordDTO.toModel(): ResetPasswordModel =
    ResetPasswordModel(messageId = apiMessageMapper(code))

fun UpdateCredentialsResponseDTO.toModel(): UpdateCredentialsModel =
    UpdateCredentialsModel(token = token, messageId = apiMessageMapper(code))

fun AccessTokenDTO.toModel(): AccessTokenModel =
    AccessTokenModel(message = message, accessToken = accessToken)

fun UserProfileResponseDTO.toModel(): UserProfileModel =
    UserProfileModel(email = email, name = name)