package com.bafmay.mentorshipproject.presentation.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.bafmay.mentorshipproject.Strings
import com.bafmay.mentorshipproject.component.TitleContainer
import com.bafmay.mentorshipproject.presentation.detail.component.BottomFooter
import com.bafmay.mentorshipproject.presentation.detail.component.DetailContent
import com.bafmay.mentorshipproject.presentation.detail.component.IconTextGrid
import mentorshipproject.composeapp.generated.resources.Res
import mentorshipproject.composeapp.generated.resources.tmp_img
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun DetailScreen(
    onBackClick: () -> Unit,
    onBookNowClick: () -> Unit
) {

    val sampleItems = listOf(
        Icons.Default.Home to "1 Heater",
        Icons.Default.Favorite to "Dinner",
        Icons.Default.Settings to "1 Tub",
        Icons.Default.Person to "Pool",
        Icons.Default.Phone to "Kitchen",
        Icons.Default.Info to "Bed",

        )

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier.fillMaxSize()
            .padding(WindowInsets.safeDrawing.asPaddingValues())
    ) {
        Box(
            modifier = Modifier.fillMaxWidth().weight(2f)
        ) {
            Image(
                painter = painterResource(Res.drawable.tmp_img),
                contentDescription = "Background Image",
                modifier = Modifier
                    .fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .padding(16.dp)
                    .size(36.dp)
                    .background(Color(0xFFB8B8B8), shape = RoundedCornerShape(8.dp))
                    .align(Alignment.TopStart)
            ) {
                Icon(
                    imageVector = Icons.Default.ChevronLeft,
                    contentDescription = "",
                    tint = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Column(
            modifier = Modifier.fillMaxWidth()
                .weight(3f)
                .padding(horizontal = 20.dp)
                .verticalScroll(scrollState)
        ) {
            DetailContent(
                propertyName = "Casa del Sol",
                rating = "4.5 (355 Reviews)",
                description = "Located 33 feet from the Machupicchu train station, Casa del Sol Machupicchu offers free Wi-Fi and free shuttle services from Machupicchu Train Station. The museum area is 1640 feet away. The rooms in ...",
            )

            Spacer(modifier = Modifier.height(16.dp))

            TitleContainer(
                title = "Facilities"
            ) {
                IconTextGrid(items = sampleItems)
            }
        }

        BottomFooter(
            buttonText = Strings.BOOK_NOW,
            priceLabel = Strings.PRICE,
            priceValue = "$199"
        ) {

        }
    }
}

@Composable
@Preview
fun DetailScreenPreview() {
    DetailScreen(onBackClick = {}, onBookNowClick = {})
}