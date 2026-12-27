/*
 * Copyright (C) 2026 OpenMusic
 *
 * SPDX-License-Identifier: GPL-3.0
 */

package com.dd3boh.outertune.ui.player

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SwipeToSkipTest {
    private fun swipe(offset: Float, velocity: Float = 0f, rtl: Boolean = false) =
        swipeSkips(offset, velocity, distance = 100f, fling = 500f, rtl = rtl)

    @Test fun leftIsNextAndRightIsPrevious() {
        assertEquals(true, swipe(-120f))
        assertEquals(false, swipe(120f))
    }

    @Test fun aPageReadFromTheRightTurnsItRound() {
        assertEquals(false, swipe(-120f, rtl = true))
        assertEquals(true, swipe(120f, rtl = true))
    }

    @Test fun aShortSlowSwipeDoesNothing() {
        assertNull(swipe(0f, 900f))
        assertNull(swipe(-40f, -100f))
    }

    @Test fun aShortFastOneCounts() {
        assertEquals(true, swipe(-40f, -900f))
    }

    @Test fun pulledBackAtTheEndDoesNothing() {
        assertNull(swipe(-150f, 900f))
    }
}
