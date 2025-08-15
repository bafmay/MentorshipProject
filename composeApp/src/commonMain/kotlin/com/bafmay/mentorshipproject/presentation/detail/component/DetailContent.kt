package com.bafmay.mentorshipproject.presentation.detail.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bafmay.mentorshipproject.Strings

@Composable
fun DetailContent(
    propertyName: String,
    rating: String,
    description: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = propertyName,
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF232323)
        )

        Text(
            text = Strings.SHOW_MAP,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF196EEE)
        )
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = "",
            tint = Color(0xFFDF9652)
        )
        Text(
            text = rating,
            fontSize = 12.sp,
            color = Color(0xFF606060)
        )
    }

    Text(
        modifier = Modifier.padding(vertical = 16.dp),
        text = description,
        fontSize = 14.sp
    )

    Text(
        text = Strings.READ_MORE,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF196EEE)
    )
}