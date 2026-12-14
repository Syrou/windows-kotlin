@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.spi.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISpiControllerProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ISpiControllerProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeviceProvider(settings: windows.devices.spi.provider.ProviderSpiConnectionSettings?): windows.devices.spi.provider.ISpiDeviceProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpiControllerProvider_6(ptr, settings?.ptr, out.ptr))
        out.value?.let { windows.devices.spi.provider.ISpiDeviceProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1686504u, 0x2ceu, 0x4226u, 0xa3854f11fb04b41buL)
    }
}

private fun abiISpiDeviceProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpiDeviceProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISpiDeviceProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpiDeviceProvider_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val connectionSettings: windows.devices.spi.provider.ProviderSpiConnectionSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpiDeviceProvider_7(ptr, out.ptr))
        out.value?.let { windows.devices.spi.provider.ProviderSpiConnectionSettings(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1c3443u, 0x304bu, 0x405cu, 0xb4f7f5ab1074461euL)
    }
}

val IID_IAsyncOperation_IVectorView_ISpiControllerProvider: CValue<GUID> get() = guidOf(0xb3af3490u, 0xdedeu, 0x59d1u, 0xb5621f6be71ae139uL)

private fun abiISpiProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_8661(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_8662(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ISpiControllerProvider(ptr: COpaquePointer) : ComVector<windows.devices.spi.provider.ISpiControllerProvider?>(ptr) {
    override operator fun get(index: UInt): windows.devices.spi.provider.ISpiControllerProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8661(ptr, index, out.ptr))
        out.value?.let { windows.devices.spi.provider.ISpiControllerProvider(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8662(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96a4919bu, 0x3229u, 0x5e41u, 0x8b10c8198c44f10cuL)
    }
}

class ISpiProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getControllersAsync(): windows.devices.spi.provider.IVectorView_ISpiControllerProvider? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpiProvider_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe9e2ae03u, 0x42d6u, 0x5211u, 0xab52325e722e2611uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.spi.provider.IVectorView_ISpiControllerProvider(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96b461e2u, 0x77d4u, 0x48ceu, 0xaaa075715a8362cfuL)
    }
}

private fun abiIProviderSpiConnectionSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProviderSpiConnectionSettings_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIProviderSpiConnectionSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProviderSpiConnectionSettings_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIProviderSpiConnectionSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProviderSpiConnectionSettings_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIProviderSpiConnectionSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProviderSpiConnectionSettings_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIProviderSpiConnectionSettings_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProviderSpiConnectionSettings_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIProviderSpiConnectionSettingsFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ProviderSpiConnectionSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(chipSelectLine: Int) : this(newProviderSpiConnectionSettings0(chipSelectLine))
    var chipSelectLine: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIProviderSpiConnectionSettings_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIProviderSpiConnectionSettings_7(ptr, value))
        }
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIProviderSpiConnectionSettings_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIProviderSpiConnectionSettings_9(ptr, value))
        }
    var dataBitLength: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIProviderSpiConnectionSettings_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIProviderSpiConnectionSettings_11(ptr, value))
        }
    var clockFrequency: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIProviderSpiConnectionSettings_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIProviderSpiConnectionSettings_13(ptr, value))
        }
    var sharingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIProviderSpiConnectionSettings_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIProviderSpiConnectionSettings_15(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6034550u, 0xa542u, 0x4ec0u, 0x9601a4dd68f8697buL)
    }
}

private fun newProviderSpiConnectionSettings0(chipSelectLine: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIProviderSpiConnectionSettingsFactory_6(factory("Windows.Devices.Spi.Provider.ProviderSpiConnectionSettings", guidOf(0x66456b5au, 0xc79u, 0x43e3u, 0x9f3ce59780ac18fauL)), chipSelectLine, out.ptr))
    out.value!!
}

object ProviderSpiMode {
    const val Mode0: Int = 0
    const val Mode1: Int = 1
    const val Mode2: Int = 2
    const val Mode3: Int = 3
}

object ProviderSpiSharingMode {
    const val Exclusive: Int = 0
    const val Shared: Int = 1
}

