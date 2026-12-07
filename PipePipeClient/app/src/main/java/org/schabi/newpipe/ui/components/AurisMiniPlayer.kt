/*
 * Copyright (C) 2026 AurisPlayer Contributors
 *
 * Based on PipePipe by InfinityLoop1308 (https://github.com/InfinityLoop1308/PipePipe)
 * Floating mini-player & dynamic artwork tinting ported from Auris by OreoMuncher45 (https://github.com/OreoMuncher45/Auris)
 * (upstream credits to BitChord).
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */

package org.schabi.newpipe.ui.components

import android.graphics.Bitmap
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.QueueMusic
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.squareup.picasso.Picasso
import com.squareup.picasso.Target
import org.schabi.newpipe.R
import org.schabi.newpipe.info_list.PipePipeComposeTheme
import org.schabi.newpipe.ui.theme.AurisComponentShapes
import org.schabi.newpipe.ui.theme.rememberArtworkPalette
import org.schabi.newpipe.util.PicassoHelper

private val MiniPlayerShape = RoundedCornerShape(percent = 50)
private val MiniPlayerHeight = 60.dp
private val MiniPlayerArtSize = 40.dp

class AurisMiniPlayerController(
    composeView: ComposeView,
    private val onExpand: () -> Unit,
    private val onLongClick: () -> Unit,
    private val onPlayPause: () -> Unit,
    private val onQueue: () -> Unit,
    private val onClose: () -> Unit,
) {
    private var titleState by mutableStateOf("")
    private var uploaderState by mutableStateOf("")
    private var thumbnailUrlState by mutableStateOf<String?>(null)
    private var isPlayingState by mutableStateOf(false)
    private var isClickableState by mutableStateOf(true)
    private var progressState by mutableFloatStateOf(0f)

    init {
        composeView.setViewCompositionStrategy(
            ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed,
        )
        composeView.setContent {
            PipePipeComposeTheme(composeView.context) {
                AurisMiniPlayer(
                    title = titleState,
                    uploader = uploaderState,
                    thumbnailUrl = thumbnailUrlState,
                    isPlaying = isPlayingState,
                    progress = progressState,
                    enabled = isClickableState,
                    onExpand = onExpand,
                    onLongClick = onLongClick,
                    onPlayPause = onPlayPause,
                    onQueue = onQueue,
                    onClose = onClose,
                )
            }
        }
    }

    fun updateData(title: String?, uploader: String?, thumbnailUrl: String?) {
        titleState = title.orEmpty()
        uploaderState = uploader.orEmpty()
        thumbnailUrlState = thumbnailUrl
    }

    fun setPlaying(playing: Boolean) {
        isPlayingState = playing
    }

    fun setProgress(progress: Float) {
        progressState = progress.coerceIn(0f, 1f)
    }

    fun setClickable(enabled: Boolean) {
        isClickableState = enabled
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AurisMiniPlayer(
    title: String,
    uploader: String,
    thumbnailUrl: String?,
    isPlaying: Boolean,
    progress: Float,
    enabled: Boolean,
    onExpand: () -> Unit,
    onLongClick: () -> Unit,
    onPlayPause: () -> Unit,
    onQueue: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val palette = rememberArtworkPalette(imageUrl = thumbnailUrl)

    var artBitmap by remember(thumbnailUrl) { mutableStateOf<Bitmap?>(null) }
    DisposableEffect(thumbnailUrl) {
        artBitmap = null
        val target = object : Target {
            override fun onBitmapLoaded(bitmap: Bitmap, from: Picasso.LoadedFrom) {
                artBitmap = bitmap
            }

            override fun onBitmapFailed(e: Exception?, errorDrawable: android.graphics.drawable.Drawable?) {
                artBitmap = null
            }

            override fun onPrepareLoad(placeHolderDrawable: android.graphics.drawable.Drawable?) = Unit
        }
        if (!thumbnailUrl.isNullOrBlank()) {
            PicassoHelper.loadScaledDownThumbnail(context, thumbnailUrl).into(target)
        }
        onDispose { }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 4.dp),
        contentAlignment = Alignment.TopCenter,
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(MiniPlayerHeight)
                .border(0.75.dp, palette.divider, MiniPlayerShape)
                .clip(MiniPlayerShape)
                .combinedClickable(
                    enabled = enabled,
                    onClick = onExpand,
                    onLongClick = onLongClick,
                ),
            shape = MiniPlayerShape,
            color = palette.background.copy(alpha = 0.94f),
            shadowElevation = 10.dp,
            tonalElevation = 0.dp,
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 10.dp, end = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(MiniPlayerArtSize)
                            .clip(AurisComponentShapes.RowThumbnail)
                            .background(palette.elevated)
                            .border(0.5.dp, palette.divider, AurisComponentShapes.RowThumbnail),
                    ) {
                        artBitmap?.let { bmp ->
                            Image(
                                bitmap = bmp.asImageBitmap(),
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop,
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleMedium,
                            fontSize = 14.sp,
                            color = palette.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (uploader.isNotBlank()) {
                            Text(
                                text = uploader,
                                style = MaterialTheme.typography.bodyMedium,
                                fontSize = 12.sp,
                                color = palette.onBackgroundVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }

                    IconButton(
                        onClick = onQueue,
                        enabled = enabled,
                        modifier = Modifier.size(38.dp),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.QueueMusic,
                            contentDescription = stringResource(R.string.title_activity_play_queue),
                            tint = palette.onBackground,
                            modifier = Modifier.size(20.dp),
                        )
                    }

                    IconButton(
                        onClick = onPlayPause,
                        enabled = enabled,
                        modifier = Modifier.size(38.dp),
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            tint = palette.onBackground,
                            modifier = Modifier.size(24.dp),
                        )
                    }

                    IconButton(
                        onClick = onClose,
                        enabled = enabled,
                        modifier = Modifier.size(36.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = null,
                            tint = palette.onBackgroundVariant,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }

                if (progress > 0f) {
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp)
                            .height(2.5.dp),
                        color = palette.accent,
                        trackColor = palette.divider,
                    )
                }
            }
        }
    }
}
