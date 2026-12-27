/*
 * Copyright (C) 2026 OpenMusic
 *
 * SPDX-License-Identifier: GPL-3.0
 */

package com.dd3boh.outertune.ui.player

import kotlin.math.abs

/**
 * What letting go of a sideways swipe on the mini player does: true for the next song, false for the
 * previous one, null for neither, and the bar springs back.
 *
 * A swipe counts when it went far enough ([distance]), or was let go of fast enough ([fling]) while
 * still moving the way it had gone. One pulled back at the end counts for nothing.
 *
 * @param offset how far the bar was dragged, in pixels: negative to the left
 * @param velocity how fast it was going when let go of, in pixels a second, with the same sign
 * @param rtl whether the page reads from right to left. The covers in the full player turn round with
 *   the page, so there a swipe to the right is the next song, and here it is the same.
 */
internal fun swipeSkips(offset: Float, velocity: Float, distance: Float, fling: Float, rtl: Boolean): Boolean? {
    if (offset == 0f) return null
    val sameWay = velocity == 0f || (velocity < 0f) == (offset < 0f)
    val flung = sameWay && abs(velocity) >= fling
    val pulledBack = !sameWay && abs(velocity) >= fling
    if (pulledBack || (abs(offset) < distance && !flung)) return null
    val left = offset < 0f
    return if (rtl) !left else left
}
