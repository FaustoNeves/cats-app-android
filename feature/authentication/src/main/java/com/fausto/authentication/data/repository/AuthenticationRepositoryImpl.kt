package com.fausto.authentication.data.repository

import com.fausto.authentication.data.dto.request.RegisterRequestDTO
import com.fausto.authentication.data.mapper.toModel
import com.fausto.authentication.data.service.AuthenticationService
import com.fausto.authentication.domain.model.RegisterModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import com.fausto.network.cats.apihelper.requireBody
import com.fausto.network.cats.apihelper.safeApiCall
import javax.inject.Inject

class AuthenticationRepositoryImpl @Inject constructor(private val authenticationService: AuthenticationService) :
    AuthenticationRepository {
    override suspend fun register(email: String, password: String): ResultWrapper<RegisterModel> {
        return safeApiCall(apiCall = {
            authenticationService.register(
                RegisterRequestDTO(
                    email = email, password = password
                )
            ).requireBody().toModel()
        })
    }
}