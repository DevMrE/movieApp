package com.kmp.movieapp.core.ui.theme.material

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class Padding(
    val extraTiny: Dp = 1.dp,
    val tiny: Dp = 6.dp,
    val extraSmall: Dp = 10.dp,
    val small: Dp = 14.dp,
    val medium: Dp = 18.dp,
    val big: Dp = 26.dp,
    val extraBig: Dp = 30.dp
)

private val LocalPadding = staticCompositionLocalOf { Padding() }

val MaterialTheme.padding: Padding
    @Composable
    @ReadOnlyComposable
    get() = LocalPadding.current