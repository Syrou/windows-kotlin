@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.foundation.GetLastError
import windows.win32.globalization.CSTR_EQUAL
import windows.win32.globalization.CompareStringEx

val towns = listOf("Örebro", "Ystad", "Malmö", "Älmhult", "Arvika")

fun main() {
    for (locale in listOf("sv-SE", "de-DE")) {
        println("$locale: ${towns.sortedWith(alphabetical(locale)).joinToString()}")
    }
}

fun alphabetical(locale: String) = Comparator<String> { a, b ->
    val order = CompareStringEx(locale.wcstr, 0u, a.wcstr, -1, b.wcstr, -1, null, null, 0)
    check(order != 0) { "cannot compare in $locale, error ${GetLastError()}" }
    order - CSTR_EQUAL
}
