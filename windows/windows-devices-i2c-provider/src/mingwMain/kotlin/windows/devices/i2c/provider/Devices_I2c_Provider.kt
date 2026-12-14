@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.i2c.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiII2cControllerProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class II2cControllerProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeviceProvider(settings: windows.devices.i2c.provider.ProviderI2cConnectionSettings?): windows.devices.i2c.provider.II2cDeviceProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiII2cControllerProvider_6(ptr, settings?.ptr, out.ptr))
        out.value?.let { windows.devices.i2c.provider.II2cDeviceProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61c2bb82u, 0x4510u, 0x4163u, 0xa87c4e15a9558980uL)
    }
}

private fun abiII2cDeviceProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class II2cDeviceProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiII2cDeviceProvider_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad342654u, 0x57e8u, 0x453eu, 0x8329d1e447d103a9uL)
    }
}

val IID_IAsyncOperation_IVectorView_II2cControllerProvider: CValue<GUID> get() = guidOf(0x5fe77838u, 0x1125u, 0x5b2cu, 0xa281e06a3dfbb76euL)

private fun abiII2cProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_6212(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_6213(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_II2cControllerProvider(ptr: COpaquePointer) : ComVector<windows.devices.i2c.provider.II2cControllerProvider?>(ptr) {
    override operator fun get(index: UInt): windows.devices.i2c.provider.II2cControllerProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6212(ptr, index, out.ptr))
        out.value?.let { windows.devices.i2c.provider.II2cControllerProvider(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6213(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x511f8a39u, 0x98cau, 0x550du, 0xaf251df2c1193c01uL)
    }
}

class II2cProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getControllersAsync(): windows.devices.i2c.provider.IVectorView_II2cControllerProvider? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiII2cProvider_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x771e22edu, 0xda9eu, 0x50beu, 0xb730a3bada6bfb25uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.i2c.provider.IVectorView_II2cControllerProvider(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f13083eu, 0xbf62u, 0x4fe2u, 0xa95af08999669818uL)
    }
}

object ProviderI2cBusSpeed {
    const val StandardMode: Int = 0
    const val FastMode: Int = 1
}

private fun abiIProviderI2cConnectionSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProviderI2cConnectionSettings_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIProviderI2cConnectionSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProviderI2cConnectionSettings_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIProviderI2cConnectionSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProviderI2cConnectionSettings_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ProviderI2cConnectionSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var slaveAddress: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIProviderI2cConnectionSettings_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIProviderI2cConnectionSettings_7(ptr, value))
        }
    var busSpeed: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIProviderI2cConnectionSettings_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIProviderI2cConnectionSettings_9(ptr, value))
        }
    var sharingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIProviderI2cConnectionSettings_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIProviderI2cConnectionSettings_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9db4e34u, 0xe510u, 0x44b7u, 0x809df2f85b555339uL)
    }
}

object ProviderI2cSharingMode {
    const val Exclusive: Int = 0
    const val Shared: Int = 1
}

data class ProviderI2cTransferResult(val status: Int, val bytesTransferred: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = status
        fieldAt<UIntVar>(memory, 4L).value = bytesTransferred
    }

    companion object {
        fun read(memory: COpaquePointer): ProviderI2cTransferResult = ProviderI2cTransferResult(fieldAt<IntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value)
    }
}

object ProviderI2cTransferStatus {
    const val FullTransfer: Int = 0
    const val PartialTransfer: Int = 1
    const val SlaveAddressNotAcknowledged: Int = 2
}

