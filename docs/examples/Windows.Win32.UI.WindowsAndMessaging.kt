@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.foundation.GetLastError
import windows.win32.graphics.gdi.COLOR_WINDOW
import windows.win32.graphics.gdi.GetSysColorBrush
import windows.win32.system.libraryloader.GetModuleHandleW
import windows.win32.ui.windowsandmessaging.*

fun main() = memScoped {
    val instance = GetModuleHandleW(null)
    val name = "MainWindow".wcstr.ptr
    val type = alloc<WNDCLASSW>()
    type.lpfnWndProc = staticCFunction(::handle)
    type.hInstance = instance
    type.hCursor = LoadCursorW(null, IDC_ARROW)
    type.hbrBackground = GetSysColorBrush(COLOR_WINDOW)
    type.lpszClassName = name
    if (RegisterClassW(type.ptr).toInt() == 0) {
        println("cannot register the window class, error ${GetLastError()}")
        return@memScoped
    }
    val window = CreateWindowExW(0u, name, "Hello".wcstr.ptr, WS_OVERLAPPEDWINDOW, CW_USEDEFAULT, CW_USEDEFAULT, 800, 600, null, null, instance, null)
    if (window == null) {
        println("cannot create the window, error ${GetLastError()}")
        return@memScoped
    }
    ShowWindow(window, SW_SHOW)
    val message = alloc<MSG>()
    while (GetMessageW(message.ptr, null, 0u, 0u) > 0) {
        TranslateMessage(message.ptr)
        DispatchMessageW(message.ptr)
    }
}

fun handle(window: COpaquePointer?, message: UInt, wParam: ULong, lParam: Long): Long {
    if (message == WM_DESTROY) {
        PostQuitMessage(0)
        return 0
    }
    return DefWindowProcW(window, message, wParam, lParam)
}
