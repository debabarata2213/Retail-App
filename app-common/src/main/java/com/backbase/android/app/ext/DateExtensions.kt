/*
 * Created by Backbase R&D B.V. on 11/09/2024.
 */
package com.backbase.android.app.ext

import java.time.LocalDate
import java.time.ZoneId
import java.util.Date

/**
 * Check if [LocalDate] is today
 */
fun LocalDate.isToday(): Boolean = this == LocalDate.now()

/**
 * Converts [Date] to [LocalDate]
 *
 */
fun Date.toLocalDate(): LocalDate = toInstant()
    .atZone(ZoneId.systemDefault())
    .toLocalDate()
