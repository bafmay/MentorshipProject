package com.bafmay.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mentorshipproject.ui.generated.resources.Res
import mentorshipproject.ui.generated.resources.ic_heart
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun PopularItem(
    id:String,
    name: String,
    rating: String,
    image: DrawableResource,
    isLiked: Boolean = false,
    onPressed: () -> Unit = {}
) {

    Box(
        modifier = Modifier
            .size(width = 190.dp, height = 240.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable{ onPressed() }
    ) {

        Image(
            painter = painterResource(image),
            contentDescription = "",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomStart)
                .padding(12.dp),
            verticalAlignment = Alignment.Bottom
        ) {

            Column(modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .background(
                            color = Color(0xFF4D5652),
                            shape = RoundedCornerShape(60.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 4.dp)

                ) {
                    Text(
                        text = name,
                        color = Color.White,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.size(6.dp))

                Row(
                    modifier = Modifier
                        .background(
                            color = Color(0xFF4D5652),
                            shape = RoundedCornerShape(60.dp)
                        ).padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        modifier = Modifier.size(16.dp),
                        contentDescription = "Star",
                        tint = Color.Yellow
                    )

                    Text(
                        text = rating,
                        color = Color.White,
                        fontSize = 10.sp

                    )
                }
            }

            if (isLiked)
                Image(
                    modifier = Modifier.size(24.dp),
                    painter = painterResource(Res.drawable.ic_heart),
                    contentDescription = "",
                )

        }
    }
}

//@Composable
//@Preview
//fun PopularItemPreview() {
//    PopularItem(
//        id = "x",
//        name = "Novotel Cusco",
//        rating = "4.5",
//        image = Res.drawable.ic_splash_image,
//        isLiked = true
//    )
//}