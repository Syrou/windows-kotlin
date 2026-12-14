@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.gpio

import kotlinx.cinterop.*
import windows.runtime.*

data class GpioChangeCount(val count: ULong, val relativeTime: windows.foundation.TimeSpan) {
    fun write(memory: COpaquePointer) {
        fieldAt<ULongVar>(memory, 0L).value = count
        relativeTime.write(shifted(memory, 8L))
    }

    companion object {
        fun read(memory: COpaquePointer): GpioChangeCount = GpioChangeCount(fieldAt<ULongVar>(memory, 0L).value, windows.foundation.TimeSpan.read(shifted(memory, 8L)))
    }
}

private fun abiIGpioChangeCounter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioChangeCounter_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGpioChangeCounter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioChangeCounter_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGpioChangeCounter_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGpioChangeCounter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioChangeCounter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_5987(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGpioChangeCounterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class GpioChangeCounter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(pin: windows.devices.gpio.GpioPin?) : this(newGpioChangeCounter0(pin))
    var polarity: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioChangeCounter_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGpioChangeCounter_6(ptr, value))
        }
    val isStarted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGpioChangeCounter_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIGpioChangeCounter_9(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIGpioChangeCounter_10(ptr))
        Unit
    }
    fun read(): windows.devices.gpio.GpioChangeCount = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIGpioChangeCounter_11(ptr, out))
        windows.devices.gpio.GpioChangeCount.read(out)
    }
    fun reset(): windows.devices.gpio.GpioChangeCount = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIGpioChangeCounter_12(ptr, out))
        windows.devices.gpio.GpioChangeCount.read(out)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_5987(query(this@GpioChangeCounter.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb5ec0deu, 0x6801u, 0x43ffu, 0x803d4576628a8b26uL)
    }
}

private fun newGpioChangeCounter0(pin: windows.devices.gpio.GpioPin?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGpioChangeCounterFactory_6(factory("Windows.Devices.Gpio.GpioChangeCounter", guidOf(0x147d94b6u, 0xa9eu, 0x410cu, 0xb4faf89f4052084duL)), pin?.ptr, out.ptr))
    out.value!!
}

object GpioChangePolarity {
    const val Falling: Int = 0
    const val Rising: Int = 1
    const val Both: Int = 2
}

private fun abiIGpioChangeReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioChangeReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioChangeReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioChangeReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioChangeReader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioChangeReader_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGpioChangeReader_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioChangeReader_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGpioChangeReader_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGpioChangeReader_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGpioChangeReader_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class GpioChangeRecord(val relativeTime: windows.foundation.TimeSpan, val edge: Int) {
    fun write(memory: COpaquePointer) {
        relativeTime.write(shifted(memory, 0L))
        fieldAt<IntVar>(memory, 8L).value = edge
    }

    companion object {
        fun read(memory: COpaquePointer): GpioChangeRecord = GpioChangeRecord(windows.foundation.TimeSpan.read(shifted(memory, 0L)), fieldAt<IntVar>(memory, 8L).value)
    }
}

private fun abiIGpioChangeReader_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_GpioChangeRecord: CValue<GUID> get() = guidOf(0xc8c443c2u, 0xf7d4u, 0x5386u, 0xad1531838882bd9euL)

