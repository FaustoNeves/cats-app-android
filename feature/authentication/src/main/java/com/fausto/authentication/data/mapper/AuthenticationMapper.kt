package com.fausto.authentication.data.mapper

import com.fausto.authentication.data.dto.response.RegisterResponseDTO
import com.fausto.authentication.domain.model.RegisterModel

fun RegisterResponseDTO.toModel(): RegisterModel = RegisterModel(message = message)