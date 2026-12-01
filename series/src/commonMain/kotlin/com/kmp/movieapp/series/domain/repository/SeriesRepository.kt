package com.kmp.movieapp.series.domain.repository

import com.kmp.movieapp.series.domain.model.Series
import kotlinx.coroutines.flow.Flow

interface SeriesRepository {

    fun getPopularSeries(page: Int = 1): Flow<List<Series>>

    fun getSerieForId(seriesId: Int): Flow<Series?>
}