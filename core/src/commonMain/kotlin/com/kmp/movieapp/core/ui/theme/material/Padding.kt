package com.kmp.movieapp.core.ui.theme.material

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class Padding(
    val veryTiny: Dp = 2.dp,
    val six: Dp = 6.dp,
    val ten: Dp = 10.dp,
    val twelfth: Dp = 12.dp,
    val sixteen: Dp = 16.dp,
    val twenty: Dp = 20.dp,
    val twentyFive: Dp = 25.dp,
    val thirty: Dp = 30.dp,
    val extraTiny: Dp = 6.dp,
    val tiny: Dp = 8.dp,
    val extraSmall: Dp = 10.dp,
    val small: Dp = 12.dp,
    val medium: Dp = 14.dp,
    val big: Dp = 16.dp,
    val extraBig: Dp = 18.dp,

    )

private val LocalPadding = staticCompositionLocalOf { Padding(extraSmall = 6.dp, tiny = 5.dp) }

val MaterialTheme.padding: Padding
    @Composable
    @ReadOnlyComposable
    get() = LocalPadding.current