package com.fausto.oauth

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import dagger.hilt.android.AndroidEntryPoint

/** Validações*/
// Validar o state salvo com o state retornado em intent.data, se o state salvo for igual ao state retornado, devolve uri para a main activity
// Se houver algum atributo de erro, não retornar a uri
// Caso esteja tudo correto, autenticar o usuário, salvar o token de acesso e mover o usuário para a área logada

// À princípio, não é necessário alterar nada em TokenRepositoryImpl

@AndroidEntryPoint
class OAuthRedirectActivity : ComponentActivity() {

//    private val oAuthRedirectViewModel: OAuthRedirectViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//        intent.data?.let { oAuthRedirectViewModel.resolveRedirectURI(it) }

        packageManager.getLaunchIntentForPackage(packageName)?.let { launch ->
//            val oAuthURI = (LOGIN_DEEP_LINK_URL + "?isOauthFlow=${true}").toUri()
//            val oAuthURI = ("catsapp://auth/login?isOAuthFlow=${true}").toUri()
//            val authorizationCode: String? = intent.data?.getQueryParameter("code")
//            val state: String? = intent.data?.getQueryParameter("state")
//            val uri = authorizationCode?.let { authorizationCode ->
//                state?.let { state ->
//                    AUTHORIZATION_CODE_DEEP_LINK_URL(
//                        authorizationCode = authorizationCode, state = state
//                    )
//                }
//            }
            launch.data = intent.data
            launch.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(launch)
        }
        finish()
    }
}