private fun abiIVector_1_6_6001(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_6002(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GpioChangeRecord: CValue<GUID> get() = guidOf(0xd30ab625u, 0x1264u, 0x539eu, 0xacef306dd214dc3buL)

private fun abiIVectorView_1_6_6003(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_6004(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_GpioChangeRecord(ptr: COpaquePointer) : ComVector<windows.devices.gpio.GpioChangeRecord>(ptr) {
    override operator fun get(index: UInt): windows.devices.gpio.GpioChangeRecord = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVectorView_1_6_6003(ptr, index, out))
        windows.devices.gpio.GpioChangeRecord.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6004(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd30ab625u, 0x1264u, 0x539eu, 0xacef306dd214dc3buL)
    }
}

private fun abiIVector_1_8_6005(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_6006(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_6007(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_12_6008(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_6009(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVector_1_14_6010(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_6011(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_GpioChangeRecord(ptr: COpaquePointer) : ComVector<windows.devices.gpio.GpioChangeRecord>(ptr) {
    override operator fun get(index: UInt): windows.devices.gpio.GpioChangeRecord = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVector_1_6_6001(ptr, index, out))
        windows.devices.gpio.GpioChangeRecord.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_6002(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.gpio.IVectorView_GpioChangeRecord? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_6005(ptr, out.ptr))
        out.value?.let { windows.devices.gpio.IVectorView_GpioChangeRecord(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.gpio.GpioChangeRecord): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiIVector_1_10_6006(ptr, index, byValue(s1, 16L)))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.gpio.GpioChangeRecord): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiIVector_1_11_6007(ptr, index, byValue(s1, 16L)))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_6008(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.gpio.GpioChangeRecord): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        value0.write(s0)
        checkHresult(abiIVector_1_13_6009(ptr, byValue(s0, 16L)))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_6010(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_6011(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8c443c2u, 0xf7d4u, 0x5386u, 0xad1531838882bd9euL)
    }
}

private fun abiIGpioChangeReader_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioChangeReader_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGpioChangeReaderFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGpioChangeReaderFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class GpioChangeReader(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(pin: windows.devices.gpio.GpioPin?) : this(newGpioChangeReader0(pin))
    constructor(pin: windows.devices.gpio.GpioPin?, minCapacity: Int) : this(newGpioChangeReader1(pin, minCapacity))
    val capacity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioChangeReader_6(ptr, out.ptr))
        out.value
    }
    val length: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioChangeReader_7(ptr, out.ptr))
        out.value
    }
    val isEmpty: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGpioChangeReader_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isOverflowed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGpioChangeReader_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var polarity: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioChangeReader_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGpioChangeReader_10(ptr, value))
        }
    val isStarted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGpioChangeReader_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIGpioChangeReader_13(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIGpioChangeReader_14(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIGpioChangeReader_15(ptr))
        Unit
    }
    fun getNextItem(): windows.devices.gpio.GpioChangeRecord = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIGpioChangeReader_16(ptr, out))
        windows.devices.gpio.GpioChangeRecord.read(out)
    }
    fun peekNextItem(): windows.devices.gpio.GpioChangeRecord = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIGpioChangeReader_17(ptr, out))
        windows.devices.gpio.GpioChangeRecord.read(out)
    }
    fun getAllItems(): windows.devices.gpio.IVector_GpioChangeRecord? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGpioChangeReader_18(ptr, out.ptr))
        out.value?.let { windows.devices.gpio.IVector_GpioChangeRecord(it) }
    }
    suspend fun waitForItemsAsync(count: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGpioChangeReader_19(ptr, count, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_5987(query(this@GpioChangeReader.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xabc885fu, 0xe031u, 0x48e8u, 0x859070de78363c6duL)
    }
}

private fun newGpioChangeReader0(pin: windows.devices.gpio.GpioPin?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGpioChangeReaderFactory_6(factory("Windows.Devices.Gpio.GpioChangeReader", guidOf(0xa9598ef3u, 0x390eu, 0x441au, 0x9d1ce8de0b2df0dfuL)), pin?.ptr, out.ptr))
    out.value!!
}

private fun newGpioChangeReader1(pin: windows.devices.gpio.GpioPin?, minCapacity: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGpioChangeReaderFactory_7(factory("Windows.Devices.Gpio.GpioChangeReader", guidOf(0xa9598ef3u, 0x390eu, 0x441au, 0x9d1ce8de0b2df0dfuL)), pin?.ptr, minCapacity, out.ptr))
    out.value!!
}

