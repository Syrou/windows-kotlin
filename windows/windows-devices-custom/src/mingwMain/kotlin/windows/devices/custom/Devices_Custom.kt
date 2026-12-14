@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.custom

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICustomDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_UInt32: CValue<GUID> get() = guidOf(0xef60385fu, 0xbe78u, 0x584bu, 0xaaef7829ada2b0deuL)

private fun abiICustomDevice_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiICustomDevice_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IAsyncOperation_CustomDevice: CValue<GUID> get() = guidOf(0x2a6344aau, 0x568u, 0x548eu, 0xa1a2b6bb451d228cuL)

private fun abiICustomDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

class CustomDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val inputStream: windows.storage.streams.IInputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomDevice_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    val outputStream: windows.storage.streams.IOutputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomDevice_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    suspend fun sendIOControlAsync(ioControlCode: Inspectable?, inputBuffer: Inspectable?, outputBuffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = ioControlCode?.let { query(it.ptr, guidOf(0xe9559e7u, 0x60c8u, 0x4375u, 0xa7617f8808066c60uL)) }
            val q1 = inputBuffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q2 = outputBuffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICustomDevice_8(ptr, q0, q1, q2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun trySendIOControlAsync(ioControlCode: Inspectable?, inputBuffer: Inspectable?, outputBuffer: Inspectable?): Boolean {
        val operation = memScoped {
            val q0 = ioControlCode?.let { query(it.ptr, guidOf(0xe9559e7u, 0x60c8u, 0x4375u, 0xa7617f8808066c60uL)) }
            val q1 = inputBuffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q2 = outputBuffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICustomDevice_9(ptr, q0, q1, q2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd30251fu, 0xc48bu, 0x43bdu, 0xbcb1dec88f15143euL)
        suspend fun fromIdAsync(deviceId: String, desiredAccess: Int, sharingMode: Int): windows.devices.custom.CustomDevice? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICustomDeviceStatics_7(factory("Windows.Devices.Custom.CustomDevice", guidOf(0xc8220312u, 0xef4cu, 0x46b1u, 0xa58eeeb308dc8917uL)), h0, desiredAccess, sharingMode, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x1fdd39b0u, 0xe0e5u, 0x5c59u, 0xb27da549b1075ce9uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.custom.CustomDevice(it) }
                }
            }
        }
    
    }
}

object DeviceAccessMode {
    const val Read: Int = 0
    const val Write: Int = 1
    const val ReadWrite: Int = 2
}

object DeviceSharingMode {
    const val Shared: Int = 0
    const val Exclusive: Int = 1
}

private fun abiIIOControlCode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIOControlCode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIOControlCode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIOControlCode_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIOControlCode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIOControlCode(ptr: COpaquePointer) : Inspectable(ptr) {
    val accessMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIOControlCode_6(ptr, out.ptr))
        out.value
    }
    val bufferingMethod: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIOControlCode_7(ptr, out.ptr))
        out.value
    }
    val function: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIIOControlCode_8(ptr, out.ptr))
        out.value
    }
    val deviceType: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIIOControlCode_9(ptr, out.ptr))
        out.value
    }
    val controlCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIOControlCode_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9559e7u, 0x60c8u, 0x4375u, 0xa7617f8808066c60uL)
    }
}

object IOControlAccessMode {
    const val Any: Int = 0
    const val Read: Int = 1
    const val Write: Int = 2
    const val ReadWrite: Int = 3
}

object IOControlBufferingMethod {
    const val Buffered: Int = 0
    const val DirectInput: Int = 1
    const val DirectOutput: Int = 2
    const val Neither: Int = 3
}

private fun abiIIOControlCodeFactory_6(self: COpaquePointer?, a0: UShort, a1: UShort, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3, address(a4))

class IOControlCode(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(deviceType: UShort, function: UShort, accessMode: Int, bufferingMethod: Int) : this(newIOControlCode0(deviceType, function, accessMode, bufferingMethod))
    val accessMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIOControlCode_6(ptr, out.ptr))
        out.value
    }
    val bufferingMethod: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIOControlCode_7(ptr, out.ptr))
        out.value
    }
    val function: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIIOControlCode_8(ptr, out.ptr))
        out.value
    }
    val deviceType: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIIOControlCode_9(ptr, out.ptr))
        out.value
    }
    val controlCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIOControlCode_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9559e7u, 0x60c8u, 0x4375u, 0xa7617f8808066c60uL)
    }
}

private fun newIOControlCode0(deviceType: UShort, function: UShort, accessMode: Int, bufferingMethod: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIIOControlCodeFactory_6(factory("Windows.Devices.Custom.IOControlCode", guidOf(0x856a7cf0u, 0x4c11u, 0x44aeu, 0xafc6b8d4a212788fuL)), deviceType, function, accessMode, bufferingMethod, out.ptr))
    out.value!!
}

private fun abiIKnownDeviceTypesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownDeviceTypes(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val unknown: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownDeviceTypesStatics_6(factory("Windows.Devices.Custom.KnownDeviceTypes", guidOf(0xee5479c2u, 0x5448u, 0x45dau, 0xad1b24948c239094uL)), out.ptr))
            out.value
        }
    
    }
}

