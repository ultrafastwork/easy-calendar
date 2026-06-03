package one.verysecure.easycalendar.util

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

object DateTimeUtil {

    fun getDayName(dateTime: LocalDateTime = LocalDateTime.now()): String {
        return dateTime.format(DateTimeFormatter.ofPattern("EEEE", Locale.getDefault()))
    }

    fun getDate(dateTime: LocalDateTime = LocalDateTime.now()): String {
        return dateTime.format(DateTimeFormatter.ofPattern("MMMM d", Locale.getDefault()))
    }

    fun getYear(dateTime: LocalDateTime = LocalDateTime.now()): String {
        return dateTime.format(DateTimeFormatter.ofPattern("yyyy", Locale.getDefault()))
    }

    fun getTime(dateTime: LocalDateTime = LocalDateTime.now()): String {
        return dateTime.format(DateTimeFormatter.ofPattern("HH:mm", Locale.getDefault()))
    }

    fun getDayNumber(dateTime: LocalDateTime = LocalDateTime.now()): String {
        return dateTime.format(DateTimeFormatter.ofPattern("d", Locale.getDefault()))
    }

    fun getMonthName(dateTime: LocalDateTime = LocalDateTime.now()): String {
        return dateTime.format(DateTimeFormatter.ofPattern("MMM", Locale.getDefault()))
    }
}
