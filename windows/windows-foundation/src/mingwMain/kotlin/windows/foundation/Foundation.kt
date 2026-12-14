@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.foundation

import kotlinx.cinterop.*
import windows.runtime.*

object AsyncStatus {
    const val Canceled: Int = 2
    const val Completed: Int = 1
    const val Error: Int = 3
    const val Started: Int = 0
}

data class DateTime(val universalTime: Long) {
    fun write(memory: COpaquePointer) {
        fieldAt<LongVar>(memory, 0L).value = universalTime
    }

    companion object {
        fun read(memory: COpaquePointer): DateTime = DateTime(fieldAt<LongVar>(memory, 0L).value)
    }
}

private fun abiIDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIClosable_6_8985(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDeferralFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class Deferral(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(handler0: () -> Unit) : this(newDeferral0(handler0))
    fun complete(): Unit = memScoped {
        checkHresult(abiIDeferral_6(ptr))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_8985(query(this@Deferral.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6269732u, 0x3b7fu, 0x46a7u, 0xb40b4fdca2a2c693uL)
    }
}

private fun newDeferral0(handler0: () -> Unit): COpaquePointer = memScoped {
    val d0 = delegate0(guidOf(0xed32a372u, 0xf3c8u, 0x4faau, 0x9cfb470148da3888uL)) {
        handler0()
    }
    defer { releaseRef(d0) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDeferralFactory_6(factory("Windows.Foundation.Deferral", guidOf(0x65a1ecc5u, 0x3fb5u, 0x4832u, 0x8ca9f061b281d13auL)), d0, out.ptr))
    out.value!!
}

data class EventRegistrationToken(val value: Long) {
    fun write(memory: COpaquePointer) {
        fieldAt<LongVar>(memory, 0L).value = value
    }

    companion object {
        fun read(memory: COpaquePointer): EventRegistrationToken = EventRegistrationToken(fieldAt<LongVar>(memory, 0L).value)
    }
}

class GuidHelper(ptr: COpaquePointer) : Inspectable(ptr) {
}

data class HResult(val value: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = value
    }

    companion object {
        fun read(memory: COpaquePointer): HResult = HResult(fieldAt<IntVar>(memory, 0L).value)
    }
}

private fun abiIAsyncAction_8_8987(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IAsyncAction(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getResults(): Unit = memScoped {
        checkHresult(abiIAsyncAction_8_8987(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a648006u, 0x843au, 0x4da9u, 0x865b9d26e5dfad7buL)
    }
}

private fun abiIAsyncInfo_6_8988(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncInfo_7_8989(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncInfo_8_8990(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncInfo_9_8991(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAsyncInfo_10_8992(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IAsyncInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAsyncInfo_6_8988(ptr, out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAsyncInfo_7_8989(ptr, out.ptr))
        out.value
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAsyncInfo_8_8990(ptr, out))
        windows.foundation.HResult.read(out)
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_9_8991(ptr))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_10_8992(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

class IClosable(ptr: COpaquePointer) : Inspectable(ptr) {
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_8985(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL)
    }
}

private fun abiIGetActivationFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IGetActivationFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getActivationFactory(activatableClassId: String): Inspectable? = memScoped {
        val h0 = hstringOf(activatableClassId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGetActivationFactory_6(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4edb8ee2u, 0x96ddu, 0x49a7u, 0x94f74607ddab8e3cuL)
    }
}

private fun abiIMemoryBuffer_6_8994(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMemoryBuffer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6_8994(ptr, out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)
    }
}

private fun abiIMemoryBufferReference_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMemoryBufferReference(ptr: COpaquePointer) : Inspectable(ptr) {
    val capacity: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMemoryBufferReference_6(ptr, out.ptr))
        out.value
    }
    fun onClosed(handler: (windows.foundation.IMemoryBufferReference?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xf4637d4au, 0x760u, 0x5431u, 0xbfc024eb1d4f6c4fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.foundation.IMemoryBufferReference(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbc4dd29u, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)
    }
}

private fun abiIPropertyValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValue_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class TimeSpan(val duration: Long) {
    fun write(memory: COpaquePointer) {
        fieldAt<LongVar>(memory, 0L).value = duration
    }

    companion object {
        fun read(memory: COpaquePointer): TimeSpan = TimeSpan(fieldAt<LongVar>(memory, 0L).value)
    }
}

private fun abiIPropertyValue_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class Point(val x: Float, val y: Float) {
    fun write(memory: COpaquePointer) {
        fieldAt<FloatVar>(memory, 0L).value = x
        fieldAt<FloatVar>(memory, 4L).value = y
    }

    companion object {
        fun read(memory: COpaquePointer): Point = Point(fieldAt<FloatVar>(memory, 0L).value, fieldAt<FloatVar>(memory, 4L).value)
    }
}

private fun abiIPropertyValue_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class Size(val width: Float, val height: Float) {
    fun write(memory: COpaquePointer) {
        fieldAt<FloatVar>(memory, 0L).value = width
        fieldAt<FloatVar>(memory, 4L).value = height
    }

    companion object {
        fun read(memory: COpaquePointer): Size = Size(fieldAt<FloatVar>(memory, 0L).value, fieldAt<FloatVar>(memory, 4L).value)
    }
}

private fun abiIPropertyValue_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class Rect(val x: Float, val y: Float, val width: Float, val height: Float) {
    fun write(memory: COpaquePointer) {
        fieldAt<FloatVar>(memory, 0L).value = x
        fieldAt<FloatVar>(memory, 4L).value = y
        fieldAt<FloatVar>(memory, 8L).value = width
        fieldAt<FloatVar>(memory, 12L).value = height
    }

    companion object {
        fun read(memory: COpaquePointer): Rect = Rect(fieldAt<FloatVar>(memory, 0L).value, fieldAt<FloatVar>(memory, 4L).value, fieldAt<FloatVar>(memory, 8L).value, fieldAt<FloatVar>(memory, 12L).value)
    }
}

class IPropertyValue(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPropertyValue_6(ptr, out.ptr))
        out.value
    }
    val isNumericScalar: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPropertyValue_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getUInt8(): UByte = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPropertyValue_8(ptr, out.ptr))
        out.value
    }
    fun getInt16(): Short = memScoped {
        val out = alloc<ShortVar>()
        checkHresult(abiIPropertyValue_9(ptr, out.ptr))
        out.value
    }
    fun getUInt16(): UShort = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIPropertyValue_10(ptr, out.ptr))
        out.value
    }
    fun getInt32(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPropertyValue_11(ptr, out.ptr))
        out.value
    }
    fun getUInt32(): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPropertyValue_12(ptr, out.ptr))
        out.value
    }
    fun getInt64(): Long = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIPropertyValue_13(ptr, out.ptr))
        out.value
    }
    fun getUInt64(): ULong = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPropertyValue_14(ptr, out.ptr))
        out.value
    }
    fun getSingle(): Float = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPropertyValue_15(ptr, out.ptr))
        out.value
    }
    fun getDouble(): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPropertyValue_16(ptr, out.ptr))
        out.value
    }
    fun getChar16(): Char = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIPropertyValue_17(ptr, out.ptr))
        out.value.toInt().toChar()
    }
    fun getBoolean(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPropertyValue_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPropertyValue_19(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getDateTime(): windows.foundation.DateTime = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyValue_21(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun getTimeSpan(): windows.foundation.TimeSpan = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyValue_22(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun getPoint(): windows.foundation.Point = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyValue_23(ptr, out))
        windows.foundation.Point.read(out)
    }
    fun getSize(): windows.foundation.Size = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyValue_24(ptr, out))
        windows.foundation.Size.read(out)
    }
    fun getRect(): windows.foundation.Rect = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPropertyValue_25(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bd682ddu, 0x7554u, 0x40e9u, 0x9a9b82654ede7e62uL)
    }
}

