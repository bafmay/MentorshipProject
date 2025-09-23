package com.bafmay.mentorshipproject.presentation.home.options.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bafmay.mentorshipproject.domain.home.HomeRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val homeRepository: HomeRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState

    fun getInformation() {

        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            delay(1000)
            homeRepository.getHomeInformation()
            _uiState.value = HomeUiState.Success(
                HomeInformationModel(
                    popular = emptyList(),
                    recommended = emptyList()
                )
            )
        }


    }
}