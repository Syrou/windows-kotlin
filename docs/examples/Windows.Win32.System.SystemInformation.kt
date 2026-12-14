@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.system.systeminformation.*

fun main() = memScoped {
    val system = alloc<SYSTEM_INFO>()
    GetSystemInfo(system.ptr)
    val memory = alloc<MEMORYSTATUSEX> { dwLength = sizeOf<MEMORYSTATUSEX>().toUInt() }
    GlobalMemoryStatusEx(memory.ptr)
    println("${system.dwNumberOfProcessors} processors, ${system.dwPageSize} byte pages")
    println("${memory.ullTotalPhys shr 20} MB of memory, ${memory.dwMemoryLoad}% in use")
}
