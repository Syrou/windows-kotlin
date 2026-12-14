@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.ULongVar
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.value
import kotlinx.cinterop.wcstr
import windows.win32.storage.filesystem.GetDiskFreeSpaceExW

fun main() = memScoped {
    val free = alloc<ULongVar>()
    val total = alloc<ULongVar>()
    if (GetDiskFreeSpaceExW("C:\\".wcstr, free.ptr, total.ptr, null) != 0) {
        println("C: has ${free.value shr 30} GB free of ${total.value shr 30} GB")
    } else {
        println("C: could not be read")
    }
}
