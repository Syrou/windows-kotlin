@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.storage.streams

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIBuffer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBuffer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBuffer_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBufferFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBufferStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBufferStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class Buffer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(capacity: UInt) : this(newBuffer0(capacity))
    val capacity: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBuffer_6(ptr, out.ptr))
        out.value
    }
    var length: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBuffer_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBuffer_8(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
        fun createCopyFromMemoryBuffer(input: Inspectable?): windows.storage.streams.Buffer? = memScoped {
            val q0 = input?.let { query(it.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBufferStatics_6(factory("Windows.Storage.Streams.Buffer", guidOf(0xe901e65bu, 0xd716u, 0x475au, 0xa90aaf7229b1e741uL)), q0, out.ptr))
            out.value?.let { windows.storage.streams.Buffer(it) }
        }
    
        fun createMemoryBufferOverIBuffer(input: Inspectable?): windows.foundation.MemoryBuffer? = memScoped {
            val q0 = input?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBufferStatics_7(factory("Windows.Storage.Streams.Buffer", guidOf(0xe901e65bu, 0xd716u, 0x475au, 0xa90aaf7229b1e741uL)), q0, out.ptr))
            out.value?.let { windows.foundation.MemoryBuffer(it) }
        }
    
    }
}

private fun newBuffer0(capacity: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBufferFactory_6(factory("Windows.Storage.Streams.Buffer", guidOf(0x71af914du, 0xc10fu, 0x484bu, 0xbc5014bc623b3a27uL)), capacity, out.ptr))
    out.value!!
}

object ByteOrder {
    const val LittleEndian: Int = 0
    const val BigEndian: Int = 1
}

private fun abiIDataReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDataReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDataReader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataReader_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDataReader_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_26(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDataReader_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_29(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDataReader_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataReader_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_19592(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDataReaderFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataReaderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DataReader(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(inputStream: Inspectable?) : this(newDataReader0(inputStream))
    val unconsumedBufferLength: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDataReader_6(ptr, out.ptr))
        out.value
    }
    var unicodeEncoding: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDataReader_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDataReader_8(ptr, value))
        }
    var byteOrder: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDataReader_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDataReader_10(ptr, value))
        }
    var inputStreamOptions: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDataReader_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDataReader_12(ptr, value))
        }
    fun readByte(): UByte = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDataReader_13(ptr, out.ptr))
        out.value
    }
    fun readBuffer(length: UInt): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataReader_15(ptr, length, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun readBoolean(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDataReader_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun readInt16(): Short = memScoped {
        val out = alloc<ShortVar>()
        checkHresult(abiIDataReader_18(ptr, out.ptr))
        out.value
    }
    fun readInt32(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDataReader_19(ptr, out.ptr))
        out.value
    }
    fun readInt64(): Long = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIDataReader_20(ptr, out.ptr))
        out.value
    }
    fun readUInt16(): UShort = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIDataReader_21(ptr, out.ptr))
        out.value
    }
    fun readUInt32(): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDataReader_22(ptr, out.ptr))
        out.value
    }
    fun readUInt64(): ULong = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIDataReader_23(ptr, out.ptr))
        out.value
    }
    fun readSingle(): Float = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIDataReader_24(ptr, out.ptr))
        out.value
    }
    fun readDouble(): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDataReader_25(ptr, out.ptr))
        out.value
    }
    fun readString(codeUnitCount: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataReader_26(ptr, codeUnitCount, out.ptr))
        takeHstring(out.value)
    }
    fun readDateTime(): windows.foundation.DateTime = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDataReader_27(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun readTimeSpan(): windows.foundation.TimeSpan = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDataReader_28(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun loadAsync(count: UInt): windows.storage.streams.DataReaderLoadOperation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataReader_29(ptr, count, out.ptr))
        out.value?.let { windows.storage.streams.DataReaderLoadOperation(it) }
    }
    fun detachBuffer(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataReader_30(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun detachStream(): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataReader_31(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_19592(query(this@DataReader.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2b50029u, 0xb4c1u, 0x4314u, 0xa4b8fb813a2f275euL)
        fun fromBuffer(buffer: Inspectable?): windows.storage.streams.DataReader? = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataReaderStatics_6(factory("Windows.Storage.Streams.DataReader", guidOf(0x11fcbfc8u, 0xf93au, 0x471bu, 0xb121f379e349313cuL)), q0, out.ptr))
            out.value?.let { windows.storage.streams.DataReader(it) }
        }
    
    }
}

