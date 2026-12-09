package com.phocorin.pawday

import java.time.*

object ReminderTime {
    fun nextPlan(start: String, time: String, repeat: String, until: String, now: ZonedDateTime): ZonedDateTime? {
        return try {
            val first = LocalDate.parse(start)
            val clock = LocalTime.parse(time)
            val end = if (until.isBlank()) null else LocalDate.parse(until)
            var day = maxOf(first, now.toLocalDate())
            for (offset in 0..366) {
                if (end != null && day.isAfter(end)) return null
                val occurs = when (repeat) {
                    "daily" -> true
                    "weekly" -> java.time.temporal.ChronoUnit.DAYS.between(first, day) % 7L == 0L
                    "monthly" -> day.dayOfMonth == minOf(first.dayOfMonth, day.lengthOfMonth())
                    "yearly" -> day.month == first.month && day.dayOfMonth == minOf(first.dayOfMonth, day.lengthOfMonth())
                    else -> day == first
                }
                val candidate = day.atTime(clock).atZone(now.zone)
                if (occurs && candidate.isAfter(now)) return candidate
                if (repeat == "none" && day >= first) return null
                day = day.plusDays(1)
            }
            null
        } catch (_: Exception) { null }
    }
    fun next(time: String, days: Set<Int>, now: ZonedDateTime): ZonedDateTime? {
        val t = try { LocalTime.parse(time) } catch (_: Exception) { return null }
        for (offset in 0L..7L) {
            val date = now.toLocalDate().plusDays(offset)
            val candidate = date.atTime(t).atZone(now.zone)
            if (date.dayOfWeek.value % 7 in days && candidate.isAfter(now)) return candidate
        }
        return null
    }
}
