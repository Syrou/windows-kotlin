@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.foundation.CloseHandle
import windows.win32.foundation.GetLastError
import windows.win32.foundation.INVALID_HANDLE_VALUE
import windows.win32.storage.filesystem.CreateFileW
import windows.win32.storage.filesystem.FILE_SHARE_READ
import windows.win32.storage.filesystem.FILE_SHARE_WRITE
import windows.win32.storage.filesystem.OPEN_EXISTING
import windows.win32.system.io.DeviceIoControl
import windows.win32.system.ioctl.DEVICE_SEEK_PENALTY_DESCRIPTOR
import windows.win32.system.ioctl.IOCTL_STORAGE_QUERY_PROPERTY
import windows.win32.system.ioctl.PropertyStandardQuery
import windows.win32.system.ioctl.STORAGE_PROPERTY_QUERY
import windows.win32.system.ioctl.StorageDeviceSeekPenaltyProperty

fun main() = memScoped {
    val drive = CreateFileW("""\\.\C:""".wcstr, 0u, FILE_SHARE_READ or FILE_SHARE_WRITE, null, OPEN_EXISTING, 0u, null)
    if (drive == INVALID_HANDLE_VALUE) {
        println("cannot open drive C:, error ${GetLastError()}")
        return@memScoped
    }
    val query = alloc<STORAGE_PROPERTY_QUERY>()
    query.PropertyId = StorageDeviceSeekPenaltyProperty
    query.QueryType = PropertyStandardQuery
    val answer = alloc<DEVICE_SEEK_PENALTY_DESCRIPTOR>()
    val size = alloc<UIntVar>()
    val asked = DeviceIoControl(
        drive, IOCTL_STORAGE_QUERY_PROPERTY,
        query.ptr, sizeOf<STORAGE_PROPERTY_QUERY>().toUInt(),
        answer.ptr, sizeOf<DEVICE_SEEK_PENALTY_DESCRIPTOR>().toUInt(),
        size.ptr, null,
    )
    val error = GetLastError()
    CloseHandle(drive)
    when {
        asked == 0 -> println("drive C: did not answer, error $error")
        answer.IncursSeekPenalty.toInt() == 0 -> println("drive C: is a solid-state drive")
        else -> println("drive C: is a spinning disk")
    }
}
