@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.ExperimentalForeignApi
import windows.win32.foundation.CloseHandle
import windows.win32.foundation.ERROR_INVALID_HANDLE
import windows.win32.foundation.GetLastError

fun main() {
    if (CloseHandle(null) == 0) {
        val error = GetLastError()
        val reason = if (error == ERROR_INVALID_HANDLE) "the handle is not valid" else "error $error"
        println("CloseHandle failed: $reason")
    }
}
