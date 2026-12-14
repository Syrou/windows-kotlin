@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.graphics.gdi.GetMonitorInfoW
import windows.win32.graphics.gdi.MONITORINFO
import windows.win32.graphics.gdi.MONITOR_DEFAULTTOPRIMARY
import windows.win32.graphics.gdi.MonitorFromPoint
import windows.win32.ui.hidpi.DPI_AWARENESS_CONTEXT_PER_MONITOR_AWARE_V2
import windows.win32.ui.hidpi.GetDpiForMonitor
import windows.win32.ui.hidpi.MDT_EFFECTIVE_DPI
import windows.win32.ui.hidpi.SetProcessDpiAwarenessContext

fun main() {
    val primary = MonitorFromPoint(cValue(), MONITOR_DEFAULTTOPRIMARY)
    println("before: the primary monitor is ${size(primary)}")
    if (SetProcessDpiAwarenessContext(DPI_AWARENESS_CONTEXT_PER_MONITOR_AWARE_V2) == 0) {
        println("cannot become per-monitor DPI aware")
        return
    }
    memScoped {
        val dpiX = alloc<UIntVar>()
        val dpiY = alloc<UIntVar>()
        if (GetDpiForMonitor(primary, MDT_EFFECTIVE_DPI, dpiX.ptr, dpiY.ptr) < 0) {
            println("cannot read the monitor's DPI")
            return
        }
        println("after: ${size(primary)} at ${dpiX.value} dpi, a scale of ${dpiX.value * 100u / 96u}%")
    }
}

fun size(monitor: COpaquePointer?): String = memScoped {
    val info = alloc<MONITORINFO> { cbSize = sizeOf<MONITORINFO>().toUInt() }
    check(GetMonitorInfoW(monitor, info.ptr) != 0) { "cannot read the monitor's size" }
    "${info.rcMonitor.right - info.rcMonitor.left} x ${info.rcMonitor.bottom - info.rcMonitor.top} pixels"
}
