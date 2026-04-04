package com.fausto.designsystem.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CooldownButton(cooldown: Int?, onClick: () -> Unit, content: @Composable RowScope.() -> Unit) {
    val cooldownResetsAt = 0
    Button(modifier = Modifier, enabled = cooldown == cooldownResetsAt, onClick = {
        onClick()
    }, content = {
        content()
    })
}