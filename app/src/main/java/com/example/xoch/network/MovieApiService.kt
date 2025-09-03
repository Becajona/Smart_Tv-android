package com.example.xoch.network


import retrofit2.http.GET
import com.example.xoch.model.MovieResponse

interface MovieApiService {
    @GET("movie/popular?language=es-MX&page=1&api_key=81c013b4a78d7bd05b6bd3fbb8c7c871")
    suspend fun getPopularMovies(): MovieResponse
}
