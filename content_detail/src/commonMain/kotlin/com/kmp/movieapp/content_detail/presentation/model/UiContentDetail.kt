package com.kmp.movieapp.content_detail.presentation.model

import com.kmp.movieapp.content_detail.presentation.UiGenre

internal data class UiContentDetail(
    val title: String,
    val description: String,
    val posterPath: String,
    val videoThumbnail: String,
    val releaseDate: String?,
    val runtime: Long?,
    val genres: List<UiGenre>?,
)