private fun newDataReader0(inputStream: Inspectable?): COpaquePointer = memScoped {
    val q0 = inputStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDataReaderFactory_6(factory("Windows.Storage.Streams.DataReader", guidOf(0xd7527847u, 0x57dau, 0x4e15u, 0x914c06806699a098uL)), q0, out.ptr))
    out.value!!
}

val IID_AsyncOperationCompletedHandler_UInt32: CValue<GUID> get() = guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)

private fun abiIAsyncOperation_1_7_19595(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncOperation_1_8_19596(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncInfo_6_19597(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncInfo_7_19598(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncInfo_8_19599(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncInfo_9_19600(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAsyncInfo_10_19601(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class DataReaderLoadOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val completed: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsyncOperation_1_7_19595(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getResults(): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAsyncOperation_1_8_19596(ptr, out.ptr))
        out.value
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAsyncInfo_6_19597(query(this@DataReaderLoadOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAsyncInfo_7_19598(query(this@DataReaderLoadOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAsyncInfo_8_19599(query(this@DataReaderLoadOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out))
        windows.foundation.HResult.read(out)
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_9_19600(query(this@DataReaderLoadOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_10_19601(query(this@DataReaderLoadOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef60385fu, 0xbe78u, 0x584bu, 0xaaef7829ada2b0deuL)
    }
}

private fun abiIDataWriter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataWriter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataWriter_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDataWriter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataWriter_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDataWriter_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataWriter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataWriter_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIDataWriter_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataWriter_17(self: COpaquePointer?, a0: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataWriter_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDataWriter_19(self: COpaquePointer?, a0: Long): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDataWriter_20(self: COpaquePointer?, a0: UShort): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataWriter_21(self: COpaquePointer?, a0: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataWriter_22(self: COpaquePointer?, a0: ULong): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIDataWriter_23(self: COpaquePointer?, a0: Float): Int = method(self, 23).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDataWriter_24(self: COpaquePointer?, a0: Double): Int = method(self, 24).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIDataWriter_25(self: COpaquePointer?, a0: Long): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDataWriter_26(self: COpaquePointer?, a0: Long): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDataWriter_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataWriter_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataWriter_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIDataWriter_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataWriter_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataWriter_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataWriterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DataWriter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(outputStream: Inspectable?) : this(newDataWriter0(outputStream))
    constructor() : this(activate("Windows.Storage.Streams.DataWriter"))
    val unstoredBufferLength: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDataWriter_6(ptr, out.ptr))
        out.value
    }
    var unicodeEncoding: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDataWriter_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDataWriter_8(ptr, value))
        }
    var byteOrder: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDataWriter_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDataWriter_10(ptr, value))
        }
    fun writeByte(value0: UByte): Unit = memScoped {
        checkHresult(abiIDataWriter_11(ptr, value0))
        Unit
    }
    fun writeBuffer(buffer: Inspectable?): Unit = memScoped {
        val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIDataWriter_13(ptr, q0))
        Unit
    }
    fun writeBuffer(buffer: Inspectable?, start: UInt, count: UInt): Unit = memScoped {
        val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIDataWriter_14(ptr, q0, start, count))
        Unit
    }
    fun writeBoolean(value0: Boolean): Unit = memScoped {
        checkHresult(abiIDataWriter_15(ptr, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun writeInt16(value0: Short): Unit = memScoped {
        checkHresult(abiIDataWriter_17(ptr, value0))
        Unit
    }
    fun writeInt32(value0: Int): Unit = memScoped {
        checkHresult(abiIDataWriter_18(ptr, value0))
        Unit
    }
    fun writeInt64(value0: Long): Unit = memScoped {
        checkHresult(abiIDataWriter_19(ptr, value0))
        Unit
    }
    fun writeUInt16(value0: UShort): Unit = memScoped {
        checkHresult(abiIDataWriter_20(ptr, value0))
        Unit
    }
    fun writeUInt32(value0: UInt): Unit = memScoped {
        checkHresult(abiIDataWriter_21(ptr, value0))
        Unit
    }
    fun writeUInt64(value0: ULong): Unit = memScoped {
        checkHresult(abiIDataWriter_22(ptr, value0))
        Unit
    }
    fun writeSingle(value0: Float): Unit = memScoped {
        checkHresult(abiIDataWriter_23(ptr, value0))
        Unit
    }
    fun writeDouble(value0: Double): Unit = memScoped {
        checkHresult(abiIDataWriter_24(ptr, value0))
        Unit
    }
    fun writeDateTime(value0: windows.foundation.DateTime): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        checkHresult(abiIDataWriter_25(ptr, byValue(s0, 8L)))
        Unit
    }
    fun writeTimeSpan(value0: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        checkHresult(abiIDataWriter_26(ptr, byValue(s0, 8L)))
        Unit
    }
    fun writeString(value0: String): UInt = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<UIntVar>()
        checkHresult(abiIDataWriter_27(ptr, h0, out.ptr))
        out.value
    }
    fun measureString(value0: String): UInt = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<UIntVar>()
        checkHresult(abiIDataWriter_28(ptr, h0, out.ptr))
        out.value
    }
    fun storeAsync(): windows.storage.streams.DataWriterStoreOperation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataWriter_29(ptr, out.ptr))
        out.value?.let { windows.storage.streams.DataWriterStoreOperation(it) }
    }
    suspend fun flushAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataWriter_30(ptr, out.ptr))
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
    fun detachBuffer(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataWriter_31(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun detachStream(): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataWriter_32(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_19592(query(this@DataWriter.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64b89265u, 0xd341u, 0x4922u, 0xb38add4af8808c4euL)
    }
}

private fun newDataWriter0(outputStream: Inspectable?): COpaquePointer = memScoped {
    val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDataWriterFactory_6(factory("Windows.Storage.Streams.DataWriter", guidOf(0x338c67c2u, 0x8b84u, 0x4c2bu, 0x9c507b8767847a1fuL)), q0, out.ptr))
    out.value!!
}

class DataWriterStoreOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val completed: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsyncOperation_1_7_19595(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getResults(): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAsyncOperation_1_8_19596(ptr, out.ptr))
        out.value
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAsyncInfo_6_19597(query(this@DataWriterStoreOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAsyncInfo_7_19598(query(this@DataWriterStoreOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAsyncInfo_8_19599(query(this@DataWriterStoreOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out))
        windows.foundation.HResult.read(out)
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_9_19600(query(this@DataWriterStoreOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_10_19601(query(this@DataWriterStoreOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef60385fu, 0xbe78u, 0x584bu, 0xaaef7829ada2b0deuL)
    }
}

val IID_IAsyncOperationWithProgress_IBuffer_UInt32: CValue<GUID> get() = guidOf(0xd26b2819u, 0x897fu, 0x5c7du, 0x84d656d796561431uL)

private fun abiIInputStream_6_19628(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

class FileInputStream(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun readAsync(buffer: Inspectable?, count: UInt, options: UInt): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStream_6_19628(ptr, q0, count, options, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6386a7au, 0xe009u, 0x5b0bu, 0xab68a8e48b516647uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_19592(query(this@FileInputStream.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
    }
}

object FileOpenDisposition {
    const val OpenExisting: Int = 0
    const val OpenAlways: Int = 1
    const val CreateNew: Int = 2
    const val CreateAlways: Int = 3
    const val TruncateExisting: Int = 4
}

val IID_IAsyncOperationWithProgress_UInt32_UInt32: CValue<GUID> get() = guidOf(0xeccb574au, 0xc684u, 0x5572u, 0xa6796b0842cfb57fuL)

private fun abiIOutputStream_6_19629(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOutputStream_7_19630(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FileOutputStream(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun writeAsync(buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_6_19629(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun flushAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_7_19630(ptr, out.ptr))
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
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_19592(query(this@FileOutputStream.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
    }
}

private fun abiIRandomAccessStream_6_19631(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_7_19632(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIRandomAccessStream_8_19633(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIRandomAccessStream_9_19634(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIRandomAccessStream_10_19635(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_11_19636(self: COpaquePointer?, a0: ULong): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIRandomAccessStream_12_19637(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_13_19638(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_14_19639(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IRandomAccessStream: CValue<GUID> get() = guidOf(0x430ececeu, 0x1418u, 0x5d19u, 0x81b25ddb381603ccuL)

private fun abiIFileRandomAccessStreamStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIFileRandomAccessStreamStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: Int, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), a3, address(a4))

val IID_IAsyncOperation_StorageStreamTransaction: CValue<GUID> get() = guidOf(0xd81405au, 0x9bd3u, 0x5e87u, 0x82f49b4128a887ebuL)

private fun abiIFileRandomAccessStreamStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFileRandomAccessStreamStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3))

private fun abiIFileRandomAccessStreamStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIFileRandomAccessStreamStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: UInt, a4: Int, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3.toInt(), a4, address(a5))

private fun abiIFileRandomAccessStreamStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFileRandomAccessStreamStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, address(a4))

class FileRandomAccessStream(ptr: COpaquePointer) : Inspectable(ptr) {
    var size: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_6_19631(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRandomAccessStream_7_19632(ptr, value))
        }
    fun getInputStreamAt(position: ULong): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_8_19633(ptr, position, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun getOutputStreamAt(position: ULong): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_9_19634(ptr, position, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    val position: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_10_19635(ptr, out.ptr))
        out.value
    }
    fun seek(position: ULong): Unit = memScoped {
        checkHresult(abiIRandomAccessStream_11_19636(ptr, position))
        Unit
    }
    fun cloneStream(): windows.storage.streams.IRandomAccessStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_12_19637(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    val canRead: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_13_19638(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canWrite: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_14_19639(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun writeAsync(buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_6_19629(query(this@FileRandomAccessStream.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun flushAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_7_19630(query(this@FileRandomAccessStream.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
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
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_19592(query(this@FileRandomAccessStream.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    suspend fun readAsync(buffer: Inspectable?, count: UInt, options: UInt): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStream_6_19628(query(this@FileRandomAccessStream.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, count, options, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6386a7au, 0xe009u, 0x5b0bu, 0xab68a8e48b516647uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
        suspend fun openAsync(filePath: String, accessMode: Int): windows.storage.streams.IRandomAccessStream? {
            val operation = memScoped {
                val h0 = hstringOf(filePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileRandomAccessStreamStatics_6(factory("Windows.Storage.Streams.FileRandomAccessStream", guidOf(0x73550107u, 0x3b57u, 0x4b5du, 0x8345554d2fc621f0uL)), h0, accessMode, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x398c4183u, 0x793du, 0x5b00u, 0x819b4aef92485e94uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
                }
            }
        }
    
        suspend fun openAsync(filePath: String, accessMode: Int, sharingOptions: UInt, openDisposition: Int): windows.storage.streams.IRandomAccessStream? {
            val operation = memScoped {
                val h0 = hstringOf(filePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileRandomAccessStreamStatics_7(factory("Windows.Storage.Streams.FileRandomAccessStream", guidOf(0x73550107u, 0x3b57u, 0x4b5du, 0x8345554d2fc621f0uL)), h0, accessMode, sharingOptions, openDisposition, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x398c4183u, 0x793du, 0x5b00u, 0x819b4aef92485e94uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
                }
            }
        }
    
        suspend fun openTransactedWriteAsync(filePath: String): windows.storage.StorageStreamTransaction? {
            val operation = memScoped {
                val h0 = hstringOf(filePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileRandomAccessStreamStatics_8(factory("Windows.Storage.Streams.FileRandomAccessStream", guidOf(0x73550107u, 0x3b57u, 0x4b5du, 0x8345554d2fc621f0uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xd11739e6u, 0x2995u, 0x5d33u, 0xbfff51b6041f68c1uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.StorageStreamTransaction(it) }
                }
            }
        }
    
        suspend fun openTransactedWriteAsync(filePath: String, openOptions: UInt, openDisposition: Int): windows.storage.StorageStreamTransaction? {
            val operation = memScoped {
                val h0 = hstringOf(filePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileRandomAccessStreamStatics_9(factory("Windows.Storage.Streams.FileRandomAccessStream", guidOf(0x73550107u, 0x3b57u, 0x4b5du, 0x8345554d2fc621f0uL)), h0, openOptions, openDisposition, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xd11739e6u, 0x2995u, 0x5d33u, 0xbfff51b6041f68c1uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.StorageStreamTransaction(it) }
                }
            }
        }
    
        suspend fun openForUserAsync(user: windows.system.User?, filePath: String, accessMode: Int): windows.storage.streams.IRandomAccessStream? {
            val operation = memScoped {
                val h1 = hstringOf(filePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileRandomAccessStreamStatics_10(factory("Windows.Storage.Streams.FileRandomAccessStream", guidOf(0x73550107u, 0x3b57u, 0x4b5du, 0x8345554d2fc621f0uL)), user?.ptr, h1, accessMode, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x398c4183u, 0x793du, 0x5b00u, 0x819b4aef92485e94uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
                }
            }
        }
    
        suspend fun openForUserAsync(user: windows.system.User?, filePath: String, accessMode: Int, sharingOptions: UInt, openDisposition: Int): windows.storage.streams.IRandomAccessStream? {
            val operation = memScoped {
                val h1 = hstringOf(filePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileRandomAccessStreamStatics_11(factory("Windows.Storage.Streams.FileRandomAccessStream", guidOf(0x73550107u, 0x3b57u, 0x4b5du, 0x8345554d2fc621f0uL)), user?.ptr, h1, accessMode, sharingOptions, openDisposition, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x398c4183u, 0x793du, 0x5b00u, 0x819b4aef92485e94uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
                }
            }
        }
    
        suspend fun openTransactedWriteForUserAsync(user: windows.system.User?, filePath: String): windows.storage.StorageStreamTransaction? {
            val operation = memScoped {
                val h1 = hstringOf(filePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileRandomAccessStreamStatics_12(factory("Windows.Storage.Streams.FileRandomAccessStream", guidOf(0x73550107u, 0x3b57u, 0x4b5du, 0x8345554d2fc621f0uL)), user?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xd11739e6u, 0x2995u, 0x5d33u, 0xbfff51b6041f68c1uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.StorageStreamTransaction(it) }
                }
            }
        }
    
        suspend fun openTransactedWriteForUserAsync(user: windows.system.User?, filePath: String, openOptions: UInt, openDisposition: Int): windows.storage.StorageStreamTransaction? {
            val operation = memScoped {
                val h1 = hstringOf(filePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileRandomAccessStreamStatics_13(factory("Windows.Storage.Streams.FileRandomAccessStream", guidOf(0x73550107u, 0x3b57u, 0x4b5du, 0x8345554d2fc621f0uL)), user?.ptr, h1, openOptions, openDisposition, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xd11739e6u, 0x2995u, 0x5d33u, 0xbfff51b6041f68c1uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.StorageStreamTransaction(it) }
                }
            }
        }
    
    }
}

class IBuffer(ptr: COpaquePointer) : Inspectable(ptr) {
    val capacity: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBuffer_6(ptr, out.ptr))
        out.value
    }
    var length: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBuffer_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBuffer_8(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
    }
}

private fun abiIContentTypeProvider_6_19648(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IContentTypeProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val contentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentTypeProvider_6_19648(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97d098a5u, 0x3b99u, 0x4de9u, 0x88a5e11d2f50c795uL)
    }
}

class IDataReader(ptr: COpaquePointer) : Inspectable(ptr) {
    val unconsumedBufferLength: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDataReader_6(ptr, out.ptr))
        out.value
    }
    var unicodeEncoding: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDataReader_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDataReader_8(ptr, value))
        }
    var byteOrder: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDataReader_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDataReader_10(ptr, value))
        }
    var inputStreamOptions: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDataReader_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDataReader_12(ptr, value))
        }
    fun readByte(): UByte = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDataReader_13(ptr, out.ptr))
        out.value
    }
    fun readBuffer(length: UInt): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataReader_15(ptr, length, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun readBoolean(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDataReader_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun readInt16(): Short = memScoped {
        val out = alloc<ShortVar>()
        checkHresult(abiIDataReader_18(ptr, out.ptr))
        out.value
    }
    fun readInt32(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDataReader_19(ptr, out.ptr))
        out.value
    }
    fun readInt64(): Long = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIDataReader_20(ptr, out.ptr))
        out.value
    }
    fun readUInt16(): UShort = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIDataReader_21(ptr, out.ptr))
        out.value
    }
    fun readUInt32(): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDataReader_22(ptr, out.ptr))
        out.value
    }
    fun readUInt64(): ULong = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIDataReader_23(ptr, out.ptr))
        out.value
    }
    fun readSingle(): Float = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIDataReader_24(ptr, out.ptr))
        out.value
    }
    fun readDouble(): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDataReader_25(ptr, out.ptr))
        out.value
    }
    fun readString(codeUnitCount: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataReader_26(ptr, codeUnitCount, out.ptr))
        takeHstring(out.value)
    }
    fun readDateTime(): windows.foundation.DateTime = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDataReader_27(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun readTimeSpan(): windows.foundation.TimeSpan = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDataReader_28(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun loadAsync(count: UInt): windows.storage.streams.DataReaderLoadOperation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataReader_29(ptr, count, out.ptr))
        out.value?.let { windows.storage.streams.DataReaderLoadOperation(it) }
    }
    fun detachBuffer(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataReader_30(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun detachStream(): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataReader_31(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2b50029u, 0xb4c1u, 0x4314u, 0xa4b8fb813a2f275euL)
    }
}

class IDataWriter(ptr: COpaquePointer) : Inspectable(ptr) {
    val unstoredBufferLength: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDataWriter_6(ptr, out.ptr))
        out.value
    }
    var unicodeEncoding: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDataWriter_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDataWriter_8(ptr, value))
        }
    var byteOrder: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDataWriter_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDataWriter_10(ptr, value))
        }
    fun writeByte(value0: UByte): Unit = memScoped {
        checkHresult(abiIDataWriter_11(ptr, value0))
        Unit
    }
    fun writeBuffer(buffer: Inspectable?): Unit = memScoped {
        val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIDataWriter_13(ptr, q0))
        Unit
    }
    fun writeBuffer(buffer: Inspectable?, start: UInt, count: UInt): Unit = memScoped {
        val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIDataWriter_14(ptr, q0, start, count))
        Unit
    }
    fun writeBoolean(value0: Boolean): Unit = memScoped {
        checkHresult(abiIDataWriter_15(ptr, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun writeInt16(value0: Short): Unit = memScoped {
        checkHresult(abiIDataWriter_17(ptr, value0))
        Unit
    }
    fun writeInt32(value0: Int): Unit = memScoped {
        checkHresult(abiIDataWriter_18(ptr, value0))
        Unit
    }
    fun writeInt64(value0: Long): Unit = memScoped {
        checkHresult(abiIDataWriter_19(ptr, value0))
        Unit
    }
    fun writeUInt16(value0: UShort): Unit = memScoped {
        checkHresult(abiIDataWriter_20(ptr, value0))
        Unit
    }
    fun writeUInt32(value0: UInt): Unit = memScoped {
        checkHresult(abiIDataWriter_21(ptr, value0))
        Unit
    }
    fun writeUInt64(value0: ULong): Unit = memScoped {
        checkHresult(abiIDataWriter_22(ptr, value0))
        Unit
    }
    fun writeSingle(value0: Float): Unit = memScoped {
        checkHresult(abiIDataWriter_23(ptr, value0))
        Unit
    }
    fun writeDouble(value0: Double): Unit = memScoped {
        checkHresult(abiIDataWriter_24(ptr, value0))
        Unit
    }
    fun writeDateTime(value0: windows.foundation.DateTime): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        checkHresult(abiIDataWriter_25(ptr, byValue(s0, 8L)))
        Unit
    }
    fun writeTimeSpan(value0: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        checkHresult(abiIDataWriter_26(ptr, byValue(s0, 8L)))
        Unit
    }
    fun writeString(value0: String): UInt = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<UIntVar>()
        checkHresult(abiIDataWriter_27(ptr, h0, out.ptr))
        out.value
    }
    fun measureString(value0: String): UInt = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<UIntVar>()
        checkHresult(abiIDataWriter_28(ptr, h0, out.ptr))
        out.value
    }
    fun storeAsync(): windows.storage.streams.DataWriterStoreOperation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataWriter_29(ptr, out.ptr))
        out.value?.let { windows.storage.streams.DataWriterStoreOperation(it) }
    }
    suspend fun flushAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataWriter_30(ptr, out.ptr))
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
    fun detachBuffer(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataWriter_31(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun detachStream(): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataWriter_32(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64b89265u, 0xd341u, 0x4922u, 0xb38add4af8808c4euL)
    }
}

