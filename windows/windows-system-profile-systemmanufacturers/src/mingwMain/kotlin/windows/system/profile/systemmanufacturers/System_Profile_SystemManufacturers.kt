@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.profile.systemmanufacturers

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIOemSupportInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOemSupportInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOemSupportInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OemSupportInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val supportLink: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOemSupportInfo_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val supportAppLink: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOemSupportInfo_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val supportProvider: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOemSupportInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d2eae55u, 0x87efu, 0x4266u, 0x86d0c4afbeb29bb9uL)
    }
}

private fun abiISmbiosInformationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmbiosInformation(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val serialNumber: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmbiosInformationStatics_6(factory("Windows.System.Profile.SystemManufacturers.SmbiosInformation", guidOf(0x80cca7cu, 0x637cu, 0x48c4u, 0xb728f9273812db8euL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiISystemSupportDeviceInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemSupportDeviceInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemSupportDeviceInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemSupportDeviceInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemSupportDeviceInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemSupportDeviceInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemSupportDeviceInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemSupportDeviceInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val operatingSystem: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemSupportDeviceInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val friendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemSupportDeviceInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val systemManufacturer: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemSupportDeviceInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val systemProductName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemSupportDeviceInfo_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val systemSku: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemSupportDeviceInfo_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val systemHardwareVersion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemSupportDeviceInfo_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val systemFirmwareVersion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemSupportDeviceInfo_12(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5880b99u, 0x8247u, 0x441bu, 0xa996a1784bab79a8uL)
    }
}

private fun abiISystemSupportInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemSupportInfoStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemSupportInfoStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemSupportInfo(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val localSystemEdition: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemSupportInfoStatics_6(factory("Windows.System.Profile.SystemManufacturers.SystemSupportInfo", guidOf(0xef750974u, 0xc422u, 0x45d7u, 0xa44d5c1c0043a2b3uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val oemSupportInfo: windows.system.profile.systemmanufacturers.OemSupportInfo? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemSupportInfoStatics_7(factory("Windows.System.Profile.SystemManufacturers.SystemSupportInfo", guidOf(0xef750974u, 0xc422u, 0x45d7u, 0xa44d5c1c0043a2b3uL)), out.ptr))
            out.value?.let { windows.system.profile.systemmanufacturers.OemSupportInfo(it) }
        }
    
        val localDeviceInfo: windows.system.profile.systemmanufacturers.SystemSupportDeviceInfo? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemSupportInfoStatics2_6(factory("Windows.System.Profile.SystemManufacturers.SystemSupportInfo", guidOf(0x33f349a4u, 0x3fa1u, 0x4986u, 0xaa4b057420455e6duL)), out.ptr))
            out.value?.let { windows.system.profile.systemmanufacturers.SystemSupportDeviceInfo(it) }
        }
    
    }
}

