package com.fausto.authentication.domain.repository

import com.fausto.authentication.domain.model.RegisterModel
import com.fausto.common.result.ResultWrapper

interface AuthenticationRepository {
    suspend fun register(email: String, password: String): ResultWrapper<RegisterModel>
}