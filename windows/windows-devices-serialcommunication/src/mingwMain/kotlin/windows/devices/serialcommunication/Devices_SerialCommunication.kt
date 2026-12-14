@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.serialcommunication

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIErrorReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ErrorReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIErrorReceivedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcc6bf59u, 0x1283u, 0x4d8au, 0xbfdf566b33ddb28fuL)
    }
}

private fun abiIPinChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PinChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pinChange: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPinChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2bf1db0u, 0xfc9cu, 0x4607u, 0x93d0fa5e8343ee22uL)
    }
}

private fun abiISerialDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISerialDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISerialDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_14(self: COpaquePointer?, a0: UShort): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISerialDevice_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISerialDevice_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISerialDevice_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_21(self: COpaquePointer?, a0: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISerialDevice_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISerialDevice_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_26(self: COpaquePointer?, a0: Long): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISerialDevice_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISerialDevice_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_32(self: COpaquePointer?, a0: Long): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISerialDevice_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDevice_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_8225(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISerialDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISerialDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISerialDeviceStatics_8(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

val IID_IAsyncOperation_SerialDevice: CValue<GUID> get() = guidOf(0x44ef26edu, 0xc1ffu, 0x546au, 0xa46b6a37de9187fbuL)

private fun abiISerialDeviceStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SerialDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    var baudRate: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISerialDevice_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISerialDevice_7(ptr, value))
        }
    var breakSignalState: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISerialDevice_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISerialDevice_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    val bytesReceived: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISerialDevice_10(ptr, out.ptr))
        out.value
    }
    val carrierDetectState: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISerialDevice_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val clearToSendState: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISerialDevice_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var dataBits: UShort
        get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiISerialDevice_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISerialDevice_14(ptr, value))
        }
    val dataSetReadyState: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISerialDevice_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var handshake: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISerialDevice_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISerialDevice_17(ptr, value))
        }
    var isDataTerminalReadyEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISerialDevice_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISerialDevice_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isRequestToSendEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISerialDevice_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISerialDevice_21(ptr, (if (value) 1 else 0).toUByte()))
        }
    var parity: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISerialDevice_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISerialDevice_23(ptr, value))
        }
    val portName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISerialDevice_24(ptr, out.ptr))
        takeHstring(out.value)
    }
    var readTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISerialDevice_25(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISerialDevice_26(ptr, byValue(s0, 8L)))
        }
    var stopBits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISerialDevice_27(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISerialDevice_28(ptr, value))
        }
    val usbVendorId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiISerialDevice_29(ptr, out.ptr))
        out.value
    }
    val usbProductId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiISerialDevice_30(ptr, out.ptr))
        out.value
    }
    var writeTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISerialDevice_31(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISerialDevice_32(ptr, byValue(s0, 8L)))
        }
    val inputStream: windows.storage.streams.IInputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISerialDevice_33(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    val outputStream: windows.storage.streams.IOutputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISerialDevice_34(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    fun onErrorReceived(handler: (windows.devices.serialcommunication.SerialDevice?, windows.devices.serialcommunication.ErrorReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 35, 36, delegate2(guidOf(0xd92ea323u, 0xb7bfu, 0x5e02u, 0xb9fbc61f97d080e9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.serialcommunication.SerialDevice(it) }
            val p1 = lent(a1) { windows.devices.serialcommunication.ErrorReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPinChanged(handler: (windows.devices.serialcommunication.SerialDevice?, windows.devices.serialcommunication.PinChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 37, 38, delegate2(guidOf(0xe496c3efu, 0x5802u, 0x5ac4u, 0xac2e96bc23fa9447uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.serialcommunication.SerialDevice(it) }
            val p1 = lent(a1) { windows.devices.serialcommunication.PinChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_8225(query(this@SerialDevice.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe187ccc6u, 0x2210u, 0x414fu, 0xb65af5553a03372auL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISerialDeviceStatics_6(factory("Windows.Devices.SerialCommunication.SerialDevice", guidOf(0x58c4a70u, 0x836u, 0x4993u, 0xae1ab61ae3be056buL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelector(portName: String): String = memScoped {
            val h0 = hstringOf(portName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISerialDeviceStatics_7(factory("Windows.Devices.SerialCommunication.SerialDevice", guidOf(0x58c4a70u, 0x836u, 0x4993u, 0xae1ab61ae3be056buL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorFromUsbVidPid(vendorId: UShort, productId: UShort): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISerialDeviceStatics_8(factory("Windows.Devices.SerialCommunication.SerialDevice", guidOf(0x58c4a70u, 0x836u, 0x4993u, 0xae1ab61ae3be056buL)), vendorId, productId, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.serialcommunication.SerialDevice? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISerialDeviceStatics_9(factory("Windows.Devices.SerialCommunication.SerialDevice", guidOf(0x58c4a70u, 0x836u, 0x4993u, 0xae1ab61ae3be056buL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x84a34b33u, 0x6fcu, 0x5e63u, 0x8ee2eab4ff69acb7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.serialcommunication.SerialDevice(it) }
                }
            }
        }
    
    }
}

object SerialError {
    const val Frame: Int = 0
    const val BufferOverrun: Int = 1
    const val ReceiveFull: Int = 2
    const val ReceiveParity: Int = 3
    const val TransmitFull: Int = 4
}

object SerialHandshake {
    const val None: Int = 0
    const val RequestToSend: Int = 1
    const val XOnXOff: Int = 2
    const val RequestToSendXOnXOff: Int = 3
}

object SerialParity {
    const val None: Int = 0
    const val Odd: Int = 1
    const val Even: Int = 2
    const val Mark: Int = 3
    const val Space: Int = 4
}

object SerialPinChange {
    const val BreakSignal: Int = 0
    const val CarrierDetect: Int = 1
    const val ClearToSend: Int = 2
    const val DataSetReady: Int = 3
    const val RingIndicator: Int = 4
}

object SerialStopBitCount {
    const val One: Int = 0
    const val OnePointFive: Int = 1
    const val Two: Int = 2
}

