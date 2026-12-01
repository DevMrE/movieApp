package com.kmp.movieapp.content_detail.data.repository.api

import com.kmp.movieapp.content_detail.domain.mapper.toContentDetail
import com.kmp.movieapp.content_detail.domain.model.ContentDetail
import com.kmp.movieapp.content_detail.domain.repository.ContentDetailRepository
import com.kmp.movieapp.genre.domain.repository.GenreRepository
import com.kmp.movieapp.movie.domain.repository.MovieRepository
import com.kmp.movieapp.series.domain.repository.SeriesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

internal class ContentDetailRepImpl(
    private val movieRepository: MovieRepository,
    private val seriesRepository: SeriesRepository,
    private val genreRepository: GenreRepository,
) : ContentDetailRepository {

    override suspend fun getMovieDetail(contentId: Int): Flow<ContentDetail?> = combine(
        movieRepository.getMovieForId(contentId),
        genreRepository.movieGenres
    ) { movie, genres ->

        val filteredGenres = movie
            ?.genres
            ?.filter { movieGenre ->
                movieGenre.id in genres.map { it.id }
            }
            ?.map {
                it.name
            }

        val detail = movie?.toContentDetail()
        detail?.copy(
            metadata = detail.metadata?.copy(
                genres = filteredGenres
            )
        )
    }

    override suspend fun getSeriesDetail(contentId: Int): Flow<ContentDetail?> = combine(
        seriesRepository.getSerieForId(contentId),
        genreRepository.movieGenres
    )
    { series, genres ->
        val filteredGenres = series
            ?.genres
            ?.filter { seriesGenre ->
                seriesGenre.name in genres.map { it.name }
            }
            ?.map { it.name }

        val detail = series?.toContentDetail()
        detail?.copy(
            metadata = detail.metadata?.copy(
                genres = filteredGenres
            )
        )
    }
}