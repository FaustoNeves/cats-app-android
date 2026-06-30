package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.fausto.authentication.ui.editaccount.screen.EditAccountScreen
import com.fausto.authentication.ui.editaccount.viewmodel.EditAccountViewModel

@Composable
fun EditAccountRoute(
    modifier: Modifier = Modifier, editAccountViewModel: EditAccountViewModel
) {
//    val editAccountUIState by editAccountViewModel.editAccountUIState.collectAsStateWithLifecycle()
    EditAccountScreen()
}