package com.bafmay.mentorshipproject.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Settings
import com.bafmay.mentorshipproject.domain.model.HomeInformation
import com.bafmay.mentorshipproject.domain.model.Reservation
import com.bafmay.mentorshipproject.presentation.detail.FacilityItem

val facilitiesDummyList = listOf(
    FacilityItem(name = "1 Heater", image = Icons.Default.Home),
    FacilityItem(name = "Dinner", image = Icons.Default.Favorite),
    FacilityItem(name = "1 Tub", image = Icons.Default.Settings),
    FacilityItem(name = "Pool", image = Icons.Default.Person),
    FacilityItem(name = "Kitchen", image = Icons.Default.Phone),
    FacilityItem(name = "Bed", image = Icons.Default.Info),
)

val homeDummyInformation = HomeInformation(
    popular = listOf(
        Reservation(
            id = "1",
            name = "Novotel Cusco",
            rating = 4.1,
            isFavorite = true,
            imageUrl = "",
        ),
        Reservation(
            id = "2",
            name = "Casa del Sol",
            rating = 4.5,
            isFavorite = false,
            imageUrl = "",
        ),
        Reservation(
            id = "1",
            name = "Novotel Cusco",
            rating = 4.1,
            isFavorite = true,
            imageUrl = "",
        ),
        Reservation(
            id = "1",
            name = "Novotel Cusco",
            rating = 4.1,
            isFavorite = true,
            imageUrl = "",
            offer = "4D/5N"
        )
    ),
    recommended = listOf(
        Reservation(
            id = "2",
            name = "Explore Cusco",
            rating = 0.0,
            isFavorite = true,
            imageUrl = "",
            offer = "4D/5N"
        )
    )
)