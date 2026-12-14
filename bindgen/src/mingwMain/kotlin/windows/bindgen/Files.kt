@file:OptIn(ExperimentalForeignApi::class)

package windows.bindgen

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.UShortVar
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.alloc
import kotlinx.cinterop.allocArray
import kotlinx.cinterop.convert
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.toKString
import kotlinx.cinterop.usePinned
import kotlinx.cinterop.value
import platform.windows.CREATE_ALWAYS
import platform.windows.CloseHandle
import platform.windows.CreateDirectoryW
import platform.windows.CreateFileW
import platform.windows.DWORDVar
import platform.windows.ERROR_PATH_NOT_FOUND
import platform.windows.FILE_ATTRIBUTE_NORMAL
import platform.windows.FILE_SHARE_READ
import platform.windows.FindClose
import platform.windows.FindFirstFileW
import platform.windows.FindNextFileW
import platform.windows.GENERIC_READ
import platform.windows.GENERIC_WRITE
import platform.windows.GetFileSizeEx
import platform.windows.GetFullPathNameW
import platform.windows.GetLastError
import platform.windows.HANDLE
import platform.windows.INVALID_HANDLE_VALUE
import platform.windows.LARGE_INTEGER
import platform.windows.OPEN_EXISTING
import platform.windows.ReadFile
import platform.windows.WIN32_FIND_DATAW
import platform.windows.WriteFile

fun list(dir: String): List<String>? = memScoped {
    val found = alloc<WIN32_FIND_DATAW>()
    val search = FindFirstFileW(longPath(dir) + "\\*", found.ptr)
    if (search == INVALID_HANDLE_VALUE) return null
    val names = ArrayList<String>()
    do {
        val name = found.cFileName.toKString()
        if (name != "." && name != "..") names.add(name)
    } while (FindNextFileW(search, found.ptr) != 0)
    FindClose(search)
    names.sorted()
}

fun readBytes(path: String): ByteArray {
    val file = CreateFileW(longPath(path), GENERIC_READ.convert(), FILE_SHARE_READ.convert(), null, OPEN_EXISTING.convert(), FILE_ATTRIBUTE_NORMAL.convert(), null)
    if (file == INVALID_HANDLE_VALUE) throw IllegalArgumentException("$path cannot be opened")
    val bytes = try {
        readAll(file)
    } finally {
        CloseHandle(file)
    }
    return bytes ?: throw IllegalArgumentException("$path cannot be read")
}

private fun readAll(file: HANDLE?): ByteArray? = memScoped {
    val size = alloc<LARGE_INTEGER>()
    val got = alloc<DWORDVar>()
    if (GetFileSizeEx(file, size.ptr) == 0 || size.QuadPart !in 0..Int.MAX_VALUE.toLong()) return null
    val bytes = ByteArray(size.QuadPart.toInt())
    var at = 0
    bytes.usePinned { pinned ->
        while (at < bytes.size) {
            if (ReadFile(file, pinned.addressOf(at), (bytes.size - at).convert(), got.ptr, null) == 0 || got.value == 0u) return null
            at += got.value.toInt()
        }
    }
    bytes
}

fun writeText(path: String, text: String) {
    val full = longPath(path)
    makeParents(full)
    val file = CreateFileW(full, GENERIC_WRITE.convert(), 0u, null, CREATE_ALWAYS.convert(), FILE_ATTRIBUTE_NORMAL.convert(), null)
    if (file == INVALID_HANDLE_VALUE) throw IllegalArgumentException("$path cannot be written")
    val written = writeAll(file, text.encodeToByteArray())
    if (CloseHandle(file) == 0 || !written) throw IllegalArgumentException("$path cannot be written")
}

private fun writeAll(file: HANDLE?, bytes: ByteArray): Boolean = memScoped {
    val put = alloc<DWORDVar>()
    var at = 0
    bytes.usePinned { pinned ->
        while (at < bytes.size) {
            if (WriteFile(file, pinned.addressOf(at), (bytes.size - at).convert(), put.ptr, null) == 0 || put.value == 0u) return false
            at += put.value.toInt()
        }
    }
    true
}

private fun makeParents(full: String) {
    val parent = full.substringBeforeLast('\\')
    if (parent.length == full.length) return
    if (CreateDirectoryW(parent, null) == 0 && GetLastError() == ERROR_PATH_NOT_FOUND.convert<UInt>()) {
        makeParents(parent)
        CreateDirectoryW(parent, null)
    }
}

private fun longPath(path: String): String {
    val full = memScoped {
        val size = GetFullPathNameW(path, 0u, null, null)
        if (size == 0u) throw IllegalArgumentException("$path is not a path")
        val buffer = allocArray<UShortVar>(size.toInt())
        if (GetFullPathNameW(path, size, buffer, null) !in 1u until size) throw IllegalArgumentException("$path is not a path")
        buffer.toKString()
    }
    return when {
        full.startsWith("\\\\?\\") -> full
        full.startsWith("\\\\") -> "\\\\?\\UNC\\" + full.drop(2)
        else -> "\\\\?\\" + full
    }
}
