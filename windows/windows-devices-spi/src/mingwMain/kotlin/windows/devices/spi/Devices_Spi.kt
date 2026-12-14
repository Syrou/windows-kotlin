@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.spi

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISpiDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpiDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpiDeviceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_SpiDevice: CValue<GUID> get() = guidOf(0xfeb8466au, 0x878fu, 0x577bu, 0xbbca89575cfc56e4uL)

private fun abiISpiDeviceStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class ISpiDeviceStatics(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeviceSelector(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpiDeviceStatics_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getDeviceSelector(friendlyName: String): String = memScoped {
        val h0 = hstringOf(friendlyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpiDeviceStatics_7(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    fun getBusInfo(busId: String): windows.devices.spi.SpiBusInfo? = memScoped {
        val h0 = hstringOf(busId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpiDeviceStatics_8(ptr, h0, out.ptr))
        out.value?.let { windows.devices.spi.SpiBusInfo(it) }
    }
    suspend fun fromIdAsync(busId: String, settings: windows.devices.spi.SpiConnectionSettings?): windows.devices.spi.SpiDevice? {
        val operation = memScoped {
            val h0 = hstringOf(busId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpiDeviceStatics_9(ptr, h0, settings?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa88a28bau, 0x6966u, 0x55e7u, 0x8c817c65f74e39c0uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.spi.SpiDevice(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa278e559u, 0x5720u, 0x4d3fu, 0xbd9356f5ff5a5879uL)
    }
}

private fun abiISpiBusInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpiBusInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpiBusInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Int32: CValue<GUID> get() = guidOf(0x8d720cdfu, 0x3934u, 0x5d3fu, 0x9a5540e8063b086auL)

private fun abiIVectorView_1_6_8637(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_8638(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Int32(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_8637(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8638(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d720cdfu, 0x3934u, 0x5d3fu, 0x9a5540e8063b086auL)
    }
}

private fun abiISpiBusInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpiBusInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val chipSelectLineCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpiBusInfo_6(ptr, out.ptr))
        out.value
    }
    val minClockFrequency: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpiBusInfo_7(ptr, out.ptr))
        out.value
    }
    val maxClockFrequency: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpiBusInfo_8(ptr, out.ptr))
        out.value
    }
    val supportedDataBitLengths: windows.devices.spi.IVectorView_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpiBusInfo_9(ptr, out.ptr))
        out.value?.let { windows.devices.spi.IVectorView_Int32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9929444au, 0x54f2u, 0x48c6u, 0xb9529c32fc02c669uL)
    }
}

private fun abiISpiConnectionSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpiConnectionSettings_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpiConnectionSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpiConnectionSettings_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpiConnectionSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpiConnectionSettings_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpiConnectionSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpiConnectionSettings_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpiConnectionSettings_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpiConnectionSettings_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpiConnectionSettingsFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class SpiConnectionSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(chipSelectLine: Int) : this(newSpiConnectionSettings0(chipSelectLine))
    var chipSelectLine: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpiConnectionSettings_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpiConnectionSettings_7(ptr, value))
        }
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpiConnectionSettings_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpiConnectionSettings_9(ptr, value))
        }
    var dataBitLength: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpiConnectionSettings_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpiConnectionSettings_11(ptr, value))
        }
    var clockFrequency: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpiConnectionSettings_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpiConnectionSettings_13(ptr, value))
        }
    var sharingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpiConnectionSettings_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpiConnectionSettings_15(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5283a37fu, 0xf935u, 0x4b9fu, 0xa7a73a7890afa5ceuL)
    }
}

private fun newSpiConnectionSettings0(chipSelectLine: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISpiConnectionSettingsFactory_6(factory("Windows.Devices.Spi.SpiConnectionSettings", guidOf(0xff99081eu, 0x10c4u, 0x44b7u, 0x9feaa748b5a46f31uL)), chipSelectLine, out.ptr))
    out.value!!
}

private fun abiISpiController_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_SpiController: CValue<GUID> get() = guidOf(0xb6b0df6fu, 0xc097u, 0x5844u, 0x93bd7821998fdb8euL)

private fun abiISpiControllerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_SpiController: CValue<GUID> get() = guidOf(0x89624331u, 0xf802u, 0x56f7u, 0x9b3317c616ecbcfauL)

