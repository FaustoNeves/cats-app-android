package com.fausto.designsystem.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.fausto.designsystem.theme.CatsAppTheme
import com.fausto.texts.R as textModule

/**
 * @param onDismissRequest called when the user tries to dismiss the Dialog by clicking outside or
 *   pressing the back button. This is not called when the dismiss button is clicked.
 * @param confirmButtonAction button which is meant to confirm a proposed action, thus resolving what
 *   triggered the dialog. The dialog does not set up any events for this button so they need to be
 *   set up by the caller.
 * @param modifier the [Modifier] to be applied to this dialog.
 * @param dismissButtonAction button which is meant to dismiss the dialog. The dialog does not set up any
 *   events for this button so they need to be set up by the caller.
 * @param title title which should specify the purpose of the dialog. The title is not mandatory,
 *   because there may be sufficient information inside the error message.
 * @param message text which presents the details regarding the dialog's purpose.
 * @param confirmButtonText confirm button's text.
 */

@Composable
fun RegularDialog(
    modifier: Modifier = Modifier,
    onDismissRequest: (() -> Unit)? = null,
    confirmButtonAction: (() -> Unit)? = null,
    dismissButtonAction: (() -> Unit)? = null,
    icon: @Composable (() -> Unit)? = null,
    title: String,
    message: String? = null,
    confirmButtonText: String,
    dismissButtonText: String? = null,
    dialogProperties: DialogProperties? = null,
) {
    AlertDialog(
        modifier = modifier.padding(top = 12.dp, bottom = 12.dp), onDismissRequest = {
            onDismissRequest?.invoke()
        }, confirmButton = {
            Button(onClick = {
                confirmButtonAction?.invoke()
            }, content = {
                Text(
                    text = confirmButtonText
                )
            })
        }, dismissButton = {
            dismissButtonAction?.let { dismissAction ->
                OutlinedButton(onClick = {
                    dismissAction.invoke()
                }, content = {
                    Text(
                        text = dismissButtonText ?: stringResource(textModule.string.dismiss_button)
                    )
                })
            }
        }, icon = icon, title = {
            Text(text = title)
        }, text = {
            message?.let {
                Text(
                    text = it
                )
            }
        }, properties = dialogProperties ?: DialogProperties(
            dismissOnBackPress = false, dismissOnClickOutside = false
        )
    )
}

@Preview(name = "light mode")
@Preview(name = "dark mode", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun RegularScreenPreview() {
    CatsAppTheme {
        RegularDialog(
            onDismissRequest = {},
            confirmButtonAction = {},
            dismissButtonAction = {},
            title = "Error title",
            message = "Failed to retrieve cats",
            confirmButtonText = "Try again",
        )
    }
}

@Composable
fun TextFieldDialog(
    onDismissRequest: () -> Unit,
    properties: DialogProperties? = null,
    userInput: String,
    updateUserInput: (String) -> Unit,
    message: String,
    supportingText: String?,
    confirmButtonAction: (() -> Unit),
    dismissButtonAction: (() -> Unit),
    isPasswordTextField: Boolean = false,
    isPasswordVisible: Boolean = false,
    togglePasswordVisibility: (() -> Unit)? = null,
    errorMessage: String? = null,
    isContentDisabled: Boolean = false,
) {
    Dialog(
        onDismissRequest = onDismissRequest, properties = properties ?: DialogProperties(
            dismissOnBackPress = true, dismissOnClickOutside = true
        ), content = {
            LoadingOverlay(
                isContentDisabled = isContentDisabled
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Card(
                        modifier = Modifier.align(Alignment.Center)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(
                                    start = 12.dp,
                                    top = 12.dp,
                                    end = 12.dp,
                                    bottom = 8.dp,
                                )
                                .align(Alignment.CenterHorizontally),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(message)
                            Spacer(Modifier.height(18.dp))
                            if (isPasswordTextField) PasswordOutlinedTextField(
                                userInput = userInput,
                                onValueChange = updateUserInput,
                                passwordVisible = isPasswordVisible,
                                onPasswordVisibilityChange = { togglePasswordVisibility?.invoke() },
                                supportingText = supportingText,
                            )
                            else RegularOutlinedTextField(
                                userInput = userInput,
                                onValueChange = updateUserInput,
                                supportingText = supportingText,
                            )
                            if (isContentDisabled) IndeterminateCircularIndicator(fillMaxSize = false)
                            Spacer(Modifier.height(24.dp))
                            errorMessage?.let {
                                Text(errorMessage)
                                Spacer(Modifier.height(24.dp))
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(
                                    space = 16.dp, alignment = Alignment.End
                                )
                            ) {
                                OutlinedButton(onClick = {
                                    dismissButtonAction.invoke()
                                }, content = {
                                    Text(text = stringResource(textModule.string.dismiss_button))
                                })
                                Button(onClick = {
                                    confirmButtonAction.invoke()
                                }, content = {
                                    Text(
                                        text = stringResource(textModule.string.confirm_button)
                                    )
                                })
                            }
                        }
                    }
                }
            }
        })
}

