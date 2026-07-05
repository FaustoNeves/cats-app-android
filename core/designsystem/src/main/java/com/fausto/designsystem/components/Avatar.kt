package com.fausto.designsystem.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.fausto.designsystem.R

@Composable
fun ProfileAvatar(
    name: String,
    imageUrl: Any?,
    onEditClick: () -> Unit,
    modifier: Modifier = Modifier,
    avatarSize: Dp = 96.dp,
    editButtonSize: Dp = 24.dp,
    spacing: Dp = 16.dp,
    textStyle: TextStyle = MaterialTheme.typography.headlineSmall,
    placeholder: Painter? = painterResource(R.drawable.baseline_person_24),
    error: Painter? = null,
) {
    Column(
        modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            Box(
                modifier = Modifier.size(avatarSize)
            ) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = "$name profile picture",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop,
                    placeholder = placeholder,
                    error = error,
                    fallback = painterResource(R.drawable.baseline_person_24),
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(editButtonSize)
                        .clickable {
                            onEditClick()
                        }) {
                    FilledIconButton(
                        onClick = onEditClick,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Edit,
                            contentDescription = "Edit profile picture",
                            modifier = Modifier.size(editButtonSize * 0.6f)
                        )
                    }

                }
            }
        }
        Spacer(modifier = Modifier.height(spacing))
        Text(
            text = name, style = textStyle
        )
    }
}