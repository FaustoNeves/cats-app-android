package com.fausto.oauth.domain.repository

import com.fausto.oauth.domain.model.PkceModel

interface PkceRepository {

    suspend fun createPkce(): PkceModel
}