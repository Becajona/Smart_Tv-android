package com.example.xoch.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import android.util.Log
import com.example.xoch.model.Movie
import com.example.xoch.model.MovieResponse
import com.example.xoch.network.MovieApi




class MovieViewModel : ViewModel() {

    private val _movies = MutableStateFlow<List<Movie>>(emptyList())
    val movies: StateFlow<List<Movie>> = _movies

    init {
        loadPopularMovies()
    }

    private fun loadPopularMovies() {
        viewModelScope.launch {
            try {
                val response = MovieApi.retrofitService.getPopularMovies()
                _movies.value = response.results
            } catch (e: Exception) {
                Log.e("MovieViewModel", "Error al obtener películas", e)
            }
        }
    }
}
