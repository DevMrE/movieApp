package com.kmp.movieapp.content_detail.domain.repository

import com.kmp.movieapp.content_detail.domain.model.ContentDetail
import kotlinx.coroutines.flow.Flow

internal interface ContentDetailRepository {

    fun getMovieDetail(contentId: Int): Flow<ContentDetail?>

    fun getSeriesDetail(contentId: Int): Flow<ContentDetail?>
}