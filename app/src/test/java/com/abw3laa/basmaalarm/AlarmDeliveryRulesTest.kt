package com.abw3laa.basmaalarm

import java.time.LocalDate
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AlarmDeliveryRulesTest {
    private val start = LocalDate.of(2026, 12, 1)
    private fun deliver(base: LocalDate, today: LocalDate, pre: Boolean = false, completed: Set<Long> = emptySet()) =
        AppointmentRules.canDeliver(start, 28, 3, completed, base.toEpochDay(), today, pre)

    @Test fun acceptsOnlyThreeDayWindow() {
        assertFalse(deliver(start, start.minusDays(1)))
        assertTrue(deliver(start, start))
        assertTrue(deliver(start, start.plusDays(2)))
        assertFalse(deliver(start, start.plusDays(3)))
    }

    @Test fun ignoresStaleAndCompletedCycles() {
        assertFalse(deliver(start.plusDays(1), start.plusDays(1)))
        assertFalse(deliver(start.plusDays(84), start.plusDays(84)))
        assertFalse(deliver(start, start, completed = setOf(start.toEpochDay())))
        assertTrue(deliver(start.plusDays(28), start.plusDays(28)))
    }

    @Test fun advanceNoticeOnlyOnPreviousDay() {
        assertTrue(deliver(start, start.minusDays(1), pre = true))
        assertFalse(deliver(start, start, pre = true))
    }
}
