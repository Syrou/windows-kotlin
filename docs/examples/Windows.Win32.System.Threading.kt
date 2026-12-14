@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.system.threading.GetCurrentProcess
import windows.win32.system.threading.GetProcessAffinityMask

fun main() = memScoped {
    val allowed = alloc<ULongVar>()
    val present = alloc<ULongVar>()
    if (GetProcessAffinityMask(GetCurrentProcess(), allowed.ptr, present.ptr) != 0) {
        val processors = (0 until 64).filter { allowed.value shr it and 1uL == 1uL }
        println("this process may run on ${processors.size} of ${present.value.countOneBits()} processors: $processors")
    }
}
