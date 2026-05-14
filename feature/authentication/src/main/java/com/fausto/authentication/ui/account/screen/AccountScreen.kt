package com.fausto.authentication.ui.account.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun AccountScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(start = 8.dp, end = 8.dp)) {
        Text("Edit my data")
        Spacer(modifier = Modifier.height(8.dp))
        Text("Delete account")
        Spacer(modifier = Modifier.height(8.dp))
        Text("Logout")
    }
}