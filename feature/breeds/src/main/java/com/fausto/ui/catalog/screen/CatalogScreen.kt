package com.fausto.ui.catalog.screen

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.data.mapper.toUIModel
import com.fausto.designsystem.components.BreedCard
import com.fausto.designsystem.components.ErrorDialog
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.RegularOutlinedTextField
import com.fausto.domain.model.SectionModel
import com.fausto.texts.R
import com.fausto.ui.catalog.viewmodel.viewstate.CatalogUIState

@Composable
internal fun CatalogScreen(
    modifier: Modifier = Modifier,
    uiState: CatalogUIState,
    onBreedClick: (breedId: String, referenceImageId: String) -> Unit,
    onError: () -> Unit,
    onSearch: () -> Unit,
    updateUserInput: (String) -> Unit,
    snackbarHostState: SnackbarHostState,
    bottomNavigationBarPadding: PaddingValues,
    notifyEmptyResults: () -> Unit,
) {
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        RegularOutlinedTextField(
            modifier = Modifier.padding(start = 8.dp, end = 8.dp),
            onSearch = onSearch,
            userInput = uiState.searchInput,
            onValueChange = updateUserInput,
            label = { Text(stringResource(R.string.text_field_component_label)) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search, contentDescription = "", modifier = Modifier
                )
            },
        )

        if (uiState.isLoading) LoadingState()
        else if (uiState.errorEvent != null) {
            ErrorState(
                modifier = Modifier.fillMaxSize(),
                errorMessage = uiState.errorEvent.message,
                retryAction = onError,
            )
        } else if (uiState.catalog != null) {
            SuccessState(
                modifier = Modifier.weight(1f),
                bottomNavigationBarPadding = bottomNavigationBarPadding,
                sectionModelList = uiState.catalog,
                onBreedClick = onBreedClick
            )
        } else if (uiState.noResultsEventId != null) {
            EmptyResultState(
                uiState, snackbarHostState, R.string.no_breeds_found, notifyEmptyResults
            )
        }
    }
}

@Composable
private fun LoadingState(modifier: Modifier = Modifier) {
    IndeterminateCircularIndicator(modifier = modifier)
}

@Composable
private fun ErrorState(
    modifier: Modifier = Modifier,
    errorMessage: String,
    retryAction: () -> Unit,
) {
    ErrorDialog(
        modifier = modifier.padding(top = 12.dp, bottom = 12.dp),
        confirmButtonAction = retryAction,
        errorMessage = errorMessage,
    )
}

@Composable
private fun SuccessState(
    modifier: Modifier = Modifier,
    sectionModelList: List<SectionModel>,
    onBreedClick: (breedId: String, referenceImageId: String) -> Unit,
    bottomNavigationBarPadding: PaddingValues,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = bottomNavigationBarPadding,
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

@Composable
private fun EmptyResultState(
    state: CatalogUIState,
    snackbarHostState: SnackbarHostState,
    @StringRes message: Int,
    notifyEmptyResults: () -> Unit,
) {
    val noFoundMessage = stringResource(message)
    LaunchedEffect(state.noResultsEventId) {
        state.noResultsEventId.let {
            snackbarHostState.showSnackbar(
                message = noFoundMessage,
                withDismissAction = true,
                duration = SnackbarDuration.Indefinite
            )
            notifyEmptyResults()
        }
    }
}