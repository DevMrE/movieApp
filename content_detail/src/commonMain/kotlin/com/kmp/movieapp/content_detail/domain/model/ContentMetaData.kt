package com.kmp.movieapp.content_detail.domain.model

internal data class ContentMetaData(
    val adult: Boolean = false,
    val runtime: Long? = null,
    val releaseDate: String? = null,
    val genres: List<String>? = null,
)