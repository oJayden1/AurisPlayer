/*
 * Copyright (C) 2026 AurisPlayer Contributors
 *
 * Based on PipePipe by InfinityLoop1308 (https://github.com/InfinityLoop1308/PipePipe)
 * Design language & color tokens ported from Auris by OreoMuncher45 (https://github.com/OreoMuncher45/Auris)
 * (upstream credits to BitChord and Convx Project).
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */

package org.schabi.newpipe.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Auris signature red accent used for brand highlights and active states.
 */
val AurisAccentRed = Color(0xFFFA2D48)

/**
 * Accent used to highlight currently-playing items and animated equalizer bars.
 */
val AurisPlayingAccent = Color(0xFFFB4A62)

/**
 * True-AMOLED dark surface hierarchy ported from Auris.
 */
val AurisDarkColors: ColorScheme = darkColorScheme(
    primary = Color.White,
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF1C1C1E),
    onPrimaryContainer = Color.White,
    secondary = Color.White,
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF1C1C1E),
    onSecondaryContainer = Color.White,
    background = Color.Black,
    onBackground = Color.White,
    surface = Color(0xFF0D0D0F),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF1C1C1E),
    onSurfaceVariant = Color(0xFF8E8E93),
    outline = Color(0xFF2C2C2E),
    outlineVariant = Color(0xFF1C1C1E),
    scrim = Color.Black,
)

/**
 * High-contrast light surface hierarchy ported from Auris.
 */
val AurisLightColors: ColorScheme = lightColorScheme(
    primary = Color.Black,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF2F2F7),
    onPrimaryContainer = Color.Black,
    secondary = Color.Black,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF2F2F7),
    onSecondaryContainer = Color.Black,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color(0xFFF7F7F9),
    onSurface = Color.Black,
    surfaceVariant = Color(0xFFF2F2F7),
    onSurfaceVariant = Color(0xFF6E6E73),
    outline = Color(0xFFE5E5EA),
    outlineVariant = Color(0xFFF2F2F7),
    scrim = Color.Black,
)

/**
 * Liquid Glass surface & rim tokens ported from Auris / Convx Project.
 */
object AurisGlassTokens {
    val SurfaceBaseDark = Color(0xFF171717)
    val SurfaceBaseLight = Color(0xFFF5F5F7)

    val DefaultSurfaceDark = Color(0xFF171717).copy(alpha = 0.50f)
    val DefaultSurfaceLight = Color(0xFFFBFBFB).copy(alpha = 0.40f)

    val DefaultPuckDark = Color(0xFF2E2E2E).copy(alpha = 0.80f)
    val DefaultPuckLight = Color(0xFFD1D1D1).copy(alpha = 0.67f)

    val DefaultHighlightDark = Color(0xFFE8E8E8).copy(alpha = 0.33f)
    val DefaultHighlightLight = Color.White.copy(alpha = 0.60f)

    val AccentSelectedRedDark = Color(0xFFFF453A)
    val AccentSelectedRedLight = Color(0xFFFF3B30)

    val BorderDark = Color.White.copy(alpha = 0.12f)
    val BorderLight = Color.Black.copy(alpha = 0.08f)

    val ShadowColorDark = Color(0x59000000)
    val ShadowColorLight = Color(0x1F000000)

    val FallbackMeshColors = listOf(
        Color(0xFF3A1C71),
        Color(0xFFD76D77),
        Color(0xFF2B5876),
        Color(0xFFFFAF7B),
    )
}
