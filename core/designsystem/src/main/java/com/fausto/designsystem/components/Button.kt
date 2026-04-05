package com.fausto.designsystem.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CooldownButton(
    enabled: Boolean,
    onClick: () -> Unit,
    content: @Composable() (RowScope.() -> Unit),
) {
    Button(modifier = Modifier, enabled = enabled, onClick = {
        onClick()
    }, content = {
        content()
    })
}