package com.fausto.designsystem.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun SectionItem(
    icon: ImageVector,
    contentDescription: String,
    contentColor: Color? = null,
    description: String,
    onAction: (() -> Unit)? = null,
) {
    Row(modifier = Modifier.clickable(onClick = {
        onAction?.invoke()
    })) {
        Icon(
            modifier = Modifier.padding(end = 8.dp),
            imageVector = icon,
            contentDescription = contentDescription,
            tint = contentColor ?: LocalContentColor.current
        )
        Text(
            modifier = Modifier,
            text = description,
            color = contentColor ?: LocalContentColor.current
        )
    }
}