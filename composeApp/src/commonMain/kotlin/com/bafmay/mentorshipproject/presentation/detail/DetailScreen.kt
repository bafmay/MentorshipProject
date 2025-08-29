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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.bafmay.mentorshipproject.Strings
import com.bafmay.ui.TitleContainer
import com.bafmay.mentorshipproject.data.facilitiesDummyList
import com.bafmay.mentorshipproject.presentation.detail.component.BottomFooter
import com.bafmay.mentorshipproject.presentation.detail.component.DetailContent
import com.bafmay.mentorshipproject.presentation.detail.component.IconTextGrid
import mentorshipproject.composeapp.generated.resources.Res
import mentorshipproject.composeapp.generated.resources.tmp_img
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

class DetailScreen : Screen {

    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val viewModel: DetailViewModel = koinViewModel()
        val state by viewModel.uiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.loadDetail("itemId")
        }

        DetailView(state = state, onBackClick = {
            navigator.pop()
        }, onBookNowClick = {})
    }
}

@Composable
fun DetailView(
    state: DetailUiState,
    onBackClick: () -> Unit,
    onBookNowClick: () -> Unit
) {
    when (val result = state) {
        is DetailUiState.Loading -> LoadingContent()
        is DetailUiState.Success -> {

            FlatDetail(result.data, onBackClick, onBookNowClick)
        }

        else -> Unit
    }
}

@Composable
fun FlatDetail(
    state: DetailData,
    onBackClick: () -> Unit,
    onBookNowClick: () -> Unit
) {
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(WindowInsets.safeDrawing.asPaddingValues())
    ) {


        Column(
            modifier = Modifier.fillMaxSize()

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
                    propertyName = state.name,
                    rating = state.rating,
                    description = state.description,
                )

                Spacer(modifier = Modifier.height(16.dp))

                TitleContainer(
                    title = "Facilities"
                ) {
                    IconTextGrid(items = facilitiesDummyList)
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

}

@Composable
fun LoadingContent() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = Color.White)
    }

}

@Composable
@Preview
fun DetailScreenPreview() {
    val fakeState = DetailUiState.Success(
        DetailData(
            name = "Hotel Luxury",
            description = "Preview description of the hotel...",
            rating = "4.5 (355 Reviews)",
            bannerImage = Res.drawable.tmp_img,
            imageUrl = "https://example.com/hotel.jpg",
            price = 120.0,
            facilities = facilitiesDummyList,
            isLoading = true,
            error = null
        )
    )

    DetailView(state = fakeState, onBackClick = {}, onBookNowClick = {})
}