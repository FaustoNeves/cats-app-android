package com.fausto.oauth.data.service

import com.fausto.oauth.data.dto.request.TokenExchangeRequestDTO
import com.fausto.oauth.data.dto.response.TokenExchangeResponseDTO
import retrofit2.Response
import retrofit2.http.Body

interface OAuthService {

    fun tokenExchange(@Body tokenExchangeRequestDTO: TokenExchangeRequestDTO): Response<TokenExchangeResponseDTO>
}