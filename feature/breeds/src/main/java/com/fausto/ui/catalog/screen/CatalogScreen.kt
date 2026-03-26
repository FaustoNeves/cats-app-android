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
import com.fausto.ui.catalog.viewmodel.viewstate.CatalogViewState
import com.fausto.designsystem.components.BreedCard
import com.fausto.designsystem.components.ErrorDialog
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.RegularOutlinedTextField
import com.fausto.domain.model.SectionModel
import com.fausto.texts.R

@Composable
internal fun CatalogScreen(
    modifier: Modifier = Modifier, breedsViewState: CatalogViewState, onInitialState: () -> Unit,
    onBreedClick: (breedId: String, referenceImageId: String) -> Unit,
    onError: () -> Unit,
    onSearch: () -> Unit,
    userInput: String,
    updateUserInput: (String) -> Unit,
    snackbarHostState: SnackbarHostState,
    bottomNavigationBarPadding: PaddingValues
) {
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        RegularOutlinedTextField(
            modifier = Modifier.padding(start = 8.dp, end = 8.dp),
            onSearch = onSearch,
            userInput = userInput,
            updateUserInput = updateUserInput,
            label = { Text(stringResource(R.string.text_field_component_label)) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search, contentDescription = "", modifier = Modifier
                )
            },
        )

        when (breedsViewState) {
            is CatalogViewState.InitialState -> {
                onInitialState.invoke()
            }

            is CatalogViewState.Loading -> {
                LoadingState()
            }


            is CatalogViewState.Error -> {
                ErrorState(
                    modifier = Modifier.fillMaxSize(),
                    errorMessage = breedsViewState.errorMessage,
                    retryAction = onError,
                )
            }

            is CatalogViewState.Success -> {
                SuccessState(
                    modifier = Modifier.weight(1f),
                    bottomNavigationBarPadding = bottomNavigationBarPadding,
                    sectionModelList = breedsViewState.breedsList,
                    onBreedClick = onBreedClick
                )
            }

            is CatalogViewState.NoResultsFound -> {
                EmptyResultState(
                    breedsViewState, snackbarHostState, R.string.no_breeds_found
                )
            }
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
        modifier = modifier,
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
    state: CatalogViewState, snackbarHostState: SnackbarHostState,
    @StringRes
    message: Int
) {
    val noFoundMessage = stringResource(message)
    if (state is CatalogViewState.NoResultsFound) {
        LaunchedEffect(state) {
            snackbarHostState.showSnackbar(
                message = noFoundMessage,
                withDismissAction = true,
                duration = SnackbarDuration.Indefinite
            )
        }
    }
}