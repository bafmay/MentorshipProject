package com.bafmay.mentorshipproject.presentation.home.component

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bafmay.ui.TitleContainer
import com.bafmay.mentorshipproject.model.Popular
import com.bafmay.ui.PopularItem
import mentorshipproject.composeapp.generated.resources.Res
import mentorshipproject.composeapp.generated.resources.ic_heart
import mentorshipproject.composeapp.generated.resources.ic_splash_image

@Composable
fun PopularSection(
    items : List<Popular>,
    onItemPressed: (String) -> Unit = {}
) {
    val scrollState = rememberScrollState()

    TitleContainer(
        title = "Popular",
        textAction = "Ver todo",
        innerPadding = 20.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(scrollState)
                .padding(start = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp)

        ) {
            items.forEach { item ->
                PopularItem(
                    id = item.id,
                    name = item.name,
                    rating = item.rating,
                    image = Res.drawable.ic_splash_image,
                    isLiked = item.isLiked,
                    favoriteIcon = Res.drawable.ic_heart,
                    onPressed = { onItemPressed(item.id) }
                )
            }
        }
    }

}