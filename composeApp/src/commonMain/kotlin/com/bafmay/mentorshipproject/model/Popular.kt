package com.bafmay.mentorshipproject.model

data class Popular(
    val id: String = "",
    val name: String = "",
    val rating: String = "",
    val imageUrl: String = "",
    val isLiked: Boolean = false
)

val dummyPopulars = listOf(
    Popular(
        id = "id1",
        name = "Novotel Cusco",
        rating = "4.5",
        imageUrl = "https://picsum.photos/200/300",
        isLiked = true
    ),
    Popular(
        id = "id2",
        name = "Novotel Cusco",
        rating = "4.5",
        imageUrl = "https://picsum.photos/200/300",
        isLiked = false
    ),
    Popular(
        id = "id3",
        name = "Novotel Cusco",
        rating = "4.5",
        imageUrl = "https://picsum.photos/200/300",
        isLiked = true
    ),
    Popular(
        id = "id4",
        name = "Novotel Cusco",
        rating = "4.5",
        imageUrl = "https://picsum.photos/200/300",
        isLiked = true
    )
)