package com.fausto.authentication.ui.editaccount.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.editaccount.viewmodel.viewstate.EditAccountUIState
import com.fausto.designsystem.components.IconBackButton
import com.fausto.designsystem.components.SectionCard
import com.fausto.texts.R

@Composable
fun EditAccountScreen(
    modifier: Modifier = Modifier,
    uiState: EditAccountUIState,
    onBackButtonAction: () -> Unit,
    onChangeEmailAction: (String) -> Unit,
    onChangePasswordAction: () -> Unit,
) {
    Column(modifier = modifier.padding(8.dp)) {
        IconBackButton(backButtonAction = onBackButtonAction)
        Text(stringResource(R.string.edit_account_title))
        Spacer(modifier.height(24.dp))
        SectionCard(
            onClick = { onChangeEmailAction(uiState.currentEmail) },
            primaryIcon = Icons.Default.Email,
            primaryIconContentDescription = stringResource(R.string.edit_account_email_icon),
            secondaryIcon = Icons.Default.ChevronRight,
            secondaryIconContentDescription = stringResource(R.string.edit_forward_navigation_account_icon),
            description = stringResource(R.string.edit_email_section_description)
        )
        Spacer(modifier.height(12.dp))
        SectionCard(
            onClick = onChangePasswordAction,
            primaryIcon = Icons.Default.Lock,
            primaryIconContentDescription = stringResource(R.string.edit_account_password_icon),
            secondaryIcon = Icons.Default.ChevronRight,
            secondaryIconContentDescription = stringResource(R.string.edit_forward_navigation_account_icon),
            description = stringResource(R.string.edit_password_section_description)
        )
    }
}