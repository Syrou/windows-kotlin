@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.foundation.ERROR_ACCESS_DENIED
import windows.win32.foundation.ERROR_FILE_NOT_FOUND
import windows.win32.foundation.ERROR_SHARING_VIOLATION
import windows.win32.foundation.LocalFree
import windows.win32.system.diagnostics.debug.FORMAT_MESSAGE_ALLOCATE_BUFFER
import windows.win32.system.diagnostics.debug.FORMAT_MESSAGE_FROM_SYSTEM
import windows.win32.system.diagnostics.debug.FORMAT_MESSAGE_IGNORE_INSERTS
import windows.win32.system.diagnostics.debug.FormatMessageW

fun main() {
    for (code in listOf(ERROR_FILE_NOT_FOUND, ERROR_ACCESS_DENIED, ERROR_SHARING_VIOLATION)) {
        println("error $code: ${describe(code)}")
    }
}

fun describe(code: UInt): String = memScoped {
    val text = alloc<CPointerVar<UShortVar>>()
    val flags = FORMAT_MESSAGE_ALLOCATE_BUFFER or FORMAT_MESSAGE_FROM_SYSTEM or FORMAT_MESSAGE_IGNORE_INSERTS
    if (FormatMessageW(flags, null, code, 0u, text.ptr, 0u, null) == 0u) return "no message for this code"
    val message = text.value!!.toKString().trimEnd()
    LocalFree(text.value)
    message
}
