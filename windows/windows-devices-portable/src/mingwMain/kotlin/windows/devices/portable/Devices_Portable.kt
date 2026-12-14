@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.portable

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIServiceDeviceStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ServiceDevice(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getDeviceSelector(serviceType: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIServiceDeviceStatics_6(factory("Windows.Devices.Portable.ServiceDevice", guidOf(0xa88214e1u, 0x59c7u, 0x4a20u, 0xaba69f6707937230uL)), serviceType, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

object ServiceDeviceType {
    const val CalendarService: Int = 0
    const val ContactsService: Int = 1
    const val DeviceStatusService: Int = 2
    const val NotesService: Int = 3
    const val RingtonesService: Int = 4
    const val SmsService: Int = 5
    const val TasksService: Int = 6
}

private fun abiIStorageDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageDevice(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun fromId(deviceId: String): windows.storage.StorageFolder? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageDeviceStatics_6(factory("Windows.Devices.Portable.StorageDevice", guidOf(0x5ece44eeu, 0x1b23u, 0x4dd2u, 0x8652bc164f003128uL)), h0, out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageDeviceStatics_7(factory("Windows.Devices.Portable.StorageDevice", guidOf(0x5ece44eeu, 0x1b23u, 0x4dd2u, 0x8652bc164f003128uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

