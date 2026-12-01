package com.kmp.movieapp.movie.data.mapper

import com.kmp.movieapp.core.network.url.UrlHelper
import com.kmp.movieapp.core.util.mediaCategory.MediaCategory
import com.kmp.movieapp.movie.data.model.response.discover.FilterMovieResponse
import com.kmp.movieapp.movie.data.model.response.movie.MovieResponse
import com.kmp.movieapp.movie.data.model.response.popular_movie.PopularMovieResponse
import com.kmp.movieapp.movie.data.repository.MovieRepositoryImpl
import com.kmp.movieapp.movie.domain.model.Movie
import com.kmp.movieapp.movie.domain.model.MovieImage
import com.kmp.movieapp.movie.domain.model.MovieInfo
import com.kmp.movieapp.movie.domain.model.MovieMetaData

internal fun PopularMovieResponse.toMovieImage() = MovieImage(
    posterPath = "${UrlHelper.IMAGE_BASE_URL}$posterPath",
    backdropPath = "${UrlHelper.IMAGE_BASE_URL}$backdropPath",
)

internal fun PopularMovieResponse.toMovieInfo() = MovieInfo(
    title = "$title",
    originTitle = "$originalTitle",
    overview = "$overview",
)

/**
 * Mapper for transforming an [PopularMovieResponse] into
 * [Movie]
 */
private fun PopularMovieResponse.toMovie() =
    Movie(
        id = id ?: 0,
        info = toMovieInfo(),
        metaData = MovieMetaData(
            adult = adult ?: false,
            releaseDate = releaseDate,
            runtime = null
        ),
        image = toMovieImage(),
        voteAverage = voteAverage ?: 0.0,
    )

/**
 * Mapper for transforming a List of [PopularMovieResponse] into
 * List of [Movie]
 */
context(_: MovieRepositoryImpl)
internal fun List<PopularMovieResponse>.toPopularMovieList() = map {
    it.toMovie()
}

/**
 * Mapper for transforming an [MovieResponse] into
 * [Movie]
 */
internal fun MovieResponse.toMovie() = Movie(
    id = id ?: 0,
    info = toMovieInfo(),
    image = toMovieImage(),
    metaData = MovieMetaData(
        adult = adult ?: false,
        releaseDate = releaseDate,
        runtime = runtime
    ),
    voteAverage = voteAverage ?: 0.0,
    genres = genres?.toMovieGenres()
)


internal fun MovieResponse.toMovieImage(): MovieImage = MovieImage(
    posterPath = "${UrlHelper.IMAGE_BASE_URL}$posterPath",
    backdropPath = "${UrlHelper.IMAGE_BASE_URL}$backdropPath",
)

internal fun MovieResponse.toMovieInfo(): MovieInfo = MovieInfo(
    title = "$title",
    originTitle = "$originalTitle",
    overview = "$overview",
)

internal fun FilterMovieResponse.toMovie(): Movie = Movie(
    id = id ?: 0,
    info = MovieInfo(
        title = "$title",
        originTitle = "$originalTitle",
        overview = "$overview",
    ),
    image = MovieImage(
        posterPath = "${UrlHelper.IMAGE_BASE_URL}$posterPath",
        backdropPath = "${UrlHelper.IMAGE_BASE_URL}$backdropPath"
    ),
    metaData = MovieMetaData(
        adult = adult ?: false,
        releaseDate = releaseDate,
        runtime = null
    ),
    type = MediaCategory.MOVIE,
    voteAverage = voteAverage ?: 0.0
)

