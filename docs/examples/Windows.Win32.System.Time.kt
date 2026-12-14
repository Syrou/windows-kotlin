@file:OptIn(ExperimentalForeignApi::class)

import kotlin.math.absoluteValue
import kotlinx.cinterop.*
import platform.windows.SYSTEMTIME
import windows.win32.system.time.DYNAMIC_TIME_ZONE_INFORMATION
import windows.win32.system.time.GetDynamicTimeZoneInformation
import windows.win32.system.time.TIME_ZONE_ID_INVALID

val weeks = listOf("first", "second", "third", "fourth", "last")
val days = listOf("Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday")
val months = listOf("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December")

fun main() = memScoped {
    val zone = alloc<DYNAMIC_TIME_ZONE_INFORMATION>()
    if (GetDynamicTimeZoneInformation(zone.ptr) == TIME_ZONE_ID_INVALID) {
        println("cannot read the time zone")
        return@memScoped
    }
    val offset = -zone.Bias
    val sign = if (offset < 0) "-" else "+"
    println("${zone.TimeZoneKeyName.toKString()}, UTC$sign${offset.absoluteValue / 60}:${(offset.absoluteValue % 60).toString().padStart(2, '0')}")
    if (zone.DaylightDate.wMonth.toInt() == 0) {
        println("no daylight saving time")
    } else {
        println("clocks go ${-zone.DaylightBias} minutes forward on ${spoken(zone.DaylightDate)}")
        println("and back on ${spoken(zone.StandardDate)}")
    }
}

fun spoken(date: SYSTEMTIME): String {
    val month = months[date.wMonth.toInt() - 1]
    val day = if (date.wYear.toInt() == 0) "the ${weeks[date.wDay.toInt() - 1]} ${days[date.wDayOfWeek.toInt()]} of $month" else "$month ${date.wDay}"
    return "$day at ${date.wHour}:${date.wMinute.toString().padStart(2, '0')}"
}
