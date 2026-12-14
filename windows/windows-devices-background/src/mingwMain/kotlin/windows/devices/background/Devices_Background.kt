@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.background

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDeviceServicingDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceServicingDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceServicingDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeviceServicingDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceServicingDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val arguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceServicingDetails_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val expectedDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDeviceServicingDetails_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4aabee29u, 0x2344u, 0x4ac4u, 0x85274a8ef6905645uL)
    }
}

private fun abiIDeviceUseDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceUseDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeviceUseDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceUseDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val arguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceUseDetails_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d565141u, 0x557eu, 0x4154u, 0xb994e4f7a11fb323uL)
    }
}

