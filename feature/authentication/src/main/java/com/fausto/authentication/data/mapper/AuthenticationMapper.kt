package com.fausto.authentication.data.mapper

import com.fausto.authentication.data.dto.response.AccessTokenDTO
import com.fausto.authentication.data.dto.response.LoginResponseDTO
import com.fausto.authentication.data.dto.response.MessageResponseDTO
import com.fausto.authentication.data.dto.response.UpdateCredentialsResponseDTO
import com.fausto.authentication.data.dto.response.UserProfileResponseDTO
import com.fausto.authentication.domain.model.AccessTokenModel
import com.fausto.authentication.domain.model.LoginModel
import com.fausto.authentication.domain.model.MessageModel
import com.fausto.authentication.domain.model.UpdateCredentialsModel
import com.fausto.authentication.domain.model.UserProfileModel

fun MessageResponseDTO.toModel(): MessageModel = MessageModel(message = message)

fun LoginResponseDTO.toModel(): LoginModel = LoginModel(token = token)

fun UpdateCredentialsResponseDTO.toModel(): UpdateCredentialsModel =
    UpdateCredentialsModel(token = token, message = message)

fun AccessTokenDTO.toModel(): AccessTokenModel =
    AccessTokenModel(message = message, accessToken = accessToken)

fun UserProfileResponseDTO.toModel(): UserProfileModel =
    UserProfileModel(email = email, name = name)