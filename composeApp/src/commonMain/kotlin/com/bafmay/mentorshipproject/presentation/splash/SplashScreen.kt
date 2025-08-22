package com.bafmay.mentorshipproject.presentation.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.bafmay.mentorshipproject.presentation.home.HomeScreen
import kotlinx.coroutines.delay
import mentorshipproject.composeapp.generated.resources.Res
import mentorshipproject.composeapp.generated.resources.ic_splash_image
import org.jetbrains.compose.resources.painterResource

class SplashScreen: Screen{
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        SplashView{
            navigator.push(HomeScreen())
        }
    }

}
@Composable
fun SplashView(onSplashFinished: () -> Unit) {
    val alpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        alpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1000)
        )
        delay(1500)
        onSplashFinished()
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(Res.drawable.ic_splash_image),
            contentDescription = "Fondo del Splash",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Text(
            text = "PERU",
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 16.dp),
            fontWeight = FontWeight.Normal,
            color = Color.White,
            fontSize = 110.sp
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .navigationBarsPadding()
                .fillMaxWidth()
                .padding(bottom = 8.dp, start = 8.dp)
        ) {
            Text(
                text = "Plan your",
                fontWeight = FontWeight.Normal,
                color = Color.White,
                fontSize = 24.sp
            )
            Text(
                text = "Luxurious\nVacation",
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                lineHeight = 45.sp,
                fontSize = 40.sp
            )
        }
    }
}
