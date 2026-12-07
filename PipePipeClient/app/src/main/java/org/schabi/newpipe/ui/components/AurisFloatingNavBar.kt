/*
 * Copyright (C) 2026 AurisPlayer Contributors
 *
 * Based on PipePipe by InfinityLoop1308 (https://github.com/InfinityLoop1308/PipePipe)
 * Floating capsule navigation bar ported from Auris by OreoMuncher45 (https://github.com/OreoMuncher45/Auris)
 * (upstream credits to Convx Project and BitChord).
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */

package org.schabi.newpipe.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.schabi.newpipe.ui.theme.AurisGlassTokens

data class AurisNavTab(
    val title: String,
    @param:DrawableRes val iconRes: Int,
)

private val NavBarShape = RoundedCornerShape(percent = 50)
private val NavBarHeight = 64.dp
private val NavBarMaxWidth = 440.dp
private val NavBarGutter = 16.dp
private val NavBarBottomInset = 12.dp
private val PuckPadding = 4.dp

@Composable
fun AurisFloatingNavBar(
    tabs: List<AurisNavTab>,
    selectedIndex: Int,
    onSelectTab: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    if (tabs.isEmpty()) return
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f

    val containerColor = if (isDark) {
        AurisGlassTokens.SurfaceBaseDark.copy(alpha = 0.90f)
    } else {
        AurisGlassTokens.SurfaceBaseLight.copy(alpha = 0.92f)
    }
    val puckColor = if (isDark) {
        AurisGlassTokens.DefaultPuckDark
    } else {
        AurisGlassTokens.DefaultPuckLight
    }
    val borderColor = if (isDark) {
        AurisGlassTokens.BorderDark
    } else {
        AurisGlassTokens.BorderLight
    }
    val selectedAccent = if (isDark) {
        AurisGlassTokens.AccentSelectedRedDark
    } else {
        AurisGlassTokens.AccentSelectedRedLight
    }
    val unselectedColor = MaterialTheme.colorScheme.onSurfaceVariant

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = NavBarGutter)
            .padding(bottom = NavBarBottomInset),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            modifier = Modifier
                .widthIn(max = NavBarMaxWidth)
                .fillMaxWidth()
                .height(NavBarHeight)
                .border(0.75.dp, borderColor, NavBarShape),
            shape = NavBarShape,
            color = containerColor,
            shadowElevation = 10.dp,
            tonalElevation = 0.dp,
        ) {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .padding(PuckPadding),
            ) {
                val safeIndex = selectedIndex.coerceIn(0, tabs.lastIndex)
                val tabWidth = maxWidth / tabs.size
                val puckOffset by animateDpAsState(
                    targetValue = tabWidth * safeIndex,
                    animationSpec = spring(
                        dampingRatio = 0.72f,
                        stiffness = 320f,
                    ),
                    label = "navPuckOffset",
                )

                // Sliding active indicator puck
                Box(
                    modifier = Modifier
                        .offset(x = puckOffset)
                        .width(tabWidth)
                        .fillMaxHeight()
                        .clip(NavBarShape)
                        .background(puckColor),
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    tabs.forEachIndexed { index, tab ->
                        val selected = index == safeIndex
                        val tint by animateColorAsState(
                            targetValue = if (selected) selectedAccent else unselectedColor,
                            animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                            label = "navTabTint",
                        )
                        val interactionSource = remember { MutableInteractionSource() }

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .clip(NavBarShape)
                                .clickable(
                                    interactionSource = interactionSource,
                                    indication = null,
                                    onClick = { onSelectTab(index) },
                                ),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                        ) {
                            Icon(
                                painter = painterResource(tab.iconRes),
                                contentDescription = tab.title,
                                tint = tint,
                                modifier = Modifier.size(22.dp),
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = tab.title,
                                color = tint,
                                fontSize = 10.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }
        }
    }
}
