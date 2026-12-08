/*
 * AurisPreferenceCardDecoration.kt is part of PipePipe (with Auris UI design).
 *
 * Copyright (C) PipePipe & Auris contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package org.schabi.newpipe.settings

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.util.TypedValue
import android.view.View
import androidx.preference.PreferenceCategory
import androidx.preference.PreferenceGroupAdapter
import androidx.recyclerview.widget.RecyclerView
import org.schabi.newpipe.R
import java.util.WeakHashMap
import kotlin.math.max
import kotlin.math.roundToInt

/**
 * RecyclerView ItemDecoration that styles PreferenceFragmentCompat items into Auris-style
 * grouped rounded cards with 0.5dp inset dividers between adjacent rows in the same group.
 */
class AurisPreferenceCardDecoration(context: Context) : RecyclerView.ItemDecoration() {

    private val density = context.resources.displayMetrics.density
    private val dividerHeightPx = max(1f, 0.5f * density)
    private val dividerInsetPx = 32f * density // 16dp card margin + 16dp inner card padding
    private val firstItemTopSpacingPx = (12f * density).roundToInt()
    private val groupGapSpacingPx = (12f * density).roundToInt()
    private val lastItemBottomSpacingPx = (24f * density).roundToInt()

    private val dividerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = resolveAttrColor(context, R.attr.separator_color, 0x1F808080)
    }

    private val appliedBackgrounds = WeakHashMap<View, Int>()

    @SuppressLint("RestrictedApi")
    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        val adapter = parent.adapter as? PreferenceGroupAdapter ?: return
        val position = parent.getChildAdapterPosition(view)
        if (position == RecyclerView.NO_POSITION || position >= adapter.itemCount) return

        val pref = adapter.getItem(position)
        if (pref == null || pref is PreferenceCategory) {
            return
        }

        if (position == 0) {
            outRect.top = firstItemTopSpacingPx
        }

        val hasNextInGroup = hasNextCardInSameGroup(adapter, position)
        if (!hasNextInGroup) {
            if (position == adapter.itemCount - 1) {
                outRect.bottom = lastItemBottomSpacingPx
            } else if (isCardItem(adapter, position + 1)) {
                outRect.bottom = groupGapSpacingPx
            }
        }
    }

    @SuppressLint("RestrictedApi")
    override fun onDraw(c: Canvas, parent: RecyclerView, state: RecyclerView.State) {
        val adapter = parent.adapter as? PreferenceGroupAdapter ?: return
        val childCount = parent.childCount
        for (i in 0 until childCount) {
            val child = parent.getChildAt(i)
            val position = parent.getChildAdapterPosition(child)
            if (position == RecyclerView.NO_POSITION || position >= adapter.itemCount) continue

            if (!isCardItem(adapter, position)) {
                if (appliedBackgrounds.remove(child) != null) {
                    child.background = null
                }
                continue
            }

            val hasPrev = hasPrevCardInSameGroup(adapter, position)
            val hasNext = hasNextCardInSameGroup(adapter, position)
            val bgRes = when {
                !hasPrev && !hasNext -> R.drawable.auris_pref_group_single
                !hasPrev && hasNext -> R.drawable.auris_pref_group_top
                hasPrev && hasNext -> R.drawable.auris_pref_group_middle
                else -> R.drawable.auris_pref_group_bottom
            }

            if (appliedBackgrounds[child] != bgRes) {
                val padTop = child.paddingTop
                val padBottom = child.paddingBottom
                child.setBackgroundResource(bgRes)
                if (padTop != 0 || padBottom != 0) {
                    child.setPaddingRelative(
                        child.paddingStart,
                        padTop,
                        child.paddingEnd,
                        padBottom
                    )
                }
                appliedBackgrounds[child] = bgRes
            }
        }
    }

    @SuppressLint("RestrictedApi")
    override fun onDrawOver(c: Canvas, parent: RecyclerView, state: RecyclerView.State) {
        val adapter = parent.adapter as? PreferenceGroupAdapter ?: return
        val childCount = parent.childCount
        val left = dividerInsetPx
        val right = parent.width - dividerInsetPx
        if (right <= left) return

        for (i in 0 until childCount) {
            val child = parent.getChildAt(i)
            val position = parent.getChildAdapterPosition(child)
            if (position == RecyclerView.NO_POSITION || position >= adapter.itemCount) continue

            if (isCardItem(adapter, position) && hasNextCardInSameGroup(adapter, position)) {
                val bottom = child.bottom + child.translationY
                val top = bottom - dividerHeightPx
                c.drawRect(left, top, right, bottom, dividerPaint)
            }
        }
    }

    @SuppressLint("RestrictedApi")
    private fun isCardItem(adapter: PreferenceGroupAdapter, position: Int): Boolean {
        if (position < 0 || position >= adapter.itemCount) return false
        val pref = adapter.getItem(position)
        return pref != null && pref !is PreferenceCategory
    }

    @SuppressLint("RestrictedApi")
    private fun hasPrevCardInSameGroup(adapter: PreferenceGroupAdapter, position: Int): Boolean {
        if (position <= 0) return false
        val current = adapter.getItem(position) ?: return false
        val prev = adapter.getItem(position - 1) ?: return false
        return prev !is PreferenceCategory && prev.parent === current.parent
    }

    @SuppressLint("RestrictedApi")
    private fun hasNextCardInSameGroup(adapter: PreferenceGroupAdapter, position: Int): Boolean {
        if (position >= adapter.itemCount - 1) return false
        val current = adapter.getItem(position) ?: return false
        val next = adapter.getItem(position + 1) ?: return false
        return next !is PreferenceCategory && next.parent === current.parent
    }

    private fun resolveAttrColor(context: Context, attrRes: Int, fallback: Int): Int {
        val typedValue = TypedValue()
        return if (context.theme.resolveAttribute(attrRes, typedValue, true)) {
            if (typedValue.resourceId != 0) {
                context.getColor(typedValue.resourceId)
            } else {
                typedValue.data
            }
        } else {
            fallback
        }
    }
}
