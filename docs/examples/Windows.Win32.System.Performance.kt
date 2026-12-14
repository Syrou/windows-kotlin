@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.system.performance.QueryPerformanceCounter
import windows.win32.system.performance.QueryPerformanceFrequency

fun main() {
    val numbers = List(200_000) { it * 7919 % 200_003 }
    val runs = List(5) { microsecondsFor { numbers.sorted() } }
    println("sorting ${numbers.size} numbers took ${runs.min()} microseconds at best, ${runs.max()} at worst")
}

fun microsecondsFor(work: () -> Unit): Long = memScoped {
    val frequency = alloc<LongVar>()
    val start = alloc<LongVar>()
    val end = alloc<LongVar>()
    QueryPerformanceFrequency(frequency.ptr)
    QueryPerformanceCounter(start.ptr)
    work()
    QueryPerformanceCounter(end.ptr)
    (end.value - start.value) * 1_000_000 / frequency.value
}
