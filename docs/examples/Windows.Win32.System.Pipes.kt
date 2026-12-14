@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.foundation.CloseHandle
import windows.win32.foundation.GetLastError
import windows.win32.storage.filesystem.ReadFile
import windows.win32.storage.filesystem.WriteFile
import windows.win32.system.pipes.CreatePipe

fun main() = memScoped {
    val reader = alloc<COpaquePointerVar>()
    val writer = alloc<COpaquePointerVar>()
    if (CreatePipe(reader.ptr, writer.ptr, null, 0u) == 0) {
        println("cannot create a pipe, error ${GetLastError()}")
        return@memScoped
    }
    val message = "sent down an anonymous pipe".encodeToByteArray()
    val count = alloc<UIntVar>()
    if (WriteFile(writer.value, message.toCValues(), message.size.toUInt(), count.ptr, null) == 0) {
        println("cannot write to the pipe, error ${GetLastError()}")
    }
    CloseHandle(writer.value)
    val buffer = allocArray<ByteVar>(256)
    val received = StringBuilder()
    while (ReadFile(reader.value, buffer, 256u, count.ptr, null) != 0 && count.value > 0u) {
        received.append(buffer.readBytes(count.value.toInt()).decodeToString())
    }
    CloseHandle(reader.value)
    println("read back: $received")
}
