@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.system.com.CoTaskMemFree
import windows.win32.ui.shell.FOLDERID_Documents
import windows.win32.ui.shell.SHGetKnownFolderPath

fun main() = memScoped {
    val path = alloc<CPointerVar<UShortVar>>()
    if (SHGetKnownFolderPath(FOLDERID_Documents.ptr, 0u, null, path.ptr) == 0) {
        println("documents are kept in ${path.value!!.toKString()}")
    }
    CoTaskMemFree(path.value)
}
