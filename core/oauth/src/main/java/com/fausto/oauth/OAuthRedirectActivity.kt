package com.fausto.oauth

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.core.net.toUri
import com.fausto.deeplink.LOGIN_DEEP_LINK_URL
import dagger.hilt.android.AndroidEntryPoint

/** Base para retornar dados*/
//Considerando que o deeplink de login não cause bugs, esta activity deve montar um deeplink para a tela de login

/** Validações*/
// 1.Validar o state salvo com o state retornado em intent.data, se o state salvo for igual ao state retornado, devolve deeplink
//   Se houver algum atributo de erro, não retornar nada

//2. À princípio, não é necessário alterar nada em TokenRepositoryImpl

@AndroidEntryPoint
class OAuthRedirectActivity : ComponentActivity() {

//    private val oAuthRedirectViewModel: OAuthRedirectViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//        intent.data?.let { oAuthRedirectViewModel.resolveRedirectURI(it) }

        packageManager.getLaunchIntentForPackage(packageName)?.let { launch ->
            val oAuthURI = (LOGIN_DEEP_LINK_URL + "?isOauthFlow=${true}").toUri()
            launch.data = oAuthURI
            launch.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(launch)
        }
        finish()
    }
}