private fun abiIStringable_6_9015(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IStringable(ptr: COpaquePointer) : Inspectable(ptr) {
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_9015(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)
    }
}

private fun abiIWwwFormUrlDecoderEntry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWwwFormUrlDecoderEntry_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWwwFormUrlDecoderEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWwwFormUrlDecoderEntry_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWwwFormUrlDecoderEntry_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x125e7431u, 0xf678u, 0x4e8eu, 0xb67020a9b06c512duL)
    }
}

private fun abiIMemoryBufferFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class MemoryBuffer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(capacity: UInt) : this(newMemoryBuffer0(capacity))
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6_8994(ptr, out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_8985(query(this@MemoryBuffer.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)
    }
}

private fun newMemoryBuffer0(capacity: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMemoryBufferFactory_6(factory("Windows.Foundation.MemoryBuffer", guidOf(0xfbc4dd2bu, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), capacity, out.ptr))
    out.value!!
}

object PropertyType {
    const val Empty: Int = 0
    const val UInt8: Int = 1
    const val Int16: Int = 2
    const val UInt16: Int = 3
    const val Int32: Int = 4
    const val UInt32: Int = 5
    const val Int64: Int = 6
    const val UInt64: Int = 7
    const val Single: Int = 8
    const val Double: Int = 9
    const val Char16: Int = 10
    const val Boolean: Int = 11
    const val String: Int = 12
    const val Inspectable: Int = 13
    const val DateTime: Int = 14
    const val TimeSpan: Int = 15
    const val Guid: Int = 16
    const val Point: Int = 17
    const val Size: Int = 18
    const val Rect: Int = 19
    const val OtherType: Int = 20
    const val UInt8Array: Int = 1025
    const val Int16Array: Int = 1026
    const val UInt16Array: Int = 1027
    const val Int32Array: Int = 1028
    const val UInt32Array: Int = 1029
    const val Int64Array: Int = 1030
    const val UInt64Array: Int = 1031
    const val SingleArray: Int = 1032
    const val DoubleArray: Int = 1033
    const val Char16Array: Int = 1034
    const val BooleanArray: Int = 1035
    const val StringArray: Int = 1036
    const val InspectableArray: Int = 1037
    const val DateTimeArray: Int = 1038
    const val TimeSpanArray: Int = 1039
    const val GuidArray: Int = 1040
    const val PointArray: Int = 1041
    const val SizeArray: Int = 1042
    const val RectArray: Int = 1043
    const val OtherTypeArray: Int = 1044
}

