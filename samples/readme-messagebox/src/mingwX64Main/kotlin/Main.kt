@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.wcstr
import windows.win32.ui.windowsandmessaging.MB_ICONINFORMATION
import windows.win32.ui.windowsandmessaging.MB_OK
import windows.win32.ui.windowsandmessaging.MessageBoxW

fun main() {
    MessageBoxW(null, "Hello from Kotlin Native".wcstr, "Kotlin for Windows".wcstr, MB_OK or MB_ICONINFORMATION)
}
