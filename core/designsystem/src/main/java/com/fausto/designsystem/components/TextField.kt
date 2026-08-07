package com.fausto.designsystem.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import com.fausto.designsystem.theme.CatsAppTheme
import com.fausto.texts.R

/**
 * @param onSearch callback to search breed based on the input
 * @param userInput users search text input
 * @param onValueChange callback to hold the search text input
 * */

@Composable
fun RegularOutlinedTextField(
    modifier: Modifier = Modifier,
    onSearch: (() -> Unit)? = null,
    userInput: String,
    onValueChange: ((String) -> Unit)? = null,
    enabled: Boolean = true,
    label: @Composable (() -> Unit)? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    supportingText: String? = null,
    isEmailField: Boolean = false,
) {
    OutlinedTextField(
        modifier = modifier.fillMaxWidth(),
        value = userInput,
        onValueChange = {
            onValueChange?.let { updatedUserInput -> updatedUserInput(it) }
            onSearch?.invoke()
        },
        enabled = enabled,
        label = label,
        singleLine = true,
        maxLines = 1,
        leadingIcon = leadingIcon,
        trailingIcon = null,
        isError = supportingText != null,
        supportingText = {
            supportingText?.let { Text(text = it) }
        },
        keyboardOptions = if (isEmailField) KeyboardOptions(keyboardType = KeyboardType.Email) else KeyboardOptions.Default,
    )
}

@Composable
fun PasswordOutlinedTextField(
    modifier: Modifier = Modifier,
    userInput: String,
    onValueChange: (String) -> Unit,
    enabled: Boolean = true,
    label: @Composable (() -> Unit)? = null,
    supportingText: String? = null,
    passwordVisible: Boolean,
    onPasswordVisibilityChange: () -> Unit,
) {
    OutlinedTextField(
        value = userInput,
        onValueChange = { onValueChange.invoke(it) },
        enabled = enabled,
        modifier = modifier,
        label = label,
        singleLine = true,
        visualTransformation = if (passwordVisible) {
            VisualTransformation.None
        } else {
            PasswordVisualTransformation()
        },
        isError = supportingText != null,
        trailingIcon = {
            IconButton(onClick = onPasswordVisibilityChange) {
                Icon(
                    imageVector = if (passwordVisible) Icons.Default.Visibility
                    else Icons.Default.VisibilityOff,
                    contentDescription = if (passwordVisible) stringResource(R.string.text_field_component_content_description_hide_password)
                    else stringResource(R.string.text_field_component_content_description_show_password)
                )
            }
        },
        supportingText = {
            supportingText?.let { Text(text = it) }
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password, imeAction = ImeAction.Done
        ),
    )
}

@Preview(name = "light mode")
@Preview(name = "dark mode", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun SearchTextFieldPreview() {
    CatsAppTheme {
        RegularOutlinedTextField(onSearch = {}, userInput = "", onValueChange = { _ -> })
    }
}