private fun abiIPropertyValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyValueStatics_7(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyValueStatics_8(self: COpaquePointer?, a0: Short, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyValueStatics_9(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyValueStatics_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPropertyValueStatics_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyValueStatics_12(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPropertyValueStatics_13(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIPropertyValueStatics_14(self: COpaquePointer?, a0: Float, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPropertyValueStatics_15(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPropertyValueStatics_16(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyValueStatics_17(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyValueStatics_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPropertyValueStatics_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPropertyValueStatics_21(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPropertyValueStatics_22(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPropertyValueStatics_23(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPropertyValueStatics_24(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPropertyValueStatics_25(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class PropertyValue(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun createEmpty(): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_6(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createUInt8(value0: UByte): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_7(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), value0, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createInt16(value0: Short): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_8(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), value0, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createUInt16(value0: UShort): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_9(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), value0, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createInt32(value0: Int): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_10(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), value0, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createUInt32(value0: UInt): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_11(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), value0, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createInt64(value0: Long): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_12(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), value0, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createUInt64(value0: ULong): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_13(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), value0, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createSingle(value0: Float): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_14(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), value0, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createDouble(value0: Double): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_15(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), value0, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createChar16(value0: Char): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_16(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), value0.code.toUShort(), out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createBoolean(value0: Boolean): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_17(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), (if (value0) 1 else 0).toUByte(), out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createString(value0: String): Inspectable? = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_18(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), h0, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createInspectable(value0: Inspectable?): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_19(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), value0?.ptr, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createDateTime(value0: windows.foundation.DateTime): Inspectable? = memScoped {
            val s0 = allocArray<LongVar>(1)
            value0.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_21(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), byValue(s0, 8L), out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createTimeSpan(value0: windows.foundation.TimeSpan): Inspectable? = memScoped {
            val s0 = allocArray<LongVar>(1)
            value0.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_22(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), byValue(s0, 8L), out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createPoint(value0: windows.foundation.Point): Inspectable? = memScoped {
            val s0 = allocArray<LongVar>(1)
            value0.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_23(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), byValue(s0, 8L), out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createSize(value0: windows.foundation.Size): Inspectable? = memScoped {
            val s0 = allocArray<LongVar>(1)
            value0.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_24(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), byValue(s0, 8L), out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun createRect(value0: windows.foundation.Rect): Inspectable? = memScoped {
            val s0 = allocArray<LongVar>(2)
            value0.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyValueStatics_25(factory("Windows.Foundation.PropertyValue", guidOf(0x629bdbc8u, 0xd932u, 0x4ff4u, 0x96b98d96c5c1e858uL)), byValue(s0, 16L), out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
    }
}

private fun abiIUriRuntimeClass_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClass_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUriRuntimeClass_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUriRuntimeClassWithAbsoluteCanonicalUri_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriRuntimeClassWithAbsoluteCanonicalUri_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriEscapeStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUriEscapeStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUriRuntimeClassFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUriRuntimeClassFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class Uri(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(uri: String) : this(newUri0(uri))
    constructor(baseUri: String, relativeUri: String) : this(newUri1(baseUri, relativeUri))
    val absoluteUri: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayUri: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val domain: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val extension: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val fragment: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val host: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val password: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val path: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val query: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    val queryParsed: windows.foundation.WwwFormUrlDecoder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_15(ptr, out.ptr))
        out.value?.let { windows.foundation.WwwFormUrlDecoder(it) }
    }
    val rawUri: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_16(ptr, out.ptr))
        takeHstring(out.value)
    }
    val schemeName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_17(ptr, out.ptr))
        takeHstring(out.value)
    }
    val userName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_18(ptr, out.ptr))
        takeHstring(out.value)
    }
    val port: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUriRuntimeClass_19(ptr, out.ptr))
        out.value
    }
    val suspicious: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUriRuntimeClass_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun equals(pUri: windows.foundation.Uri?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUriRuntimeClass_21(ptr, pUri?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun combineUri(relativeUri: String): windows.foundation.Uri? = memScoped {
        val h0 = hstringOf(relativeUri)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClass_22(ptr, h0, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val absoluteCanonicalUri: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClassWithAbsoluteCanonicalUri_6(query(this@Uri.ptr, guidOf(0x758d9661u, 0x221cu, 0x480fu, 0xa33950656673f46fuL)), out.ptr))
        takeHstring(out.value)
    }
    val displayIri: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriRuntimeClassWithAbsoluteCanonicalUri_7(query(this@Uri.ptr, guidOf(0x758d9661u, 0x221cu, 0x480fu, 0xa33950656673f46fuL)), out.ptr))
        takeHstring(out.value)
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_9015(query(this@Uri.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e365e57u, 0x48b2u, 0x4160u, 0x956fc7385120bbfcuL)
        fun unescapeComponent(toUnescape: String): String = memScoped {
            val h0 = hstringOf(toUnescape)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUriEscapeStatics_6(factory("Windows.Foundation.Uri", guidOf(0xc1d432bau, 0xc824u, 0x4452u, 0xa7fd512bc3bbe9a1uL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
        fun escapeComponent(toEscape: String): String = memScoped {
            val h0 = hstringOf(toEscape)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUriEscapeStatics_7(factory("Windows.Foundation.Uri", guidOf(0xc1d432bau, 0xc824u, 0x4452u, 0xa7fd512bc3bbe9a1uL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun newUri0(uri: String): COpaquePointer = memScoped {
    val h0 = hstringOf(uri)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUriRuntimeClassFactory_6(factory("Windows.Foundation.Uri", guidOf(0x44a9796fu, 0x723eu, 0x4fdfu, 0xa218033e75b0c084uL)), h0, out.ptr))
    out.value!!
}

private fun newUri1(baseUri: String, relativeUri: String): COpaquePointer = memScoped {
    val h0 = hstringOf(baseUri)
    val h1 = hstringOf(relativeUri)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUriRuntimeClassFactory_7(factory("Windows.Foundation.Uri", guidOf(0x44a9796fu, 0x723eu, 0x4fdfu, 0xa218033e75b0c084uL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiIWwwFormUrlDecoderRuntimeClass_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVectorView_1_6_9062(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_9063(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterator_IWwwFormUrlDecoderEntry: CValue<GUID> get() = guidOf(0x32e54295u, 0x373cu, 0x50cbu, 0x80a1468a990ca780uL)

private fun abiIIterator_1_6_9064(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_9065(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_9066(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IWwwFormUrlDecoderEntry(ptr: COpaquePointer) : ComIterator<windows.foundation.IWwwFormUrlDecoderEntry?>(ptr) {
    override val current: windows.foundation.IWwwFormUrlDecoderEntry? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_9064(ptr, out.ptr))
        out.value?.let { windows.foundation.IWwwFormUrlDecoderEntry(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_9065(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_9066(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32e54295u, 0x373cu, 0x50cbu, 0x80a1468a990ca780uL)
    }
}

private fun abiIIterable_1_6_9067(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWwwFormUrlDecoderRuntimeClassFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WwwFormUrlDecoder(ptr: COpaquePointer) : ComVector<windows.foundation.IWwwFormUrlDecoderEntry?>(ptr) {
    constructor(query: String) : this(newWwwFormUrlDecoder0(query))
    fun getFirstValueByName(name: String): String = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWwwFormUrlDecoderRuntimeClass_6(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    override operator fun get(index: UInt): windows.foundation.IWwwFormUrlDecoderEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9062(query(this@WwwFormUrlDecoder.ptr, guidOf(0xb1f00d3bu, 0x1f06u, 0x5117u, 0x93ea2a0d79116701uL)), index, out.ptr))
        out.value?.let { windows.foundation.IWwwFormUrlDecoderEntry(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9063(query(this@WwwFormUrlDecoder.ptr, guidOf(0xb1f00d3bu, 0x1f06u, 0x5117u, 0x93ea2a0d79116701uL)), out.ptr))
        out.value
    }
    fun first(): windows.foundation.IIterator_IWwwFormUrlDecoderEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_9067(query(this@WwwFormUrlDecoder.ptr, guidOf(0x876be83bu, 0x7218u, 0x5bfbu, 0xa16983152ef7e146uL)), out.ptr))
        out.value?.let { windows.foundation.IIterator_IWwwFormUrlDecoderEntry(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd45a0451u, 0xf225u, 0x4542u, 0x92960e1df5d254dfuL)
    }
}

private fun newWwwFormUrlDecoder0(query: String): COpaquePointer = memScoped {
    val h0 = hstringOf(query)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWwwFormUrlDecoderRuntimeClassFactory_6(factory("Windows.Foundation.WwwFormUrlDecoder", guidOf(0x5b8c6b3du, 0x24aeu, 0x41b5u, 0xa1bff0c3d544845buL)), h0, out.ptr))
    out.value!!
}

class WwwFormUrlDecoderEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWwwFormUrlDecoderEntry_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWwwFormUrlDecoderEntry_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x125e7431u, 0xf678u, 0x4e8eu, 0xb67020a9b06c512duL)
    }
}

