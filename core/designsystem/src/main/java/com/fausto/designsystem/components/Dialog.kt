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
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.fausto.designsystem.R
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
 * @param buttonText confirm button's text.
 */

@Composable
fun ErrorDialog(
    modifier: Modifier = Modifier,
    onDismissRequest: (() -> Unit)? = null,
    confirmButtonAction: (() -> Unit)? = null,
    dismissButtonAction: (() -> Unit)? = null,
    contentDescriptionIcon: String? = null,
    title: String? = null,
    message: String,
    buttonText: String? = null,
) {
    AlertDialog(
        modifier = modifier.padding(top = 12.dp, bottom = 12.dp), text = {
            Text(
                text = message
            )
        }, onDismissRequest = {
            onDismissRequest?.invoke()
        }, confirmButton = {
            Button(onClick = {
                confirmButtonAction?.invoke()
            }, content = {
                Text(
                    text = buttonText ?: stringResource(textModule.string.try_again_button)
                )
            })
        }, dismissButton = {
            dismissButtonAction?.let { dismissAction ->
                OutlinedButton(onClick = {
                    dismissAction.invoke()
                }, content = {
                    Text(text = stringResource(textModule.string.dismiss_button))
                })
            }
        }, icon = {
            Icon(
                painter = painterResource(R.drawable.baseline_error_24),
                contentDescription = contentDescriptionIcon,
                tint = MaterialTheme.colorScheme.error
            )
        }, title = {
            Text(text = title ?: stringResource(textModule.string.error_dialog_title))
        }, properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)
    )
}

@Preview(name = "light mode")
@Preview(name = "dark mode", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun ErrorScreenPreview() {
    CatsAppTheme {
        ErrorDialog(
            onDismissRequest = {},
            confirmButtonAction = {},
            dismissButtonAction = {},
            title = "Error title",
            message = "Failed to retrieve cats",
            buttonText = "Try again"
        )
    }
}

@Composable
fun TextFieldDialog(
    onDismissRequest: () -> Unit,
    properties: DialogProperties = DialogProperties(),
    userInput: String,
    updateUserInput: (String) -> Unit,
    message: String,
    supportingText: String?,
    confirmButtonAction: (() -> Unit)? = null,
    dismissButtonAction: (() -> Unit)? = null,
    isPasswordTextField: Boolean = false,
    isPasswordVisible: Boolean = false,
    togglePasswordVisibility: (() -> Unit)? = null,
    errorMessage: String? = null,
    isContentDisabled: Boolean = false,
) {

    Dialog(
        onDismissRequest = onDismissRequest, properties = properties, content = {
            LoadingOverlay(
                isContentDisabled = isContentDisabled
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    Card(
                        modifier = Modifier
                            .align(Alignment.Center)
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
                                errorMessage = supportingText,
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
                                    dismissButtonAction?.invoke()
                                }, content = {
                                    Text(text = stringResource(textModule.string.dismiss_button))
                                })
                                Button(onClick = {
                                    confirmButtonAction?.invoke()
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
