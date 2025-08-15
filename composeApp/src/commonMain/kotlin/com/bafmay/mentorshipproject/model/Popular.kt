package com.bafmay.mentorshipproject.model

data class Popular(
    val name: String = "",
    val rating: String = "",
    val imageUrl: String = "",
    val isLiked: Boolean = false
)

val dummyPopulars = listOf(
    Popular(
        name = "Novotel Cusco",
        rating = "4.5",
        imageUrl = "https://picsum.photos/200/300",
        isLiked = true
    ),
    Popular(
        name = "Novotel Cusco",
        rating = "4.5",
        imageUrl = "https://picsum.photos/200/300",
        isLiked = false
    ),
    Popular(
        name = "Novotel Cusco",
        rating = "4.5",
        imageUrl = "https://picsum.photos/200/300",
        isLiked = true
    ),
    Popular(
        name = "Novotel Cusco",
        rating = "4.5",
        imageUrl = "https://picsum.photos/200/300",
        isLiked = true
    )
)