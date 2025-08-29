package com.bafmay.mentorshipproject.presentation.detail

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bafmay.mentorshipproject.data.facilitiesDummyList
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mentorshipproject.composeapp.generated.resources.Res
import mentorshipproject.composeapp.generated.resources.tmp_img
import org.jetbrains.compose.resources.DrawableResource

class DetailViewModel : ViewModel() {
    //    private val _state = MutableStateFlow(DetailState())
//    val state = _state.asStateFlow()
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState

    fun loadDetail(itemId: String) {

        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            delay(1000)
            _uiState.value = DetailUiState.Success(
                DetailData(
                    name = "Hotel Luxury",
                    description = "Located 33 feet from the Machupicchu train station, Casa del Sol Machupicchu offers free Wi-Fi and free shuttle services from Machupicchu Train Station. The museum area is 1640 feet away. The rooms in ...",
                    rating = "4.5 (355 Reviews)",
                    bannerImage = Res.drawable.tmp_img,
                    imageUrl = "https://example.com/hotel.jpg",
                    price = 120.0,
                    facilities = facilitiesDummyList,
                    isLoading = false
                )
            )
        }
    }


}

sealed class DetailUiState {
    object Loading : DetailUiState()
    data class Success(val data: DetailData) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}

data class DetailData(
    val name: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val rating: String = "",
    val bannerImage: DrawableResource? = null,
    val price: Double? = null,
    val facilities: List<FacilityItem> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

data class FacilityItem(
    val name: String = "",
    val image: ImageVector? = null,
)