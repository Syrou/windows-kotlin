@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.foundation.ERROR_SUCCESS
import windows.win32.system.registry.HKEY_LOCAL_MACHINE
import windows.win32.system.registry.RRF_RT_REG_SZ
import windows.win32.system.registry.RegGetValueW

const val CURRENT_VERSION = """SOFTWARE\Microsoft\Windows NT\CurrentVersion"""

fun main() {
    val product = readText("ProductName")
    val build = readText("CurrentBuild")
    if (product == null || build == null) {
        println("cannot read the Windows version from the registry")
    } else {
        println("$product, build $build")
    }
}

fun readText(name: String): String? = memScoped {
    val size = alloc<UIntVar>()
    if (RegGetValueW(HKEY_LOCAL_MACHINE, CURRENT_VERSION.wcstr, name.wcstr, RRF_RT_REG_SZ, null, null, size.ptr) != ERROR_SUCCESS) return null
    val text = allocArray<UShortVar>((size.value / 2u).toInt())
    if (RegGetValueW(HKEY_LOCAL_MACHINE, CURRENT_VERSION.wcstr, name.wcstr, RRF_RT_REG_SZ, null, text, size.ptr) != ERROR_SUCCESS) return null
    text.toKString()
}
