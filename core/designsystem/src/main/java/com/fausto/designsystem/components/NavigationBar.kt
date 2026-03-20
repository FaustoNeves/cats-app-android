package com.fausto.designsystem.components

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomBarItem(
    val id: String, val label: String, val icon: ImageVector, val route: Any
)

@Composable
fun CatsBottomBar(
    items: List<BottomBarItem>,
    isSelected: (BottomBarItem) -> Boolean,
    onItemClick: (BottomBarItem) -> Unit
) {
    NavigationBar(modifier = Modifier) {
        items.forEach { item ->
            val selected = isSelected(item)
            NavigationBarItem(selected = selected, onClick = { onItemClick(item) }, icon = {
                Icon(
                    imageVector = item.icon, contentDescription = item.label
                )
            }, label = {
                Text(item.label)
            })
        }
    }
}