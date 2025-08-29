package com.bafmay.mentorshipproject.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Settings
import com.bafmay.mentorshipproject.presentation.detail.FacilityItem

val facilitiesDummyList = listOf(
    FacilityItem(name = "1 Heater", image = Icons.Default.Home),
    FacilityItem(name = "Dinner", image = Icons.Default.Favorite),
    FacilityItem(name = "1 Tub", image = Icons.Default.Settings),
    FacilityItem(name = "Pool", image = Icons.Default.Person),
    FacilityItem(name = "Kitchen", image = Icons.Default.Phone),
    FacilityItem(name = "Bed", image = Icons.Default.Info),
)