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
import com.bafmay.mentorshipproject.component.PopularItem
import com.bafmay.mentorshipproject.component.TitleContainer
import com.bafmay.mentorshipproject.model.Popular
import mentorshipproject.composeapp.generated.resources.Res
import mentorshipproject.composeapp.generated.resources.ic_splash_image

@Composable
fun PopularSection(
    items : List<Popular>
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
                    name = item.name,
                    rating = item.rating,
                    image = Res.drawable.ic_splash_image,
                    isLiked = item.isLiked
                )
            }
        }
    }

}