private fun abiISpiControllerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVectorView_SpiController(ptr: COpaquePointer) : ComVector<windows.devices.spi.SpiController?>(ptr) {
    override operator fun get(index: UInt): windows.devices.spi.SpiController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8637(ptr, index, out.ptr))
        out.value?.let { windows.devices.spi.SpiController(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8638(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35fec489u, 0x44a2u, 0x5543u, 0x8a0cb52e2f9cf87cuL)
    }
}

class SpiController(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDevice(settings: windows.devices.spi.SpiConnectionSettings?): windows.devices.spi.SpiDevice? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpiController_6(ptr, settings?.ptr, out.ptr))
        out.value?.let { windows.devices.spi.SpiDevice(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8d3c829u, 0x9895u, 0x4159u, 0xa9348741f1ee6d27uL)
        suspend fun getDefaultAsync(): windows.devices.spi.SpiController? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISpiControllerStatics_6(factory("Windows.Devices.Spi.SpiController", guidOf(0xd5229e2u, 0x138bu, 0x4e48u, 0xb9644f2f79b9c5a2uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5e94d949u, 0xa844u, 0x5b25u, 0xa3ccafabeb18c1d2uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.spi.SpiController(it) }
                }
            }
        }
    
        suspend fun getControllersAsync(provider: Inspectable?): windows.devices.spi.IVectorView_SpiController? {
            val operation = memScoped {
                val q0 = provider?.let { query(it.ptr, guidOf(0x96b461e2u, 0x77d4u, 0x48ceu, 0xaaa075715a8362cfuL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISpiControllerStatics_7(factory("Windows.Devices.Spi.SpiController", guidOf(0xd5229e2u, 0x138bu, 0x4e48u, 0xb9644f2f79b9c5a2uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc8afc9cbu, 0x6807u, 0x57ecu, 0x84c99f3dbc003450uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.spi.IVectorView_SpiController(it) }
                }
            }
        }
    
    }
}

private fun abiISpiDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpiDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_8656(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SpiDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpiDevice_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val connectionSettings: windows.devices.spi.SpiConnectionSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpiDevice_7(ptr, out.ptr))
        out.value?.let { windows.devices.spi.SpiConnectionSettings(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_8656(query(this@SpiDevice.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d5356du, 0x11b6u, 0x4d39u, 0x84d595dfb4c9f2ceuL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpiDeviceStatics_6(factory("Windows.Devices.Spi.SpiDevice", guidOf(0xa278e559u, 0x5720u, 0x4d3fu, 0xbd9356f5ff5a5879uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelector(friendlyName: String): String = memScoped {
            val h0 = hstringOf(friendlyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpiDeviceStatics_7(factory("Windows.Devices.Spi.SpiDevice", guidOf(0xa278e559u, 0x5720u, 0x4d3fu, 0xbd9356f5ff5a5879uL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
        fun getBusInfo(busId: String): windows.devices.spi.SpiBusInfo? = memScoped {
            val h0 = hstringOf(busId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpiDeviceStatics_8(factory("Windows.Devices.Spi.SpiDevice", guidOf(0xa278e559u, 0x5720u, 0x4d3fu, 0xbd9356f5ff5a5879uL)), h0, out.ptr))
            out.value?.let { windows.devices.spi.SpiBusInfo(it) }
        }
    
        suspend fun fromIdAsync(busId: String, settings: windows.devices.spi.SpiConnectionSettings?): windows.devices.spi.SpiDevice? {
            val operation = memScoped {
                val h0 = hstringOf(busId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISpiDeviceStatics_9(factory("Windows.Devices.Spi.SpiDevice", guidOf(0xa278e559u, 0x5720u, 0x4d3fu, 0xbd9356f5ff5a5879uL)), h0, settings?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa88a28bau, 0x6966u, 0x55e7u, 0x8c817c65f74e39c0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.spi.SpiDevice(it) }
                }
            }
        }
    
    }
}

object SpiMode {
    const val Mode0: Int = 0
    const val Mode1: Int = 1
    const val Mode2: Int = 2
    const val Mode3: Int = 3
}

object SpiSharingMode {
    const val Exclusive: Int = 0
    const val Shared: Int = 1
}

