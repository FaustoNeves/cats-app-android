package com.fausto.designsystem.components

import android.content.res.Configuration
import android.util.Log
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.fausto.designsystem.R
import com.fausto.designsystem.theme.CatsAppTheme
import java.util.UUID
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
 * @param errorMessage text which presents the details regarding the dialog's purpose.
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
    errorMessage: String,
    buttonText: String? = null,
) {
    val errorKey = UUID.randomUUID().mostSignificantBits
    key(errorKey) {
        AlertDialog(
            modifier = modifier.padding(top = 12.dp, bottom = 12.dp),
            text = {
                Text(
                    text = errorMessage
                )
            },
            onDismissRequest = {
                onDismissRequest?.invoke()
            },
            confirmButton = {
                TextButton(onClick = {
                    confirmButtonAction?.invoke()
                }, content = {
                    Text(
                        text = buttonText ?: stringResource(textModule.string.try_again_button)
                    )
                })
            },
            dismissButton = {
                dismissButtonAction?.let { dismissAction ->
                    TextButton(onClick = {
                        dismissAction.invoke()
                    }, content = {
                        Text(text = stringResource(textModule.string.dismiss_button))
                    })
                }
            },
            icon = {
                Icon(
                    painter = painterResource(R.drawable.baseline_error_24),
                    contentDescription = contentDescriptionIcon,
                    tint = MaterialTheme.colorScheme.error
                )
            },
            title = {
                Text(text = title ?: stringResource(textModule.string.error_dialog_title))
            },
            properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)
        )
    }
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
            errorMessage = "Failed to retrieve cats",
            buttonText = "Try again"
        )
    }
}
