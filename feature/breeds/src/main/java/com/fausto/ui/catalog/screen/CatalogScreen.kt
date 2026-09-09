package com.fausto.ui.catalog.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.data.mapper.toUIModel
import com.fausto.designsystem.components.BreedCard
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.RegularDialog
import com.fausto.designsystem.components.RegularOutlinedTextField
import com.fausto.domain.model.SectionModel
import com.fausto.texts.R
import com.fausto.ui.catalog.viewmodel.viewstate.CatalogUIState

@Composable
internal fun CatalogScreen(
    modifier: Modifier = Modifier,
    uiState: CatalogUIState,
    onBreedClick: (breedId: String, referenceImageId: String) -> Unit,
    onErrorRetryAction: () -> Unit,
    onSearch: () -> Unit,
    updateUserInput: (String) -> Unit,
) {
    Column(
        modifier = modifier.padding(all = 8.dp)
    ) {
        RegularOutlinedTextField(
            modifier = Modifier.padding(start = 8.dp, end = 8.dp),
            onSearch = onSearch,
            userInput = uiState.searchInput,
            onValueChange = updateUserInput,
            label = { Text(stringResource(R.string.catalog_text_field_component_label)) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = stringResource(R.string.catalog_text_field_component_description),
                    modifier = Modifier
                )
            },
        )
        if (uiState.isLoading) LoadingState()
        else if (uiState.errorEvent != null) ErrorState(
            modifier = Modifier.fillMaxSize(),
            errorMessage = stringResource(uiState.errorEvent.errorMessageId),
            retryAction = onErrorRetryAction,
        )
        else if (uiState.catalog != null) SuccessState(
            modifier = Modifier.weight(1f),
            sectionModelList = uiState.catalog,
            onBreedClick = onBreedClick
        )
    }
}

@Composable
private fun LoadingState() {
    IndeterminateCircularIndicator()
}

@Composable
private fun ErrorState(
    modifier: Modifier = Modifier,
    errorMessage: String,
    retryAction: () -> Unit,
) {
    RegularDialog(
        modifier = modifier,
        confirmButtonAction = retryAction,
        icon = {
            Icon(
                painter = painterResource(com.fausto.designsystem.R.drawable.baseline_error_24),
                contentDescription = stringResource(R.string.error_content_description),
                tint = MaterialTheme.colorScheme.error
            )
        },
        title = stringResource(R.string.error_dialog_title),
        message = errorMessage,
        confirmButtonText = stringResource(R.string.try_again_button),
    )
}

@Composable
private fun SuccessState(
    modifier: Modifier = Modifier,
    sectionModelList: List<SectionModel>,
    onBreedClick: (breedId: String, referenceImageId: String) -> Unit,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
    ) {
        sectionModelList.forEach { currentSection ->
            item {
                BreedCard(
                    modifier = Modifier,
                    currentSection = currentSection.section,
                    breedsCollection = currentSection.breedsList.map { it.toUIModel() },
                    onItemClick = onBreedClick
                )
            }
        }
    }
}