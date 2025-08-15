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
import com.bafmay.mentorshipproject.component.RecommendedItem
import com.bafmay.mentorshipproject.component.TitleContainer

@Composable
fun RecommendedSection() {

    val scrollState = rememberScrollState()

    TitleContainer(
        title = "Recommended",
        innerPadding = 20.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(scrollState)
                .padding(start = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)

        ) {
            RecommendedItem()
            RecommendedItem()
            RecommendedItem()
        }

    }
}