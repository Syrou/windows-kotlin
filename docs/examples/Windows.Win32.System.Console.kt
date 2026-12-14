@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.system.console.ENABLE_ECHO_INPUT
import windows.win32.system.console.GetConsoleMode
import windows.win32.system.console.GetStdHandle
import windows.win32.system.console.STD_INPUT_HANDLE
import windows.win32.system.console.SetConsoleMode

fun main() {
    print("password: ")
    val password = readHidden()
    println()
    println(if (password.length < 12) "too short, use at least 12 characters" else "long enough")
}

fun readHidden(): String = memScoped {
    val input = GetStdHandle(STD_INPUT_HANDLE)
    val mode = alloc<UIntVar>()
    if (GetConsoleMode(input, mode.ptr) == 0) return readlnOrNull().orEmpty()
    SetConsoleMode(input, mode.value and ENABLE_ECHO_INPUT.inv())
    try {
        readlnOrNull().orEmpty()
    } finally {
        SetConsoleMode(input, mode.value)
    }
}
