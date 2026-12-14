@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.i2c

import kotlinx.cinterop.*
import windows.runtime.*

object I2cBusSpeed {
    const val StandardMode: Int = 0
    const val FastMode: Int = 1
}

private fun abiII2cConnectionSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiII2cConnectionSettings_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiII2cConnectionSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiII2cConnectionSettings_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiII2cConnectionSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiII2cConnectionSettings_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiII2cConnectionSettingsFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class I2cConnectionSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(slaveAddress: Int) : this(newI2cConnectionSettings0(slaveAddress))
    var slaveAddress: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiII2cConnectionSettings_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiII2cConnectionSettings_7(ptr, value))
        }
    var busSpeed: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiII2cConnectionSettings_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiII2cConnectionSettings_9(ptr, value))
        }
    var sharingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiII2cConnectionSettings_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiII2cConnectionSettings_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2db1307u, 0xab6fu, 0x4639u, 0xa76754536dc3460fuL)
    }
}

private fun newI2cConnectionSettings0(slaveAddress: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiII2cConnectionSettingsFactory_6(factory("Windows.Devices.I2c.I2cConnectionSettings", guidOf(0x81b586b3u, 0x9693u, 0x41b1u, 0xa243ded4f6e66926uL)), slaveAddress, out.ptr))
    out.value!!
}

private fun abiII2cController_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_I2cController: CValue<GUID> get() = guidOf(0x77f52ff7u, 0xaba0u, 0x54bbu, 0x891a49351a838e33uL)

private fun abiII2cControllerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVectorView_1_6_6200(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_6201(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_I2cController(ptr: COpaquePointer) : ComVector<windows.devices.i2c.I2cController?>(ptr) {
    override operator fun get(index: UInt): windows.devices.i2c.I2cController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6200(ptr, index, out.ptr))
        out.value?.let { windows.devices.i2c.I2cController(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6201(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5dd481du, 0xa441u, 0x5a8cu, 0x865f08fa31490de5uL)
    }
}

val IID_IAsyncOperation_I2cController: CValue<GUID> get() = guidOf(0xa4fb1dd4u, 0x80c9u, 0x5a61u, 0xae8dc8a7afc03275uL)

private fun abiII2cControllerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class I2cController(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDevice(settings: windows.devices.i2c.I2cConnectionSettings?): windows.devices.i2c.I2cDevice? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiII2cController_6(ptr, settings?.ptr, out.ptr))
        out.value?.let { windows.devices.i2c.I2cDevice(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc48ab1b2u, 0x87a0u, 0x4166u, 0x8e3eb4b8f97cd729uL)
        suspend fun getControllersAsync(provider: Inspectable?): windows.devices.i2c.IVectorView_I2cController? {
            val operation = memScoped {
                val q0 = provider?.let { query(it.ptr, guidOf(0x6f13083eu, 0xbf62u, 0x4fe2u, 0xa95af08999669818uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiII2cControllerStatics_6(factory("Windows.Devices.I2c.I2cController", guidOf(0x40fc0365u, 0x5f05u, 0x4e7eu, 0x84bd100db8e0aec5uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3b9d7cb1u, 0xae0bu, 0x56afu, 0x8ed56856b1e7cd5buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.i2c.IVectorView_I2cController(it) }
                }
            }
        }
    
        suspend fun getDefaultAsync(): windows.devices.i2c.I2cController? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiII2cControllerStatics_7(factory("Windows.Devices.I2c.I2cController", guidOf(0x40fc0365u, 0x5f05u, 0x4e7eu, 0x84bd100db8e0aec5uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6ff64b72u, 0xa5aau, 0x5986u, 0xb56327612afb373cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.i2c.I2cController(it) }
                }
            }
        }
    
    }
}

private fun abiII2cDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiII2cDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_6205(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiII2cDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiII2cDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_I2cDevice: CValue<GUID> get() = guidOf(0x1e8a7cd8u, 0xe41bu, 0x5a41u, 0x82b180055012ae00uL)

private fun abiII2cDeviceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class I2cDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiII2cDevice_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val connectionSettings: windows.devices.i2c.I2cConnectionSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiII2cDevice_7(ptr, out.ptr))
        out.value?.let { windows.devices.i2c.I2cConnectionSettings(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6205(query(this@I2cDevice.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8636c136u, 0xb9c5u, 0x4f70u, 0x9449cc46dc6f57ebuL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiII2cDeviceStatics_6(factory("Windows.Devices.I2c.I2cDevice", guidOf(0x91a33be3u, 0x7334u, 0x4512u, 0x96bcfbae9459f5f6uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelector(friendlyName: String): String = memScoped {
            val h0 = hstringOf(friendlyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiII2cDeviceStatics_7(factory("Windows.Devices.I2c.I2cDevice", guidOf(0x91a33be3u, 0x7334u, 0x4512u, 0x96bcfbae9459f5f6uL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String, settings: windows.devices.i2c.I2cConnectionSettings?): windows.devices.i2c.I2cDevice? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiII2cDeviceStatics_8(factory("Windows.Devices.I2c.I2cDevice", guidOf(0x91a33be3u, 0x7334u, 0x4512u, 0x96bcfbae9459f5f6uL)), h0, settings?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2df5bb6au, 0x5e73u, 0x5ae3u, 0xa0b222e1c9d8ef4duL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.i2c.I2cDevice(it) }
                }
            }
        }
    
    }
}

object I2cSharingMode {
    const val Exclusive: Int = 0
    const val Shared: Int = 1
}

data class I2cTransferResult(val status: Int, val bytesTransferred: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = status
        fieldAt<UIntVar>(memory, 4L).value = bytesTransferred
    }

    companion object {
        fun read(memory: COpaquePointer): I2cTransferResult = I2cTransferResult(fieldAt<IntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value)
    }
}

object I2cTransferStatus {
    const val FullTransfer: Int = 0
    const val PartialTransfer: Int = 1
    const val SlaveAddressNotAcknowledged: Int = 2
    const val ClockStretchTimeout: Int = 3
    const val UnknownError: Int = 4
}

class II2cDeviceStatics(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeviceSelector(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiII2cDeviceStatics_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getDeviceSelector(friendlyName: String): String = memScoped {
        val h0 = hstringOf(friendlyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiII2cDeviceStatics_7(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    suspend fun fromIdAsync(deviceId: String, settings: windows.devices.i2c.I2cConnectionSettings?): windows.devices.i2c.I2cDevice? {
        val operation = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiII2cDeviceStatics_8(ptr, h0, settings?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2df5bb6au, 0x5e73u, 0x5ae3u, 0xa0b222e1c9d8ef4duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.i2c.I2cDevice(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91a33be3u, 0x7334u, 0x4512u, 0x96bcfbae9459f5f6uL)
    }
}

