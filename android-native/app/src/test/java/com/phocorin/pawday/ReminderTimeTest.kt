package com.phocorin.pawday
import org.junit.Assert.*
import org.junit.Test
import java.time.ZonedDateTime
class ReminderTimeTest {
    private val now = ZonedDateTime.parse("2026-11-16T09:00:00-05:00[America/New_York]")
    @Test fun laterToday() { assertEquals("2026-11-16T10:00-05:00[America/New_York]", ReminderTime.next("10:00", setOf(1), now).toString()) }
    @Test fun passedToday() { assertEquals(23, ReminderTime.next("08:00", setOf(1), now)!!.dayOfMonth) }
    @Test fun sundayMapping() { assertEquals(22, ReminderTime.next("08:00", setOf(0), now)!!.dayOfMonth) }
    @Test fun emptyDays() { assertNull(ReminderTime.next("10:00", emptySet(), now)) }
    @Test fun invalidTime() { assertNull(ReminderTime.next("99:99", setOf(1), now)) }
    @Test fun equalTimeMovesForward() { assertEquals(23, ReminderTime.next("09:00", setOf(1), now)!!.dayOfMonth) }
    @Test fun dstTransition() { val n=ZonedDateTime.parse("2026-03-07T12:00:00-05:00[America/New_York]"); assertEquals(8,ReminderTime.next("02:30",setOf(0),n)!!.dayOfMonth) }
    @Test fun dailyPlanMovesToTomorrow() { assertEquals(17, ReminderTime.nextPlan("2026-11-01", "08:00", "daily", "", now)!!.dayOfMonth) }
    @Test fun monthEndPlanClamps() { val n=ZonedDateTime.parse("2026-02-01T09:00:00-05:00[America/New_York]"); assertEquals(28, ReminderTime.nextPlan("2026-01-31", "10:00", "monthly", "", n)!!.dayOfMonth) }
    @Test fun yearlyLeapDayClamps() { val n=ZonedDateTime.parse("2025-02-01T09:00:00-05:00[America/New_York]"); assertEquals(28, ReminderTime.nextPlan("2024-02-29", "10:00", "yearly", "", n)!!.dayOfMonth) }
    @Test fun planEndDateStopsRepeat() { assertNull(ReminderTime.nextPlan("2026-11-01", "08:00", "daily", "2026-11-15", now)) }
    @Test fun oneTimePlanDoesNotRepeat() { assertNull(ReminderTime.nextPlan("2026-11-15", "08:00", "none", "", now)) }
}
