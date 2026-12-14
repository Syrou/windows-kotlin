@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.runtime.WindowsException
import windows.runtime.checkHresult
import windows.win32.foundation.ERROR_CANCELLED
import windows.win32.system.com.CLSCTX_INPROC_SERVER
import windows.win32.system.com.COINIT_APARTMENTTHREADED
import windows.win32.system.com.COINIT_DISABLE_OLE1DDE
import windows.win32.system.com.CoCreateInstance
import windows.win32.system.com.CoInitializeEx
import windows.win32.system.com.CoTaskMemFree
import windows.win32.system.com.CoUninitialize
import windows.win32.ui.shell.FileOpenDialog
import windows.win32.ui.shell.IFileOpenDialog
import windows.win32.ui.shell.IShellItem
import windows.win32.ui.shell.SIGDN_FILESYSPATH

val CANCELLED = (0x80070000u or ERROR_CANCELLED).toInt()

fun main() {
    if (CoInitializeEx(null, (COINIT_APARTMENTTHREADED or COINIT_DISABLE_OLE1DDE).toUInt()) < 0) {
        println("cannot start COM on this thread")
        return
    }
    try {
        println(chooseFile())
    } catch (e: WindowsException) {
        println(if (e.hresult == CANCELLED) "no file chosen" else "the file dialog failed: ${e.message}")
    }
    CoUninitialize()
}

fun chooseFile(): String = memScoped {
    val created = alloc<COpaquePointerVar>()
    checkHresult(CoCreateInstance(FileOpenDialog, null, CLSCTX_INPROC_SERVER, IFileOpenDialog.IID, created.ptr))
    val dialog = IFileOpenDialog(created.value!!)
    val chosen = alloc<COpaquePointerVar>()
    try {
        dialog.Show(null)
        dialog.GetResult(chosen.ptr)
    } finally {
        dialog.release()
    }
    val item = IShellItem(chosen.value!!)
    val path = alloc<CPointerVar<UShortVar>>()
    try {
        item.GetDisplayName(SIGDN_FILESYSPATH, path.ptr)
    } finally {
        item.release()
    }
    val text = path.value!!.toKString()
    CoTaskMemFree(path.value)
    text
}
