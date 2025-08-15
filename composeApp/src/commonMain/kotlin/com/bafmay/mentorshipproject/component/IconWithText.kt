package com.bafmay.mentorshipproject.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun IconWithText(
    label: String,
    icon: ImageVector
) {
    Box(
        modifier = Modifier
            .background(
                color = Color(0xFFEDF1FA),
                shape = RoundedCornerShape(16.dp)
            ).padding(horizontal = 12.dp, vertical = 8.dp),

        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.wrapContentSize()
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color(0xFFB8B8B8),
                modifier = Modifier.size(32.dp)
            )
            Text(
                text = label,
                fontSize = 10.sp,
                textAlign = TextAlign.Center,
                color = Color(0xFFB8B8B8),
                modifier = Modifier.padding(top = 4.dp),
            )
        }
    }
}
