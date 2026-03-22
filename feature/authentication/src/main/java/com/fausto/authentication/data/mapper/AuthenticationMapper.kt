package com.fausto.authentication.data.mapper

import com.fausto.authentication.data.dto.request.RegisterRequestDTO
import com.fausto.authentication.data.dto.response.RegisterResponseDTO
import com.fausto.authentication.domain.model.UserModel

fun RegisterResponseDTO.toModel(): UserModel =
    UserModel(email = email, verificationToken = verificationToken)