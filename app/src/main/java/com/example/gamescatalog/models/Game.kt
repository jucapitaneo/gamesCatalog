package com.example.gamescatalog.models

data class Game(
    val id: Int,
    val name: String,
    val released: String?,
    val background_image: String?,
    val rating: Double,
    val genres: List<Genre>?
)

data class Genre(
    val id: Int,
    val name: String
)