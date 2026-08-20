package com.fausto.designsystem.components

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fausto.designsystem.model.UIBreedDetailModel
import com.fausto.designsystem.model.UIBreedsModel
import com.fausto.designsystem.model.UIWeightModel
import com.fausto.designsystem.theme.CatsAppTheme
import com.fausto.texts.R

/**
 * @param currentSection the first letter of the breed's name, used to group breeds alphabetically, example;
 * the following breeds have currentSection "A": "Abyssinian", "American Shorthair".
 * @param breedsCollection list of breeds to be displayed in the card.
 * @param onItemClick callback to navigate to the breed details screen, passing queryBreedId and referenceImageId.
 * */

@Composable
fun BreedCard(
    modifier: Modifier = Modifier,
    currentSection: String,
    breedsCollection: List<UIBreedsModel>,
    onItemClick: (queryBreedId: String, referenceImageId: String) -> Unit,
) {
    ElevatedCard(
        modifier = Modifier.padding(top = 8.dp, start = 8.dp, end = 8.dp, bottom = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
    ) {
        Text(
            modifier = Modifier.padding(all = 8.dp), text = currentSection
        )
        HorizontalDivider(modifier = Modifier.padding(bottom = 2.dp), thickness = 2.dp)
        breedsCollection.forEach {
            Text(
                modifier = modifier
                    .padding(all = 8.dp)
                    .clickable {
                        onItemClick(it.queryBreedId, it.referenceImageId)
                    }, text = it.name
            )
        }
    }
}

@Preview(name = "light mode")
@Preview(name = "dark mode", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun BreedCardPreview() {
    CatsAppTheme {
        BreedCard(
            currentSection = "A",
            breedsCollection = listOf(
                UIBreedsModel(
                    section = "A", queryBreedId = "", referenceImageId = "", "Abyssinian"
                ), UIBreedsModel(
                    section = "A", queryBreedId = "", referenceImageId = "", "Aegean"
                ), UIBreedsModel(
                    section = "A", queryBreedId = "", referenceImageId = "", "American Bobtail"
                )
            ),
            onItemClick = { _, _ -> },
        )
    }
}

/**
 * Private text only used in DetailsBreedCard composable
 * */
@Composable
private fun BreedInfoText(
    modifier: Modifier = Modifier, text: String, fontSize: TextUnit = TextUnit.Unspecified
) {
    Text(
        modifier = modifier.padding(horizontal = 6.dp), fontSize = fontSize, text = text
    )
}

/**
 * @param imageUrl image's url address
 * @param contentDescription accessibility text describing what the image represents
 * @param breedDetailModel this is where we have all details to be displayed: breed's name,
 * origin, lifespan, weight, temperament and description
 * */
@Composable
fun DetailsBreedCard(
    modifier: Modifier = Modifier,
    imageUrl: String,
    contentDescription: String,
    uiBreedDetailModel: UIBreedDetailModel
) {
    Column {
        Box(
            modifier = Modifier
                .padding(top = 8.dp, start = 8.dp, end = 8.dp)
                .size(240.dp)
                .clip(shape = CircleShape)
                .align(Alignment.CenterHorizontally),
        ) {
            Image(
                modifier = modifier.fillMaxSize(),
                imageUrl = imageUrl,
                contentDescription = contentDescription
            )
        }
        ElevatedCard(
            modifier = Modifier.padding(top = 8.dp, start = 8.dp, end = 8.dp, bottom = 8.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 24.dp),
        ) {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                BreedInfoText(text = uiBreedDetailModel.name, fontSize = 30.sp)
                BreedInfoText(
                    text = stringResource(
                        id = R.string.origin, uiBreedDetailModel.origin
                    )
                )
                BreedInfoText(
                    text = stringResource(
                        id = R.string.lifespan, uiBreedDetailModel.lifeSpan
                    )
                )
                BreedInfoText(text = stringResource(id = R.string.weight))
                uiBreedDetailModel.weight?.let {
                    BreedInfoText(
                        text = stringResource(
                            id = R.string.weight_metric, uiBreedDetailModel.weight.metric
                        )
                    )
                    BreedInfoText(
                        text = stringResource(
                            id = R.string.weight_imperial, uiBreedDetailModel.weight.imperial
                        )
                    )
                }
                BreedInfoText(
                    text = stringResource(
                        R.string.temperament, uiBreedDetailModel.temperament
                    )
                )
                BreedInfoText(
                    text = stringResource(
                        R.string.description, uiBreedDetailModel.description
                    )
                )
            }
        }
    }
}

@Preview(name = "light mode")
@Preview(name = "dark mode", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun DetailsBreedCardPreview() {
    CatsAppTheme {
        DetailsBreedCard(
            modifier = Modifier.padding(12.dp),
            imageUrl = "https://cdn2.thecatapi.com/images/0XYvRd7oD.jpg",
            contentDescription = "description",
            uiBreedDetailModel = UIBreedDetailModel(
                weight = UIWeightModel(
                    imperial = "7  -  10", metric = "3 - 5"
                ),
                id = "abys",
                name = "Abyssinian",
                temperament = "Active, Energetic, Independent, Intelligent, Gentle",
                origin = "Egypt",
                description = "The Abyssinian is easy to care for, and a joy to have in your home. They’re affectionate cats and love both people and other animals.",
                lifeSpan = "14 - 15"
            )
        )
    }
}

@Composable
fun SectionCard(
    onClick: () -> Unit,
    primaryIcon: ImageVector,
    primaryIconContentDescription: String,
    secondaryIcon: ImageVector,
    secondaryIconContentDescription: String,
    description: String,
    contentColor: Color? = null,
) {
    OutlinedCard(onClick = { onClick() }) {
        Row(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.Start
            ) {
                Icon(
                    modifier = Modifier.padding(4.dp),
                    imageVector = primaryIcon,
                    contentDescription = primaryIconContentDescription,
                    tint = contentColor ?: LocalContentColor.current
                )
                Text(
                    modifier = Modifier.padding(4.dp),
                    text = description,
                    color = contentColor ?: LocalContentColor.current
                )
            }
            Row(
                modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.End
            ) {
                Icon(
                    modifier = Modifier.padding(4.dp),
                    imageVector = secondaryIcon,
                    contentDescription = secondaryIconContentDescription,
                    tint = contentColor ?: LocalContentColor.current
                )
            }
        }
    }
}

@Preview(name = "light mode")
@Preview(name = "dark mode", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun SectionCardPreview() {
    CatsAppTheme {
        SectionCard(
            onClick = {},
            primaryIcon = Icons.Default.Android,
            primaryIconContentDescription = "primaryIconContentDescription",
            secondaryIcon = Icons.Default.PhoneAndroid,
            secondaryIconContentDescription = "secondaryIconContentDescription",
            description = "description"
        )
    }
}
