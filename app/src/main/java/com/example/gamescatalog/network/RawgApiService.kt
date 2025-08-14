package com.example.gamescatalog.network

import com.example.gamescatalog.models.GameResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RawgApiService {
    @GET("games")
    suspend fun getGames(
        @Query("key") apiKey: String,
        @Query("page_size") pageSize: Int = 12,
        @Query("ordering") ordering: String? = "-rating",
        @Query("search") search: String? = null
    ): GameResponse
}

// Esta interface define o serviço da API Rawg, aqui é onde declaramos os endpoints
// que queremos acessar. No caso, temos um endpoint para buscar jogos com parâmetros