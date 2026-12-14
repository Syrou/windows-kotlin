@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.foundation.FreeLibrary
import windows.win32.system.libraryloader.GetProcAddress
import windows.win32.system.libraryloader.LOAD_LIBRARY_SEARCH_SYSTEM32
import windows.win32.system.libraryloader.LoadLibraryExW

const val VULKAN_1_0 = 0x400000u

fun main() {
    val vulkan = LoadLibraryExW("vulkan-1.dll".wcstr, null, LOAD_LIBRARY_SEARCH_SYSTEM32)
    if (vulkan == null) {
        println("Vulkan is not installed")
        return
    }
    val version = memScoped {
        val enumerate = GetProcAddress(vulkan, "vkEnumerateInstanceVersion".cstr)?.reinterpret<CFunction<(CPointer<UIntVar>) -> Int>>()
        val found = alloc<UIntVar>()
        if (enumerate == null || enumerate(found.ptr) != 0) VULKAN_1_0 else found.value
    }
    FreeLibrary(vulkan)
    println("Vulkan ${version shr 22 and 0x7fu}.${version shr 12 and 0x3ffu}.${version and 0xfffu}")
}