@Composable
fun NewPasswordDialog(
    onDismissRequest: () -> Unit,
    properties: DialogProperties? = null,
    passwordInput: String,
    confirmPasswordInput: String,
    updatePasswordInput: (String) -> Unit,
    updateConfirmPasswordInput: (String) -> Unit,
    passwordSupportingText: String?,
    confirmPasswordSupportingText: String?,
    isPasswordVisible: Boolean,
    isConfirmPasswordVisible: Boolean,
    togglePasswordVisibility: (() -> Unit),
    toggleConfirmPasswordVisibility: (() -> Unit),
    errorMessage: String? = null,
    isContentDisabled: Boolean = false,
    confirmButtonAction: (() -> Unit),
    dismissButtonAction: (() -> Unit),
) {
    Dialog(
        onDismissRequest = onDismissRequest, properties = properties ?: DialogProperties(
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false,
        ), content = {
            LoadingOverlay(
                isContentDisabled = isContentDisabled
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Card(
                        modifier = Modifier.align(Alignment.Center)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(
                                    start = 12.dp,
                                    top = 12.dp,
                                    end = 12.dp,
                                    bottom = 8.dp,
                                )
                                .align(Alignment.CenterHorizontally),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("Choose a new password")
                            Spacer(Modifier.height(18.dp))
                            PasswordOutlinedTextField(
                                userInput = passwordInput,
                                onValueChange = updatePasswordInput,
                                passwordVisible = isPasswordVisible,
                                onPasswordVisibilityChange = { togglePasswordVisibility.invoke() },
                                supportingText = passwordSupportingText,
                            )
                            Text("Confirm your password")
                            Spacer(Modifier.height(18.dp))
                            PasswordOutlinedTextField(
                                userInput = confirmPasswordInput,
                                onValueChange = updateConfirmPasswordInput,
                                passwordVisible = isConfirmPasswordVisible,
                                onPasswordVisibilityChange = { toggleConfirmPasswordVisibility.invoke() },
                                supportingText = confirmPasswordSupportingText,
                            )
                            if (isContentDisabled) IndeterminateCircularIndicator(fillMaxSize = false)
                            Spacer(Modifier.height(24.dp))
                            errorMessage?.let {
                                Text(errorMessage)
                                Spacer(Modifier.height(24.dp))
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(
                                    space = 16.dp, alignment = Alignment.End
                                )
                            ) {
                                OutlinedButton(onClick = {
                                    dismissButtonAction.invoke()
                                }, content = {
                                    Text(text = stringResource(textModule.string.dismiss_button))
                                })
                                Button(onClick = {
                                    confirmButtonAction.invoke()
                                }, content = {
                                    Text(
                                        text = stringResource(textModule.string.confirm_button)
                                    )
                                })
                            }
                        }
                    }
                }
            }
        })
}
