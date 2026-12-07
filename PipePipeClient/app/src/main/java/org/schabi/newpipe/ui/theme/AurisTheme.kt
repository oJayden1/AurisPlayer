/*
 * Copyright (C) 2026 AurisPlayer Contributors
 *
 * Based on PipePipe by InfinityLoop1308 (https://github.com/InfinityLoop1308/PipePipe)
 * Theme layer ported from Auris by OreoMuncher45 (https://github.com/OreoMuncher45/Auris)
 * (upstream credits to BitChord).
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */

package org.schabi.newpipe.ui.theme

import android.content.Context
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext
import androidx.preference.PreferenceManager
import org.schabi.newpipe.R
import org.schabi.newpipe.util.ThemeHelper

val LocalArtworkPalette = staticCompositionLocalOf<ArtworkPalette?> { null }

/**
 * Root Compose theme applying Auris's Material 3 surface hierarchy, Material You dynamic tonal
 * accents (API 31+), SF Pro Display typography, and rounded shape tokens, optionally overlaid with
 * dynamic [ArtworkPalette] tints.
 */
@Composable
fun AurisTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    artworkPalette: ArtworkPalette? = null,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val baseScheme: ColorScheme = remember(darkTheme, dynamicColor, context) {
        val aurisBase = if (darkTheme) AurisDarkColors else AurisLightColors
        if (dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val dynamic = if (darkTheme) {
                dynamicDarkColorScheme(context)
            } else {
                dynamicLightColorScheme(context)
            }
            // Keep Auris's deep AMOLED/tonal surface hierarchy while adopting Material You accents
            aurisBase.copy(
                primary = dynamic.primary,
                onPrimary = dynamic.onPrimary,
                primaryContainer = dynamic.primaryContainer,
                onPrimaryContainer = dynamic.onPrimaryContainer,
                secondary = dynamic.secondary,
                onSecondary = dynamic.onSecondary,
                secondaryContainer = dynamic.secondaryContainer,
                onSecondaryContainer = dynamic.onSecondaryContainer,
            )
        } else {
            aurisBase
        }
    }

    val effectiveScheme = if (artworkPalette != null) {
        baseScheme.copy(
            primary = artworkPalette.accent,
            background = artworkPalette.background,
            onBackground = artworkPalette.onBackground,
            surface = artworkPalette.wash,
            onSurface = artworkPalette.onBackground,
            surfaceVariant = artworkPalette.elevated,
            onSurfaceVariant = artworkPalette.onBackgroundVariant,
            outline = artworkPalette.divider,
        )
    } else {
        baseScheme
    }

    CompositionLocalProvider(LocalArtworkPalette provides artworkPalette) {
        MaterialTheme(
            colorScheme = effectiveScheme,
            typography = AurisTypography,
            shapes = AurisShapes,
            content = content,
        )
    }
}

/**
 * Resolves whether the current PipePipe theme preference is dark or light.
 */
fun isPipePipeDarkTheme(context: Context): Boolean {
    val resources = context.resources
    val preferences = PreferenceManager.getDefaultSharedPreferences(context)
    val selectedTheme = preferences.getString(
        context.getString(R.string.theme_key),
        resources.getString(R.string.default_theme_value),
    )
    return when (selectedTheme) {
        resources.getString(R.string.light_theme_key) -> false
        resources.getString(R.string.auto_device_theme_key) -> ThemeHelper.isDeviceDarkThemeEnabled(context)
        else -> true
    }
}

@Composable
fun rememberPipePipeDarkTheme(context: Context): Boolean =
    remember(context) { isPipePipeDarkTheme(context) }
