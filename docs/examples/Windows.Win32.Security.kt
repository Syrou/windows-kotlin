@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.foundation.CloseHandle
import windows.win32.foundation.GetLastError
import windows.win32.security.GetTokenInformation
import windows.win32.security.TOKEN_ELEVATION
import windows.win32.security.TOKEN_QUERY
import windows.win32.security.TokenElevation
import windows.win32.system.threading.GetCurrentProcess
import windows.win32.system.threading.OpenProcessToken

fun main() = memScoped {
    val token = alloc<COpaquePointerVar>()
    if (OpenProcessToken(GetCurrentProcess(), TOKEN_QUERY, token.ptr) == 0) {
        println("cannot open this process's token, error ${GetLastError()}")
        return@memScoped
    }
    val elevation = alloc<TOKEN_ELEVATION>()
    val size = alloc<UIntVar>()
    val read = GetTokenInformation(token.value, TokenElevation, elevation.ptr, sizeOf<TOKEN_ELEVATION>().toUInt(), size.ptr)
    CloseHandle(token.value)
    when {
        read == 0 -> println("cannot read this process's token, error ${GetLastError()}")
        elevation.TokenIsElevated != 0u -> println("running as administrator")
        else -> println("running without administrator rights")
    }
}
