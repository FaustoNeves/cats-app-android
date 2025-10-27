package com.fausto.designsystem.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.fausto.designsystem.R

@Composable
fun Image(
    modifier: Modifier = Modifier, imageUrl: String, contentDescription: String
) {
    AsyncImage(
        modifier = modifier,
        model = ImageRequest.Builder(LocalContext.current).data(imageUrl).crossfade(true).build(),
        error = painterResource(R.drawable.baseline_error_24),
        fallback = painterResource(R.drawable.baseline_error_24),
        contentDescription = contentDescription,
        contentScale = ContentScale.Crop,
    )
}