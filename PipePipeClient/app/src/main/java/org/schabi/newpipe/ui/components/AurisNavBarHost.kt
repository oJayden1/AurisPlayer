/*
 * Copyright (C) 2026 AurisPlayer Contributors
 *
 * Based on PipePipe by InfinityLoop1308 (https://github.com/InfinityLoop1308/PipePipe)
 * Floating capsule navigation bar ported from Auris by OreoMuncher45 (https://github.com/OreoMuncher45/Auris).
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */

package org.schabi.newpipe.ui.components

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import org.schabi.newpipe.info_list.PipePipeComposeTheme

/**
 * Java-friendly state bridge for [AurisFloatingNavBar] inside [org.schabi.newpipe.fragments.MainFragment].
 */
class AurisNavBarController(
    private val composeView: ComposeView,
    private val onSelectTab: (Int) -> Unit,
) {
    private var tabsState by mutableStateOf<List<AurisNavTab>>(emptyList())
    private var selectedIndexState by mutableIntStateOf(0)

    init {
        composeView.setViewCompositionStrategy(
            ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed,
        )
        composeView.setContent {
            PipePipeComposeTheme(composeView.context) {
                AurisFloatingNavBar(
                    tabs = tabsState,
                    selectedIndex = selectedIndexState,
                    onSelectTab = onSelectTab,
                )
            }
        }
    }

    fun updateTabs(tabs: List<AurisNavTab>, selectedIndex: Int) {
        tabsState = tabs
        selectedIndexState = selectedIndex
    }

    fun setSelectedIndex(index: Int) {
        selectedIndexState = index
    }
}
