@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.graphics.gdi.EnumDisplayMonitors
import windows.win32.graphics.gdi.GetMonitorInfoW
import windows.win32.graphics.gdi.MONITORINFOEXW

fun main() {
    if (EnumDisplayMonitors(null, null, staticCFunction(::describe), 0) == 0) println("cannot list the monitors")
}

fun describe(monitor: COpaquePointer?, context: COpaquePointer?, bounds: COpaquePointer?, data: Long): Int = memScoped {
    val info = alloc<MONITORINFOEXW>()
    info.monitorInfo.cbSize = sizeOf<MONITORINFOEXW>().toUInt()
    if (GetMonitorInfoW(monitor, info.ptr) != 0) {
        val screen = info.monitorInfo.rcMonitor
        val work = info.monitorInfo.rcWork
        print("${info.szDevice.toKString()}: ${screen.right - screen.left} x ${screen.bottom - screen.top}")
        println(", work area ${work.right - work.left} x ${work.bottom - work.top} at ${work.left}, ${work.top}")
    }
    1
}
