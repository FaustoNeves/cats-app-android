package com.fausto.oauth.data.service

import com.fausto.oauth.data.dto.response.TokenExchangeResponseDTO
import retrofit2.Response
import retrofit2.http.FieldMap
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface OAuthService {
    @FormUrlEncoded
    @POST("oauth2/token")
    suspend fun tokenExchange(@FieldMap tokenExchangeRequestDTO: Map<String, String>): Response<TokenExchangeResponseDTO>
}