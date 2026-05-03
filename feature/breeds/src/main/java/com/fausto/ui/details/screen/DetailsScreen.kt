package com.fausto.ui.details.screen

import androidx.activity.compose.BackHandler
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.data.mapper.toUIModel
import com.fausto.designsystem.components.DetailsBreedCard
import com.fausto.designsystem.components.DetailsScreenTab
import com.fausto.designsystem.components.ErrorDialog
import com.fausto.designsystem.components.GalleryHorizontalPager
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.domain.model.BreedImageModel
import com.fausto.domain.model.BreedModel
import com.fausto.texts.R
import com.fausto.ui.details.viewmodel.viewstate.DetailsUIState

@Composable
internal fun DetailsScreen(
    modifier: Modifier = Modifier,
    uiState: DetailsUIState,
    onErrorRetryAction: () -> Unit,
    backButtonAction: () -> Unit,
) {
    Column(
        modifier = modifier.padding(start = 8.dp, end = 8.dp)
    ) {
        if (uiState.isLoading) LoadingState()
        else if (uiState.errorEvent != null) ErrorState(
            modifier = modifier.fillMaxSize(),
            errorMessage = uiState.errorEvent.message,
            backButtonAction = backButtonAction,
            retryAction = onErrorRetryAction,
        )
        else if (uiState.details != null) SuccessState(
            modifier = modifier,
            breedModel = uiState.details.breedModel,
            breedImages = uiState.details.breedImageModel,
            backButtonAction = backButtonAction,
        )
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
    backButtonAction: () -> Unit,
    retryAction: () -> Unit,
) {
    ErrorDialog(
        modifier = modifier,
        confirmButtonAction = retryAction,
        dismissButtonAction = backButtonAction,
        errorMessage = errorMessage,
    )
}

@Composable
private fun SuccessState(
    modifier: Modifier = Modifier,
    breedModel: BreedModel,
    breedImages: List<BreedImageModel>,
    backButtonAction: () -> Unit,
) {
    val selectedTabIndex = rememberSaveable { mutableIntStateOf(value = 0) }
    BackHandler {
        manageBackAction(selectedTabIndex, backButtonAction)
    }
    IconButton(onClick = {
        manageBackAction(selectedTabIndex, backButtonAction)
    }) {
        Icon(
            imageVector = Icons.AutoMirrored.Default.ArrowBack,
            contentDescription = stringResource(R.string.back_button_content_description)
        )
    }
    Column(modifier = modifier) {
        val tabsList = listOf(
            stringResource(R.string.info_tab_title), stringResource(R.string.gallery_tab_title)
        )
        DetailsScreenTab(
            modifier = modifier,
            tabsList = tabsList,
            selectedTabIndex = selectedTabIndex.intValue,
            onTabSelected = { tabIndexSelected ->
                selectedTabIndex.intValue = tabIndexSelected
            })
        Spacer(modifier = Modifier.height(8.dp))
        when (selectedTabIndex.intValue) {
            0 -> DisplayDetails(
                modifier = modifier, breedModel = breedModel
            )

            1 -> DisplayGallery(
                modifier = modifier, breedImages = breedImages
            )
        }
    }
}

@Composable
private fun DisplayDetails(modifier: Modifier = Modifier, breedModel: BreedModel) {
    DetailsBreedCard(
        modifier = modifier,
        breedModel.url,
        contentDescription = breedModel.breedDetails.name,
        uiBreedDetailModel = breedModel.breedDetails.toUIModel()
    )
}

@Composable
private fun DisplayGallery(modifier: Modifier = Modifier, breedImages: List<BreedImageModel>) {
    val pagerState = rememberPagerState(pageCount = {
        breedImages.size
    })
    GalleryHorizontalPager(modifier = modifier, pagerState, breedImages.map {
        it.url
    })
}

private fun manageBackAction(selectedTabIndex: MutableState<Int>, backAction: () -> Unit) {
    if (selectedTabIndex.value == 1) {
        selectedTabIndex.value = 0
    } else {
        backAction()
    }
}