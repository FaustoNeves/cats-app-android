package com.fausto.designsystem.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.util.lerp
import coil3.compose.AsyncImage
import kotlin.math.absoluteValue

@Composable
fun GalleryHorizontalPager(
    modifier: Modifier = Modifier,
    pagerState: PagerState, breedImages: List<String>
) {
    HorizontalPager(modifier = modifier, state = pagerState) { page ->
        Card(
            modifier = Modifier
                .graphicsLayer {
                    val pageOffset =
                        ((pagerState.currentPage - page) + pagerState.currentPageOffsetFraction).absoluteValue
                    alpha = lerp(
                        start = 0.5f, stop = 1f, fraction = 1f - pageOffset.coerceIn(0f, 1f)
                    )
                },
        ) {
            Box(contentAlignment = Alignment.Center) {
                Image(
                    modifier = modifier,
                    imageUrl = breedImages[page],
                    contentDescription = contentDescription,

                    )
                AsyncImage(
                    modifier = modifier, model = breedImages[page],
                    contentDescription = contentDescription,
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}

private const val contentDescription = "cat image"