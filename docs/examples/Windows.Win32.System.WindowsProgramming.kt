@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.system.windowsprogramming.QueryUnbiasedInterruptTime

fun main() = memScoped {
    val ticks = alloc<ULongVar>()
    if (QueryUnbiasedInterruptTime(ticks.ptr) == 0) {
        println("cannot read the interrupt time")
        return@memScoped
    }
    val minutes = ticks.value / 600_000_000u
    println("awake for ${minutes / 1440u} days, ${minutes / 60u % 24u} hours and ${minutes % 60u} minutes since Windows started, not counting sleep")
}
