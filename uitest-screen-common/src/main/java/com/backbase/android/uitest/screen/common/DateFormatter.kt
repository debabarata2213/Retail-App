package com.backbase.android.uitest.screen.common

import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.chrono.IsoChronology
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeFormatterBuilder
import java.time.format.FormatStyle.SHORT
import java.util.Date
import java.util.Locale

object DateFormatter {

    fun formatTransactionsFilterDateValue(value: LocalDate): String {
        val formattingLocale: Locale = Locale.getDefault(Locale.Category.FORMAT)
        val builtInPattern = DateTimeFormatterBuilder.getLocalizedDateTimePattern(
            SHORT, null, IsoChronology.INSTANCE,
            formattingLocale
        )
        val modifiedPattern = builtInPattern.replaceFirst("y+".toRegex(), "yyyy")
            .replaceFirst("M+".toRegex(), "MM")
            .replaceFirst("d+".toRegex(), "dd")
        val dateFormatter = DateTimeFormatter.ofPattern(modifiedPattern, formattingLocale)

        return value.format(dateFormatter)
    }

    fun getFormattedDate(date: Date, format: String): String {
        val dateFormat = SimpleDateFormat(format, Locale.getDefault())
        val formattedDate = dateFormat.format(date)
        return formattedDate
    }

    fun getFormattedDateString(date: Date, pattern: String): String? {
        return try {
            val formatter = SimpleDateFormat(pattern, Locale.getDefault())
            formatter.format(date)
        } catch (e: Exception) {
            println("Error: Invalid date format. Expected format is $pattern.")
            null
        }
    }

    fun parseDateFromString(dateString: String, pattern: String): Date? {
        return try {
            val formatter = SimpleDateFormat(pattern,  Locale.getDefault())
            formatter.parse(dateString)
        } catch (e: Exception) {
            println("Error: Invalid date format. Expected format is $pattern.")
            null
        }
    }
}
