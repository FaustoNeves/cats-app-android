package com.fausto.oauth

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.core.net.toUri
import com.fausto.deeplink.AUTHORIZATION_CODE_DEEP_LINK_URL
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
            val uri = AUTHORIZATION_CODE_DEEP_LINK_URL(intent.data.toString())
            launch.data = uri.toUri()
            launch.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(launch)
        }
        finish()
    }
}