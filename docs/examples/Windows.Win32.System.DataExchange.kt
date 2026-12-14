@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.foundation.GlobalFree
import windows.win32.system.dataexchange.CloseClipboard
import windows.win32.system.dataexchange.EmptyClipboard
import windows.win32.system.dataexchange.OpenClipboard
import windows.win32.system.dataexchange.SetClipboardData
import windows.win32.system.memory.GMEM_MOVEABLE
import windows.win32.system.memory.GlobalAlloc
import windows.win32.system.memory.GlobalLock
import windows.win32.system.memory.GlobalUnlock
import windows.win32.system.ole.CF_UNICODETEXT
import windows.win32.system.threading.Sleep
import windows.win32.ui.windowsandmessaging.CreateWindowExW
import windows.win32.ui.windowsandmessaging.DestroyWindow
import windows.win32.ui.windowsandmessaging.HWND_MESSAGE

fun main() {
    val text = "Tracking number 1Z 999 AA1 01 2345 6784"
    println(if (copyToClipboard(text)) "copied: $text" else "the clipboard stayed busy, nothing was copied")
}

fun copyToClipboard(text: String): Boolean {
    val owner = CreateWindowExW(0u, "STATIC".wcstr, null, 0u, 0, 0, 0, 0, HWND_MESSAGE, null, null, null) ?: return false
    val chars = text.wcstr
    val memory = GlobalAlloc(GMEM_MOVEABLE, chars.size.toULong())
    var placed = false
    if (memory != null) {
        val target = GlobalLock(memory)
        if (target != null) {
            chars.place(target.reinterpret())
            GlobalUnlock(memory)
            placed = setText(owner, memory)
        }
        if (!placed) GlobalFree(memory)
    }
    DestroyWindow(owner)
    return placed
}

fun setText(owner: COpaquePointer, memory: COpaquePointer): Boolean {
    repeat(10) {
        if (OpenClipboard(owner) != 0) {
            EmptyClipboard()
            val placed = SetClipboardData(CF_UNICODETEXT.toUInt(), memory) != null
            CloseClipboard()
            return placed
        }
        Sleep(20u)
    }
    return false
}