class IInputStream(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun readAsync(buffer: Inspectable?, count: UInt, options: UInt): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStream_6_19628(ptr, q0, count, options, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6386a7au, 0xe009u, 0x5b0bu, 0xab68a8e48b516647uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
    }
}

val IID_IAsyncOperation_IInputStream: CValue<GUID> get() = guidOf(0xa8fe0732u, 0x556du, 0x5841u, 0xb7eeb3450fb52666uL)

private fun abiIInputStreamReference_6_19649(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IInputStreamReference(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun openSequentialReadAsync(): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStreamReference_6_19649(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd0bd0125u, 0x9049u, 0x57a3u, 0xbd66e2525d98c814uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IInputStream(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43929d18u, 0x5ec9u, 0x4b5au, 0x919c4205b0c804b6uL)
    }
}

class IOutputStream(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun writeAsync(buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_6_19629(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun flushAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_7_19630(ptr, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
    }
}

private fun abiIPropertySetSerializer_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPropertySetSerializer_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IPropertySetSerializer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun serialize(propertySet: Inspectable?): windows.storage.streams.IBuffer? = memScoped {
        val q0 = propertySet?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPropertySetSerializer_6(ptr, q0, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun deserialize(propertySet: Inspectable?, buffer: Inspectable?): Unit = memScoped {
        val q0 = propertySet?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        val q1 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIPropertySetSerializer_7(ptr, q0, q1))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e8ebf1cu, 0xef3du, 0x4376u, 0xb20e5be638aeac77uL)
    }
}

class IRandomAccessStream(ptr: COpaquePointer) : Inspectable(ptr) {
    var size: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_6_19631(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRandomAccessStream_7_19632(ptr, value))
        }
    fun getInputStreamAt(position: ULong): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_8_19633(ptr, position, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun getOutputStreamAt(position: ULong): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_9_19634(ptr, position, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    val position: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_10_19635(ptr, out.ptr))
        out.value
    }
    fun seek(position: ULong): Unit = memScoped {
        checkHresult(abiIRandomAccessStream_11_19636(ptr, position))
        Unit
    }
    fun cloneStream(): windows.storage.streams.IRandomAccessStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_12_19637(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    val canRead: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_13_19638(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canWrite: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_14_19639(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
    }
}

val IID_IAsyncOperation_IRandomAccessStreamWithContentType: CValue<GUID> get() = guidOf(0xc4a57c5eu, 0x32b0u, 0x55b3u, 0xad13ce1c23041ed6uL)

private fun abiIRandomAccessStreamReference_6_19652(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IRandomAccessStreamReference(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun openReadAsync(): windows.storage.streams.IRandomAccessStreamWithContentType? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRandomAccessStreamReference_6_19652(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3dddecf4u, 0x1d39u, 0x58e8u, 0x83b1dbed541c7f35uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)
    }
}

class IRandomAccessStreamWithContentType(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc254827u, 0x4b3du, 0x438fu, 0x923210c76bc7e038uL)
    }
}

class InMemoryRandomAccessStream(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Streams.InMemoryRandomAccessStream"))
    var size: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_6_19631(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRandomAccessStream_7_19632(ptr, value))
        }
    fun getInputStreamAt(position: ULong): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_8_19633(ptr, position, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun getOutputStreamAt(position: ULong): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_9_19634(ptr, position, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    val position: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_10_19635(ptr, out.ptr))
        out.value
    }
    fun seek(position: ULong): Unit = memScoped {
        checkHresult(abiIRandomAccessStream_11_19636(ptr, position))
        Unit
    }
    fun cloneStream(): windows.storage.streams.IRandomAccessStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_12_19637(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    val canRead: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_13_19638(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canWrite: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_14_19639(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun writeAsync(buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_6_19629(query(this@InMemoryRandomAccessStream.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun flushAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_7_19630(query(this@InMemoryRandomAccessStream.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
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
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_19592(query(this@InMemoryRandomAccessStream.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    suspend fun readAsync(buffer: Inspectable?, count: UInt, options: UInt): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStream_6_19628(query(this@InMemoryRandomAccessStream.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, count, options, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6386a7au, 0xe009u, 0x5b0bu, 0xab68a8e48b516647uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
    }
}

object InputStreamOptions {
    const val None: Int = 0
    const val Partial: Int = 1
    const val ReadAhead: Int = 2
}

class InputStreamOverStream(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun readAsync(buffer: Inspectable?, count: UInt, options: UInt): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStream_6_19628(ptr, q0, count, options, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6386a7au, 0xe009u, 0x5b0bu, 0xab68a8e48b516647uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_19592(query(this@InputStreamOverStream.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
    }
}

class OutputStreamOverStream(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun writeAsync(buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_6_19629(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun flushAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_7_19630(ptr, out.ptr))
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
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_19592(query(this@OutputStreamOverStream.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
    }
}

val IID_IAsyncOperationWithProgress_UInt64_UInt64: CValue<GUID> get() = guidOf(0x8f1db6e3u, 0x6556u, 0x5516u, 0x825c1021ee27cd0cuL)

private fun abiIRandomAccessStreamStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRandomAccessStreamStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong(), address(a3))

private fun abiIRandomAccessStreamStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class RandomAccessStream(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun copyAsync(source: Inspectable?, destination: Inspectable?): ULong {
            val operation = memScoped {
                val q0 = source?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val q1 = destination?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRandomAccessStreamStatics_6(factory("Windows.Storage.Streams.RandomAccessStream", guidOf(0x524cedcfu, 0x6e29u, 0x4ce5u, 0x95736b753db66c3auL)), q0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
                memScoped {
                    val out = alloc<ULongVar>()
                    checkHresult(call1(op, 10, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun copyAsync(source: Inspectable?, destination: Inspectable?, bytesToCopy: ULong): ULong {
            val operation = memScoped {
                val q0 = source?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val q1 = destination?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRandomAccessStreamStatics_7(factory("Windows.Storage.Streams.RandomAccessStream", guidOf(0x524cedcfu, 0x6e29u, 0x4ce5u, 0x95736b753db66c3auL)), q0, q1, bytesToCopy, out.ptr))
                out.value!!
            }
            return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
                memScoped {
                    val out = alloc<ULongVar>()
                    checkHresult(call1(op, 10, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun copyAndCloseAsync(source: Inspectable?, destination: Inspectable?): ULong {
            val operation = memScoped {
                val q0 = source?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val q1 = destination?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRandomAccessStreamStatics_8(factory("Windows.Storage.Streams.RandomAccessStream", guidOf(0x524cedcfu, 0x6e29u, 0x4ce5u, 0x95736b753db66c3auL)), q0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
                memScoped {
                    val out = alloc<ULongVar>()
                    checkHresult(call1(op, 10, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

class RandomAccessStreamOverStream(ptr: COpaquePointer) : Inspectable(ptr) {
    var size: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_6_19631(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRandomAccessStream_7_19632(ptr, value))
        }
    fun getInputStreamAt(position: ULong): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_8_19633(ptr, position, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun getOutputStreamAt(position: ULong): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_9_19634(ptr, position, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    val position: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_10_19635(ptr, out.ptr))
        out.value
    }
    fun seek(position: ULong): Unit = memScoped {
        checkHresult(abiIRandomAccessStream_11_19636(ptr, position))
        Unit
    }
    fun cloneStream(): windows.storage.streams.IRandomAccessStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_12_19637(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    val canRead: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_13_19638(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canWrite: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_14_19639(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun writeAsync(buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_6_19629(query(this@RandomAccessStreamOverStream.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun flushAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_7_19630(query(this@RandomAccessStreamOverStream.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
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
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_19592(query(this@RandomAccessStreamOverStream.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    suspend fun readAsync(buffer: Inspectable?, count: UInt, options: UInt): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStream_6_19628(query(this@RandomAccessStreamOverStream.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, count, options, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6386a7au, 0xe009u, 0x5b0bu, 0xab68a8e48b516647uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
    }
}

private fun abiIRandomAccessStreamReferenceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRandomAccessStreamReferenceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRandomAccessStreamReferenceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RandomAccessStreamReference(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun openReadAsync(): windows.storage.streams.IRandomAccessStreamWithContentType? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRandomAccessStreamReference_6_19652(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3dddecf4u, 0x1d39u, 0x58e8u, 0x83b1dbed541c7f35uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)
        fun createFromFile(file: Inspectable?): windows.storage.streams.RandomAccessStreamReference? = memScoped {
            val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRandomAccessStreamReferenceStatics_6(factory("Windows.Storage.Streams.RandomAccessStreamReference", guidOf(0x857309dcu, 0x3fbfu, 0x4e7du, 0x986fef3b1a07a964uL)), q0, out.ptr))
            out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
        }
    
        fun createFromUri(uri: windows.foundation.Uri?): windows.storage.streams.RandomAccessStreamReference? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRandomAccessStreamReferenceStatics_7(factory("Windows.Storage.Streams.RandomAccessStreamReference", guidOf(0x857309dcu, 0x3fbfu, 0x4e7du, 0x986fef3b1a07a964uL)), uri?.ptr, out.ptr))
            out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
        }
    
        fun createFromStream(stream: Inspectable?): windows.storage.streams.RandomAccessStreamReference? = memScoped {
            val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRandomAccessStreamReferenceStatics_8(factory("Windows.Storage.Streams.RandomAccessStreamReference", guidOf(0x857309dcu, 0x3fbfu, 0x4e7du, 0x986fef3b1a07a964uL)), q0, out.ptr))
            out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
        }
    
    }
}

object UnicodeEncoding {
    const val Utf8: Int = 0
    const val Utf16LE: Int = 1
    const val Utf16BE: Int = 2
}

