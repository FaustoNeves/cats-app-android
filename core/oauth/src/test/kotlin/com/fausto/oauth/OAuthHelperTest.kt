package com.fausto.oauth

import org.assertj.core.api.Assertions.assertThat
import kotlin.test.Test

class OAuthHelperTest {

    @Test
    fun `challenge matches the RFC 7636 test vector`() {
        val verifier = "dBjftJeZ4CVP-mB92K27uhbUJU1p1r_wW1gFWFOEjXk"

        assertThat(Pkce.challengeFor(verifier))
            .isEqualTo("E9Melhoa2OwvFrEMTJguCHaoeK1t8URWbuGJSstw-cM")
    }

    @Test
    fun `generated values are url safe and the verifier is 43 characters`() {
        val pkce = Pkce.create()

        assertThat(pkce.verifier).hasSize(43).matches("[A-Za-z0-9_-]+")
        assertThat(pkce.challenge).matches("[A-Za-z0-9_-]+")
    }
}