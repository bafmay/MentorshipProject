package com.bafmay.mentorshipproject.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mentorshipproject.composeapp.generated.resources.Res
import mentorshipproject.composeapp.generated.resources.ic_splash_image
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun RecommendedItem(

) {
    Box(
        modifier = Modifier
            .width(175.dp)
            .clip(RoundedCornerShape(16.dp))
            .border(
                width = 1.dp,
                color = Color(0xFFF4F4F4),
                shape = RoundedCornerShape(16.dp)
            )
            .background(Color.White)
            .padding(4.dp)
    ) {
        Column(

        ) {
            Image(
                painter = painterResource(Res.drawable.ic_splash_image),
                modifier = Modifier.fillMaxWidth()
                    .height(96.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentDescription = "",
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = "Cusco", fontSize = 14.sp, color = Color(0xFF232323))
            Spacer(modifier = Modifier.height(3.dp))
            Text(text = "Hot deal", fontSize = 10.sp, color = Color(0xFF3A544F))
            Spacer(modifier = Modifier.height(3.dp))
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 96.dp - 12.dp, end = 10.dp)
                .wrapContentSize(Alignment.BottomEnd)
        ) {
            Text(
                text = "3D/4N",
                color = Color.White,
                fontSize = 10.sp,
                modifier = Modifier
                    .border(
                        width = 2.dp,
                        color = Color.White,
                        shape = RoundedCornerShape(9.dp)
                    )
                    .background(
                        color = Color(0xFF3A544F),
                        shape = RoundedCornerShape(9.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
@Preview
fun RecommendedItemPreview() {
    RecommendedItem()
}