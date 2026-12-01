package com.kmp.movieapp.core.ui.style

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.style.ExperimentalFoundationStyleApi
import androidx.compose.foundation.style.Style
import androidx.compose.foundation.style.styleable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.kmp.movieapp.core.ui.theme.AppTheme
import com.kmp.movieapp.core.ui.theme.vynoraColors

@OptIn(ExperimentalFoundationStyleApi::class)
@Composable
fun cardStyle(): Style {
    val backgroundColor = MaterialTheme.vynoraColors.surfaceElevated
    val shape = MaterialTheme.shapes.small
    val borderColor = MaterialTheme.vynoraColors.textSecondary.copy(alpha = 0.2f)

    return {
        clip(true)
        shape(value = shape)
        borderWidth(1.5.dp)
        borderColor(borderColor)
        background(backgroundColor)
    }
}

@OptIn(ExperimentalFoundationStyleApi::class)
@PreviewLightDark
@Composable
private fun CardStylePreview() {
    val styleState = rememberStyleState()
    AppTheme {
        Box(Modifier.fillMaxSize())
        Surface(
            Modifier
                .size(300.dp)
                .styleable(style = cardStyle())
        ) {
//            Card(
//                modifier = Modifier
//                    .size(300.dp)
//                    .styleable(
//                        styleState = styleState,
//                        style = cardStyle()
//                    )
//            ) {
//
//            }
        }
    }
}