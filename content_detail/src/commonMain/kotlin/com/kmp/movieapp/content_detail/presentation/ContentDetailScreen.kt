package com.kmp.movieapp.content_detail.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import com.kmp.movieapp.content_detail.presentation.component.GenreChips
import com.kmp.movieapp.content_detail.presentation.component.synopsis.Synopsis
import com.kmp.movieapp.content_detail.presentation.component.title.ContentImage
import com.kmp.movieapp.content_detail.presentation.component.title.TitleWithMetaInfos
import com.kmp.movieapp.content_detail.presentation.formatter.toMetaInfoString
import com.kmp.movieapp.content_detail.presentation.model.UiContentDetail
import com.kmp.movieapp.core.ui.theme.AppTheme
import com.kmp.movieapp.core.ui.theme.material.padding
import com.kmp.movieapp.core.ui.theme.vynoraColors
import com.kmp.movieapp.core.util.koin.koinComposableViewModel
import com.kmp.movieapp.core.util.mediaCategory.MediaCategory
import com.kmpalette.extensions.network.rememberNetworkDominantColorState
import io.ktor.http.Url
import org.koin.core.parameter.parametersOf

@Composable
fun ContentDetailScreen(
    id: String,
    mediaCategory: MediaCategory,
    onBackClicked: () -> Unit
) {
    val viewModel = koinComposableViewModel<ContentDetailViewModel>(
        parameters = { parametersOf(id, mediaCategory) },
        key = id
    )
    val uiState by viewModel.uiState.collectAsState()
    val scope = rememberCoroutineScope()
    val dynamicColorState = rememberNetworkDominantColorState(
        defaultColor = MaterialTheme.colorScheme.surface,
        defaultOnColor = MaterialTheme.colorScheme.onSurface,
        cacheSize = 1000,
        coroutineContext = scope.coroutineContext
    )

    if (uiState.isLoading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    }

    uiState.uiContentDetail?.let { detail ->
        LaunchedEffect(detail.posterPath) {
            dynamicColorState.updateFrom(Url(detail.posterPath))
        }

        ContentDetail(
            title = detail.title,
            metaInfo = detail.toMetaInfoString(),
            posterPath = detail.posterPath,
            plot = detail.description,
            genreList = detail.genres,
            onBackClicked = onBackClicked
        )
    }
}

@Composable
private fun ContentDetail(
    title: String,
    metaInfo: AnnotatedString,
    posterPath: String,
    plot: String?,
    genreList: List<UiGenre>?,
    onBackClicked: () -> Unit
) {
    var isLoading by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.vynoraColors.background),
        horizontalAlignment = Alignment.Start,
    ) {
        contentImageWithTitleArea(
            posterPath = posterPath,
            title = title,
            metaInfo = metaInfo,
            onBackClicked = onBackClicked
        ) {
            isLoading = it
        }

        genre(genreList)

        synopsis(plot)
    }
}

private fun LazyListScope.contentImageWithTitleArea(
    title: String,
    posterPath: String,
    metaInfo: AnnotatedString?,
    onBackClicked: () -> Unit,
    isLoading: (Boolean) -> Unit,
) {
    item {
        Box {
            ContentImage(
                posterPath = posterPath,
                onBackClicked = onBackClicked,
                isLoading = isLoading
            )

            TitleWithMetaInfos(
                title = title,
                mediaInfo = metaInfo,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(bottom = MaterialTheme.padding.medium)
            )
        }
    }
}

private fun LazyListScope.synopsis(
    overview: String?
) {
    if (overview.isNullOrEmpty()) return

    item {
        Synopsis(overview = overview)
    }
}


private fun LazyListScope.genre(
    genres: List<UiGenre>?
) {
    genres ?: return
    item {
        GenreChips(
            genres,
            Modifier.padding(horizontal = MaterialTheme.padding.medium)
        )
    }
}

@Composable
@PreviewLightDark
private fun ContentDetailScreenPreview() {
    AppTheme {
        val detail = UiContentDetail(
            title = "Movie",
            description = "${LoremIpsum(100).values.lastOrNull()}",
            posterPath = "",
            videoThumbnail = "",
            releaseDate = "2026-11-11",
            runtime = 13232,
            genres = listOf(
                "Thriller",
                "Action",
                "SC-FI",
            )
        )

        ContentDetail(
            title = detail.title,
            metaInfo = detail.toMetaInfoString(),
            posterPath = detail.posterPath,
            plot = detail.description,
            genreList = detail.genres,
            onBackClicked = {}
        )
    }
}