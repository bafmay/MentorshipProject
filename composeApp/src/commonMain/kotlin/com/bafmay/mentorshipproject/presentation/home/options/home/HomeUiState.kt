package com.bafmay.mentorshipproject.presentation.home.options.home

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val data: HomeInformationModel) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}

data class HomeInformationModel(
    val popular: List<ReservationModel>,
    val recommended: List<ReservationModel>
)

data class ReservationModel(
    val id: String,
    val name: String,
    val rating: Double? = 0.0,
    val isFavorite: Boolean,
    val imageUrl: String,
    val offer: String? = ""
)
