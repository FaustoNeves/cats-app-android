package com.fausto.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput

@Composable
fun LoadingOverlay(
    isContentDisabled: Boolean,
    modifier: Modifier = Modifier,
    overlayColor: Color = Color.Black.copy(alpha = 0.2f),
    content: @Composable () -> Unit
) {
    Box(modifier = modifier.fillMaxSize()) {
        content()
        if (isContentDisabled) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(overlayColor)
                    .pointerInput(Unit) {})
        }
    }
}