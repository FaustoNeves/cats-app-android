package com.fausto.designsystem.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.fausto.texts.R

@Composable
fun IconBackButton(backButtonAction: () -> Unit) {
    IconButton(onClick = {
        backButtonAction()
    }) {
        Icon(
            imageVector = Icons.AutoMirrored.Default.ArrowBack,
            contentDescription = stringResource(R.string.back_button_content_description)
        )
    }
}