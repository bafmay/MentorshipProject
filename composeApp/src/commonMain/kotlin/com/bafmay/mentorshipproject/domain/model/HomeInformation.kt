package com.bafmay.mentorshipproject.domain.model

data class HomeInformation(
    val popular : List<Reservation>,
    val recommended : List<Reservation>
)

data class Reservation(
    val id:String,
    val name: String,
    val rating: Double? = 0.0,
    val isFavorite: Boolean,
    val imageUrl: String,
    val offer:String? = ""
)
