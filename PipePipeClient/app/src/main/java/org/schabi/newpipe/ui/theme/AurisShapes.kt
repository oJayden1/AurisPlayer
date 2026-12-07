/*
 * Copyright (C) 2026 AurisPlayer Contributors
 *
 * Based on PipePipe by InfinityLoop1308 (https://github.com/InfinityLoop1308/PipePipe)
 * Shape tokens ported from Auris by OreoMuncher45 (https://github.com/OreoMuncher45/Auris)
 * (upstream credits to BitChord).
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */

package org.schabi.newpipe.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Material 3 Shapes aligned with Auris's corner radius hierarchy.
 */
val AurisShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(26.dp),
)

/**
 * Component-specific shape tokens matching Auris's layout constants.
 */
object AurisComponentShapes {
    val Pill = RoundedCornerShape(percent = 50)
    val Sheet = RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp)
    val GroupedRow = RoundedCornerShape(16.dp)
    val HeroCard = RoundedCornerShape(18.dp)
    val ReplayCard = RoundedCornerShape(20.dp)
    val ShelfCard = RoundedCornerShape(12.dp)
    val TopResultArt = RoundedCornerShape(10.dp)
    val SearchField = RoundedCornerShape(11.dp)
    val RowThumbnail = RoundedCornerShape(8.dp)
    val DragHandle = RoundedCornerShape(3.dp)
}
