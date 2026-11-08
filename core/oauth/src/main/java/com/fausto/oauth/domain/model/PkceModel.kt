package com.fausto.oauth.domain.model

data class PkceModel(val verifier: String, val challenge: String, val state: String)
