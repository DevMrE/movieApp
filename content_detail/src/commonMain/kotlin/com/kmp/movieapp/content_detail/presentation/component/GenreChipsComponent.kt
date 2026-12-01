package com.kmp.movieapp.content_detail.presentation.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.kmp.movieapp.content_detail.presentation.UiGenre
import com.kmp.movieapp.core.ui.theme.AppTheme
import com.kmp.movieapp.core.ui.theme.material.padding
import com.kmp.movieapp.core.ui.theme.vynoraColors

@Composable
fun GenreChips(
    genres: List<UiGenre>,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            space = MaterialTheme.padding.extraSmall,
            alignment = Alignment.Start
        )
    ) {
        genres.forEach { genre ->
            Box(
                modifier = Modifier
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.vynoraColors.textSecondary.copy(alpha = 0.3f),
                        shape = MaterialTheme.shapes.extraSmall
                    )
                    .padding(MaterialTheme.padding.extraSmall)
                    .clip(MaterialTheme.shapes.small)
            ) {
                Text(
                    text = genre,
                    fontWeight = FontWeight.Light,
                    color = MaterialTheme.vynoraColors.textSecondary,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }

}

@PreviewLightDark
@Composable
private fun GenreChipPreview() {
    val genres = listOf(
        "Thriller",
        "Action",
        "SCI-FI"
    )

    AppTheme {
        Surface(
            color = MaterialTheme.vynoraColors.background
        ) {
            GenreChips(genres = genres)
        }
    }
}