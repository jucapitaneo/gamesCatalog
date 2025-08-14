package com.example.gamescatalog.models

data class GameResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Game>
)

//Aqui esta a resposta da API que contém a contagem total de jogos