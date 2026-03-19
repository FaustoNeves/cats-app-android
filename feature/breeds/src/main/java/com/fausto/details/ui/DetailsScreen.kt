package com.fausto.details.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.designsystem.components.DetailsBreedCard
import com.fausto.designsystem.components.DetailsScreenTab
import com.fausto.designsystem.components.ErrorDialog
import com.fausto.designsystem.components.GalleryHorizontalPager
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.details.data.mapper.toUIModel
import com.fausto.details.domain.model.BreedImageModel
import com.fausto.details.domain.model.BreedModel
import com.fausto.details.ui.viewmodel.viewstate.BreedDetailViewState
import com.fausto.texts.R

@Composable
internal fun DetailsScreen(
    modifier: Modifier = Modifier,
    breedDetailViewState: BreedDetailViewState,
    getBreedDetail: () -> Unit,
    backButtonAction: () -> Unit,
    bottomNavigationBarPadding: PaddingValues,
) {
    Column(
        modifier = modifier.padding(start = 8.dp, end = 8.dp)
    ) {
        IconButton(onClick = {
            backButtonAction.invoke()
        }) {
            Icon(
                imageVector = Icons.AutoMirrored.Default.ArrowBack,
                contentDescription = iconBackButtonContentDescription
            )
        }

        when (breedDetailViewState) {
            is BreedDetailViewState.InitialState -> {
                getBreedDetail.invoke()
            }

            is BreedDetailViewState.Loading -> {
                LoadingState()
            }

            is BreedDetailViewState.Error -> {
                ErrorState(
                    modifier = modifier.fillMaxSize(),
                    errorMessage = breedDetailViewState.errorMessage,
                    backButtonAction = backButtonAction,
                    retryAction = getBreedDetail,
                )
            }

            is BreedDetailViewState.Success -> {
                SuccessState(
                    modifier = modifier,
                    breedModel = breedDetailViewState.breed,
                    breedImages = breedDetailViewState.breedImages,
                    bottomNavigationBarPadding = bottomNavigationBarPadding,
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
    bottomNavigationBarPadding: PaddingValues
) {
    Column(modifier = modifier) {
        val tabsList = listOf(
            stringResource(R.string.info_tab_title),
            stringResource(R.string.gallery_tab_title)
        )
        var selectedTabIndex by remember { mutableIntStateOf(value = 0) }
        DetailsScreenTab(
            modifier = modifier,
            tabsList = tabsList,
            selectedTabIndex = selectedTabIndex,
            onTabSelected = { tabIndexSelected ->
                selectedTabIndex = tabIndexSelected
            })
        Spacer(modifier = Modifier.height(8.dp))
        when (selectedTabIndex) {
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

const val iconBackButtonContentDescription = "back button"