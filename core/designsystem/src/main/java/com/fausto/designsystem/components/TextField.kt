package com.fausto.designsystem.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import com.fausto.designsystem.theme.CatsAppTheme
import java.lang.Error

/**
 * @param onSearch callback to search breed based on the input
 * @param userInput users search text input
 * @param updateUserInput callback to hold the search text input
 * */

@Composable
fun RegularOutlinedTextField(
    modifier: Modifier = Modifier,
    onSearch: () -> Unit,
    userInput: String,
    updateUserInput: ((String) -> Unit)? = null,
    label: @Composable (() -> Unit)? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    isError: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
) {
    OutlinedTextField(
        modifier = modifier.fillMaxWidth(),
        value = userInput,
        onValueChange = {
            updateUserInput?.let { updatedUserInput -> updatedUserInput(it) }
            onSearch.invoke()
        },
        label = label,
        singleLine = true,
        maxLines = 1,
        leadingIcon = leadingIcon,
        trailingIcon = null,
        isError = isError,
        keyboardOptions = keyboardOptions,
    )
}

@Preview(name = "light mode")
@Preview(name = "dark mode", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun SearchTextFieldPreview() {
    CatsAppTheme {
        RegularOutlinedTextField(onSearch = {}, userInput = "", updateUserInput = { _ -> })
    }
}