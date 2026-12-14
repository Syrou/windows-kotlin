@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.system.memory.*

fun main() {
    memScoped {
        val size = 4096uL
        val page = VirtualAlloc(null, size, MEM_COMMIT or MEM_RESERVE, PAGE_READWRITE)!!.reinterpret<ByteVar>()
        "settings loaded".encodeToByteArray().forEachIndexed { i, b -> page[i] = b }
        val previous = alloc<UIntVar>()
        VirtualProtect(page, size, PAGE_READONLY, previous.ptr)
        println("${page.toKString()}, the page is read-only now")
        VirtualFree(page, 0u, MEM_RELEASE)
    }
}
