package com.fausto.authentication.data.mapper

import com.fausto.authentication.data.dto.response.LoginResponseDTO
import com.fausto.authentication.data.dto.response.UpdateCredentialsResponseDTO
import com.fausto.authentication.data.dto.response.MessageResponseDTO
import com.fausto.authentication.domain.model.LoginModel
import com.fausto.authentication.domain.model.UpdateCredentialsModel
import com.fausto.authentication.domain.model.MessageModel

fun MessageResponseDTO.toModel(): MessageModel = MessageModel(message = message)

fun LoginResponseDTO.toModel(): LoginModel = LoginModel(token = token)

fun UpdateCredentialsResponseDTO.toModel(): UpdateCredentialsModel =
    UpdateCredentialsModel(token = token, message = message)