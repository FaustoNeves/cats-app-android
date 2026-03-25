package com.fausto.authentication.ui.register.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun RegisterScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(12.dp)
    ) {
        Text("Register Screen")
        Spacer(modifier = Modifier.height(18.dp))
        Text("email")
        TextField(
            value = "",
            onValueChange = {

            }
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text("password")
        TextField(
            value = "",
            onValueChange = {

            }
        )
        Spacer(modifier = Modifier.height(18.dp))
        Button(onClick = {

        }, content = {
            Text("Register")
        })
    }
}