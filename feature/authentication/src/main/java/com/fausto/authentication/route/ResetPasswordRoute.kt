package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import com.fausto.authentication.ui.resetpassword.screen.ResetPasswordScreen
import com.fausto.authentication.ui.resetpassword.viewmodel.ResetPasswordViewModel
import com.fausto.deeplink.NavDeepLinkRecipeKey
import kotlinx.serialization.Serializable

val RESET_PASSWORD_DEEP_LINK_URL =
    "catsapp://auth/reset-password" + "?${ResetPasswordKey::token.name}={${ResetPasswordKey::token.name}}"

@Serializable
data class ResetPasswordKey(val token: String) : NavDeepLinkRecipeKey {
    override val name: String = "reset-password"
    override val parent: NavKey = LoginKey
    override val deeplinkUrl: String = RESET_PASSWORD_DEEP_LINK_URL
}

@Composable
fun ResetPasswordRoute(
    modifier: Modifier = Modifier,
    resetPasswordViewModel: ResetPasswordViewModel,
    onBackAction: () -> Unit
) {
    val resetPasswordUIState by resetPasswordViewModel.resetPasswordUIState.collectAsStateWithLifecycle()
    val formState by resetPasswordViewModel.formState.collectAsStateWithLifecycle()
    ResetPasswordScreen(
        modifier = modifier,
        uiState = resetPasswordUIState,
        formState = formState,
        updatePasswordInput = { resetPasswordViewModel.updatePasswordInput(it) },
        updateConfirmPasswordInput = { resetPasswordViewModel.updateConfirmPasswordInput(it) },
        togglePasswordVisibility = { resetPasswordViewModel.togglePasswordVisibility() },
        toggleConfirmPasswordVisibility = { resetPasswordViewModel.toggleConfirmPasswordVisibility() },
        onConfirmResetPassword = {
            resetPasswordViewModel.resetPassword()
        },
        onBackAction = { onBackAction() })
}