private fun abiIGpioController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioController_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGpioController_8(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

val IID_IAsyncOperation_IVectorView_GpioController: CValue<GUID> get() = guidOf(0x5da3faf4u, 0x60a7u, 0x5a14u, 0x93193941dfb13feduL)

private fun abiIGpioControllerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVectorView_GpioController(ptr: COpaquePointer) : ComVector<windows.devices.gpio.GpioController?>(ptr) {
    override operator fun get(index: UInt): windows.devices.gpio.GpioController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6003(ptr, index, out.ptr))
        out.value?.let { windows.devices.gpio.GpioController(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6004(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fc72a82u, 0x2c57u, 0x5c01u, 0xa652a8bdac685d30uL)
    }
}

val IID_IAsyncOperation_GpioController: CValue<GUID> get() = guidOf(0xed045917u, 0x96c7u, 0x5735u, 0xb4bed79619d4835euL)

private fun abiIGpioControllerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioControllerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GpioController(ptr: COpaquePointer) : Inspectable(ptr) {
    val pinCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioController_6(ptr, out.ptr))
        out.value
    }
    fun openPin(pinNumber: Int): windows.devices.gpio.GpioPin? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGpioController_7(ptr, pinNumber, out.ptr))
        out.value?.let { windows.devices.gpio.GpioPin(it) }
    }
    fun openPin(pinNumber: Int, sharingMode: Int): windows.devices.gpio.GpioPin? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGpioController_8(ptr, pinNumber, sharingMode, out.ptr))
        out.value?.let { windows.devices.gpio.GpioPin(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x284012e3u, 0x7461u, 0x469cu, 0xa8bc61d69d08a53cuL)
        suspend fun getControllersAsync(provider: Inspectable?): windows.devices.gpio.IVectorView_GpioController? {
            val operation = memScoped {
                val q0 = provider?.let { query(it.ptr, guidOf(0x44e82707u, 0x8cau, 0x434au, 0xafe0d61580446f7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGpioControllerStatics2_6(factory("Windows.Devices.Gpio.GpioController", guidOf(0x912b7d20u, 0x6ca4u, 0x4106u, 0xa373fffd346b0e5buL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xee427f2eu, 0x7d37u, 0x558fu, 0x97189cbcbff40c94uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.gpio.IVectorView_GpioController(it) }
                }
            }
        }
    
        suspend fun getDefaultAsync(): windows.devices.gpio.GpioController? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGpioControllerStatics2_7(factory("Windows.Devices.Gpio.GpioController", guidOf(0x912b7d20u, 0x6ca4u, 0x4106u, 0xa373fffd346b0e5buL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x370167c0u, 0xf7bu, 0x5e77u, 0x9baed35089a3db75uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.gpio.GpioController(it) }
                }
            }
        }
    
        fun getDefault(): windows.devices.gpio.GpioController? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGpioControllerStatics_6(factory("Windows.Devices.Gpio.GpioController", guidOf(0x2ed6f42eu, 0x7af7u, 0x4116u, 0x9533c43d99a1fb64uL)), out.ptr))
            out.value?.let { windows.devices.gpio.GpioController(it) }
        }
    
    }
}

object GpioOpenStatus {
    const val PinOpened: Int = 0
    const val PinUnavailable: Int = 1
    const val SharingViolation: Int = 2
    const val MuxingConflict: Int = 3
    const val UnknownError: Int = 4
}

private fun abiIGpioPin_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioPin_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIGpioPin_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioPin_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioPin_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGpioPin_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioPin_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGpioPin_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGpioPin_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GpioPin(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onValueChanged(handler: (windows.devices.gpio.GpioPin?, windows.devices.gpio.GpioPinValueChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x44ba689bu, 0x7d42u, 0x5374u, 0xadd9ab41e877a34buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.gpio.GpioPin(it) }
            val p1 = lent(a1) { windows.devices.gpio.GpioPinValueChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var debounceTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGpioPin_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIGpioPin_9(ptr, byValue(s0, 8L)))
        }
    val pinNumber: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioPin_10(ptr, out.ptr))
        out.value
    }
    val sharingMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioPin_11(ptr, out.ptr))
        out.value
    }
    fun isDriveModeSupported(driveMode: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGpioPin_12(ptr, driveMode, out.ptr))
        out.value.toInt() != 0
    }
    fun getDriveMode(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioPin_13(ptr, out.ptr))
        out.value
    }
    fun setDriveMode(value0: Int): Unit = memScoped {
        checkHresult(abiIGpioPin_14(ptr, value0))
        Unit
    }
    fun write(value0: Int): Unit = memScoped {
        checkHresult(abiIGpioPin_15(ptr, value0))
        Unit
    }
    fun read(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioPin_16(ptr, out.ptr))
        out.value
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_5987(query(this@GpioPin.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11d9b087u, 0xafaeu, 0x4790u, 0x9ee9e0eac942d201uL)
    }
}

object GpioPinDriveMode {
    const val Input: Int = 0
    const val Output: Int = 1
    const val InputPullUp: Int = 2
    const val InputPullDown: Int = 3
    const val OutputOpenDrain: Int = 4
    const val OutputOpenDrainPullUp: Int = 5
    const val OutputOpenSource: Int = 6
    const val OutputOpenSourcePullDown: Int = 7
}

object GpioPinEdge {
    const val FallingEdge: Int = 0
    const val RisingEdge: Int = 1
}

object GpioPinValue {
    const val Low: Int = 0
    const val High: Int = 1
}

private fun abiIGpioPinValueChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GpioPinValueChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val edge: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioPinValueChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3137aae1u, 0x703du, 0x4059u, 0xbd24b5b25dffb84euL)
    }
}

object GpioSharingMode {
    const val Exclusive: Int = 0
    const val SharedReadOnly: Int = 1
}

