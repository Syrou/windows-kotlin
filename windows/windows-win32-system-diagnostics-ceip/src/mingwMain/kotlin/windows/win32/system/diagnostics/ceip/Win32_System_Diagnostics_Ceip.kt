@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.diagnostics.ceip

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

fun CeipIsOptedIn(): Int = proc(procs, 0, "KERNEL32.dll", "CeipIsOptedIn").toCPointer<CFunction<() -> Int>>()!!()

