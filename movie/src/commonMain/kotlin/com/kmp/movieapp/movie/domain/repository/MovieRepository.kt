package com.kmp.movieapp.movie.domain.repository

import com.kmp.movieapp.movie.domain.model.Movie
import kotlinx.coroutines.flow.Flow

interface MovieRepository {

    fun getPopularMovies(page: Int = 1): Flow<List<Movie>>

    fun getMovieForId(movieId: Int): Flow<Movie?>

    fun getDiscoveredMovies(page: Int): Flow<List<Movie>>
}