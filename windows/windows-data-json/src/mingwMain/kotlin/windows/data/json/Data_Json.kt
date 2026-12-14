@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.data.json

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIJsonValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJsonValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJsonValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJsonValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJsonValue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJsonValue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJsonValue_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IJsonValue(ptr: COpaquePointer) : Inspectable(ptr) {
    val valueType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIJsonValue_6(ptr, out.ptr))
        out.value
    }
    fun stringify(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getNumber(): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIJsonValue_9(ptr, out.ptr))
        out.value
    }
    fun getBoolean(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIJsonValue_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getArray(): windows.data.json.JsonArray? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_11(ptr, out.ptr))
        out.value?.let { windows.data.json.JsonArray(it) }
    }
    fun getObject(): windows.data.json.JsonObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_12(ptr, out.ptr))
        out.value?.let { windows.data.json.JsonObject(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)
    }
}

private fun abiIJsonArray_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIJsonArray_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIJsonArray_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIJsonArray_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIJsonArray_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_6_4582(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_4583(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IJsonValue: CValue<GUID> get() = guidOf(0xcffabb0fu, 0x6bc4u, 0x5ff6u, 0x9b9e7a9df6c687c8uL)

private fun abiIVectorView_1_6_4584(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_4585(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IJsonValue(ptr: COpaquePointer) : ComVector<windows.data.json.IJsonValue?>(ptr) {
    override operator fun get(index: UInt): windows.data.json.IJsonValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4584(ptr, index, out.ptr))
        out.value?.let { windows.data.json.IJsonValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4585(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcffabb0fu, 0x6bc4u, 0x5ff6u, 0x9b9e7a9df6c687c8uL)
    }
}

private fun abiIVector_1_8_4586(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_4587(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_4588(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_4589(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_4590(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_4591(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_4592(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_IJsonValue: CValue<GUID> get() = guidOf(0x189eb512u, 0x5a20u, 0x5ec6u, 0x986660af96f0d23buL)

private fun abiIIterator_1_6_4593(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_4594(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_4595(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IJsonValue(ptr: COpaquePointer) : ComIterator<windows.data.json.IJsonValue?>(ptr) {
    override val current: windows.data.json.IJsonValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_4593(ptr, out.ptr))
        out.value?.let { windows.data.json.IJsonValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_4594(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_4595(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x189eb512u, 0x5a20u, 0x5ec6u, 0x986660af96f0d23buL)
    }
}

private fun abiIIterable_1_6_4596(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStringable_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJsonArrayStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class JsonArray(ptr: COpaquePointer) : ComVector<windows.data.json.IJsonValue?>(ptr) {
    constructor() : this(activate("Windows.Data.Json.JsonArray"))
    fun getObjectAt(index: UInt): windows.data.json.JsonObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonArray_6(ptr, index, out.ptr))
        out.value?.let { windows.data.json.JsonObject(it) }
    }
    fun getArrayAt(index: UInt): windows.data.json.JsonArray? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonArray_7(ptr, index, out.ptr))
        out.value?.let { windows.data.json.JsonArray(it) }
    }
    fun getStringAt(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonArray_8(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    fun getNumberAt(index: UInt): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIJsonArray_9(ptr, index, out.ptr))
        out.value
    }
    fun getBooleanAt(index: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIJsonArray_10(ptr, index, out.ptr))
        out.value.toInt() != 0
    }
    val valueType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIJsonValue_6(query(this@JsonArray.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        out.value
    }
    fun stringify(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_7(query(this@JsonArray.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        takeHstring(out.value)
    }
    fun getString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_8(query(this@JsonArray.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        takeHstring(out.value)
    }
    fun getNumber(): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIJsonValue_9(query(this@JsonArray.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        out.value
    }
    fun getBoolean(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIJsonValue_10(query(this@JsonArray.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        out.value.toInt() != 0
    }
    fun getArray(): windows.data.json.JsonArray? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_11(query(this@JsonArray.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        out.value?.let { windows.data.json.JsonArray(it) }
    }
    fun getObject(): windows.data.json.JsonObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_12(query(this@JsonArray.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        out.value?.let { windows.data.json.JsonObject(it) }
    }
    override operator fun get(index: UInt): windows.data.json.IJsonValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_4582(query(this@JsonArray.ptr, guidOf(0xd44662bcu, 0xdce3u, 0x59a8u, 0x92724b210f33908buL)), index, out.ptr))
        out.value?.let { windows.data.json.IJsonValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_4583(query(this@JsonArray.ptr, guidOf(0xd44662bcu, 0xdce3u, 0x59a8u, 0x92724b210f33908buL)), out.ptr))
        out.value
    }
    fun getView(): windows.data.json.IVectorView_IJsonValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_4586(query(this@JsonArray.ptr, guidOf(0xd44662bcu, 0xdce3u, 0x59a8u, 0x92724b210f33908buL)), out.ptr))
        out.value?.let { windows.data.json.IVectorView_IJsonValue(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)) }
        checkHresult(abiIVector_1_10_4587(query(this@JsonArray.ptr, guidOf(0xd44662bcu, 0xdce3u, 0x59a8u, 0x92724b210f33908buL)), index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)) }
        checkHresult(abiIVector_1_11_4588(query(this@JsonArray.ptr, guidOf(0xd44662bcu, 0xdce3u, 0x59a8u, 0x92724b210f33908buL)), index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_4589(query(this@JsonArray.ptr, guidOf(0xd44662bcu, 0xdce3u, 0x59a8u, 0x92724b210f33908buL)), index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)) }
        checkHresult(abiIVector_1_13_4590(query(this@JsonArray.ptr, guidOf(0xd44662bcu, 0xdce3u, 0x59a8u, 0x92724b210f33908buL)), q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_4591(query(this@JsonArray.ptr, guidOf(0xd44662bcu, 0xdce3u, 0x59a8u, 0x92724b210f33908buL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_4592(query(this@JsonArray.ptr, guidOf(0xd44662bcu, 0xdce3u, 0x59a8u, 0x92724b210f33908buL))))
        Unit
    }
    fun first(): windows.data.json.IIterator_IJsonValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_4596(query(this@JsonArray.ptr, guidOf(0xcb0492b6u, 0x4113u, 0x55cfu, 0xb2c599eb428ba493uL)), out.ptr))
        out.value?.let { windows.data.json.IIterator_IJsonValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6(query(this@JsonArray.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c1ddb6u, 0xcbdu, 0x4a9au, 0xb5d32f852dc37e81uL)
        fun parse(input: String): windows.data.json.JsonArray? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJsonArrayStatics_6(factory("Windows.Data.Json.JsonArray", guidOf(0xdb1434a9u, 0xe164u, 0x499fu, 0x93e28a8f49bb90bauL)), h0, out.ptr))
            out.value?.let { windows.data.json.JsonArray(it) }
        }
    
    }
}

private fun abiIJsonErrorStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class JsonError(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getJsonStatus(hresult: Int): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIJsonErrorStatics2_6(factory("Windows.Data.Json.JsonError", guidOf(0x404030dau, 0x87d0u, 0x436cu, 0x83abfc7b12c0cc26uL)), hresult, out.ptr))
            out.value
        }
    
    }
}

object JsonErrorStatus {
    const val Unknown: Int = 0
    const val InvalidJsonString: Int = 1
    const val InvalidJsonNumber: Int = 2
    const val JsonValueNotFound: Int = 3
    const val ImplementationLimit: Int = 4
}

private fun abiIJsonObject_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIJsonObject_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIJsonObject_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIJsonObject_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIJsonObject_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIJsonObject_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIJsonObject_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_6_4607(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_4608(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_4609(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_IJsonValue: CValue<GUID> get() = guidOf(0xeecd690cu, 0x1ff3u, 0x529fu, 0x923f9b1c31fd3d0fuL)

private fun abiIMapView_2_6_4610(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_4611(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_4612(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_IJsonValue(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.data.json.IJsonValue? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_4610(ptr, h0, out.ptr))
        out.value?.let { windows.data.json.IJsonValue(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_4611(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_4612(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeecd690cu, 0x1ff3u, 0x529fu, 0x923f9b1c31fd3d0fuL)
    }
}

private fun abiIMap_2_9_4613(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_4614(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_4615(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_4616(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_IKeyValuePair_String_IJsonValue: CValue<GUID> get() = guidOf(0xf948eac5u, 0x33ebu, 0x50f5u, 0xb5afe7cecf0e4501uL)

val IID_IKeyValuePair_String_IJsonValue: CValue<GUID> get() = guidOf(0x4deecc89u, 0xb0b8u, 0x5ee8u, 0xa51d1c25ad9a5b01uL)

private fun abiIKeyValuePair_2_6_4617(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_4618(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_IJsonValue(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_4617(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: windows.data.json.IJsonValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_4618(ptr, out.ptr))
        out.value?.let { windows.data.json.IJsonValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4deecc89u, 0xb0b8u, 0x5ee8u, 0xa51d1c25ad9a5b01uL)
    }
}

class IIterator_IKeyValuePair_String_IJsonValue(ptr: COpaquePointer) : ComIterator<windows.data.json.IKeyValuePair_String_IJsonValue?>(ptr) {
    override val current: windows.data.json.IKeyValuePair_String_IJsonValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_4593(ptr, out.ptr))
        out.value?.let { windows.data.json.IKeyValuePair_String_IJsonValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_4594(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_4595(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf948eac5u, 0x33ebu, 0x50f5u, 0xb5afe7cecf0e4501uL)
    }
}

private fun abiIJsonObjectWithDefaultValues_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIJsonObjectWithDefaultValues_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIJsonObjectWithDefaultValues_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIJsonObjectWithDefaultValues_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIJsonObjectWithDefaultValues_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIJsonObjectWithDefaultValues_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIJsonObjectStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class JsonObject(ptr: COpaquePointer) : ComIterable<windows.data.json.IKeyValuePair_String_IJsonValue?>(ptr) {
    constructor() : this(activate("Windows.Data.Json.JsonObject"))
    fun getNamedValue(name: String): windows.data.json.JsonValue? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonObject_6(ptr, h0, out.ptr))
        out.value?.let { windows.data.json.JsonValue(it) }
    }
    fun setNamedValue(name: String, value0: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(name)
        val q1 = value0?.let { query(it.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)) }
        checkHresult(abiIJsonObject_7(ptr, h0, q1))
        Unit
    }
    fun getNamedObject(name: String): windows.data.json.JsonObject? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonObject_8(ptr, h0, out.ptr))
        out.value?.let { windows.data.json.JsonObject(it) }
    }
    fun getNamedArray(name: String): windows.data.json.JsonArray? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonObject_9(ptr, h0, out.ptr))
        out.value?.let { windows.data.json.JsonArray(it) }
    }
    fun getNamedString(name: String): String = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonObject_10(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    fun getNamedNumber(name: String): Double = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<DoubleVar>()
        checkHresult(abiIJsonObject_11(ptr, h0, out.ptr))
        out.value
    }
    fun getNamedBoolean(name: String): Boolean = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<UByteVar>()
        checkHresult(abiIJsonObject_12(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    val valueType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIJsonValue_6(query(this@JsonObject.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        out.value
    }
    fun stringify(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_7(query(this@JsonObject.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        takeHstring(out.value)
    }
    fun getString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_8(query(this@JsonObject.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        takeHstring(out.value)
    }
    fun getNumber(): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIJsonValue_9(query(this@JsonObject.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        out.value
    }
    fun getBoolean(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIJsonValue_10(query(this@JsonObject.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        out.value.toInt() != 0
    }
    fun getArray(): windows.data.json.JsonArray? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_11(query(this@JsonObject.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        out.value?.let { windows.data.json.JsonArray(it) }
    }
    fun getObject(): windows.data.json.JsonObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_12(query(this@JsonObject.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)), out.ptr))
        out.value?.let { windows.data.json.JsonObject(it) }
    }
    fun lookup(key: String): windows.data.json.IJsonValue? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_4607(query(this@JsonObject.ptr, guidOf(0xc9d9a725u, 0x786bu, 0x5113u, 0xb4b79b61764c220buL)), h0, out.ptr))
        out.value?.let { windows.data.json.IJsonValue(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_4608(query(this@JsonObject.ptr, guidOf(0xc9d9a725u, 0x786bu, 0x5113u, 0xb4b79b61764c220buL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_4609(query(this@JsonObject.ptr, guidOf(0xc9d9a725u, 0x786bu, 0x5113u, 0xb4b79b61764c220buL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.data.json.IMapView_String_IJsonValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_4613(query(this@JsonObject.ptr, guidOf(0xc9d9a725u, 0x786bu, 0x5113u, 0xb4b79b61764c220buL)), out.ptr))
        out.value?.let { windows.data.json.IMapView_String_IJsonValue(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val q1 = value0?.let { query(it.ptr, guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_4614(query(this@JsonObject.ptr, guidOf(0xc9d9a725u, 0x786bu, 0x5113u, 0xb4b79b61764c220buL)), h0, q1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_4615(query(this@JsonObject.ptr, guidOf(0xc9d9a725u, 0x786bu, 0x5113u, 0xb4b79b61764c220buL)), h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_4616(query(this@JsonObject.ptr, guidOf(0xc9d9a725u, 0x786bu, 0x5113u, 0xb4b79b61764c220buL))))
        Unit
    }
    override fun first(): windows.data.json.IIterator_IKeyValuePair_String_IJsonValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_4596(query(this@JsonObject.ptr, guidOf(0xdfabb6e1u, 0x411u, 0x5a8fu, 0xaa87354e7110f099uL)), out.ptr))
        out.value?.let { windows.data.json.IIterator_IKeyValuePair_String_IJsonValue(it) }
    }
    fun getNamedValue(name: String, defaultValue: windows.data.json.JsonValue?): windows.data.json.JsonValue? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonObjectWithDefaultValues_6(query(this@JsonObject.ptr, guidOf(0xd960d2a2u, 0xb7f0u, 0x4f00u, 0x8e44d82cf415ea13uL)), h0, defaultValue?.ptr, out.ptr))
        out.value?.let { windows.data.json.JsonValue(it) }
    }
    fun getNamedObject(name: String, defaultValue: windows.data.json.JsonObject?): windows.data.json.JsonObject? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonObjectWithDefaultValues_7(query(this@JsonObject.ptr, guidOf(0xd960d2a2u, 0xb7f0u, 0x4f00u, 0x8e44d82cf415ea13uL)), h0, defaultValue?.ptr, out.ptr))
        out.value?.let { windows.data.json.JsonObject(it) }
    }
    fun getNamedString(name: String, defaultValue: String): String = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(defaultValue)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonObjectWithDefaultValues_8(query(this@JsonObject.ptr, guidOf(0xd960d2a2u, 0xb7f0u, 0x4f00u, 0x8e44d82cf415ea13uL)), h0, h1, out.ptr))
        takeHstring(out.value)
    }
    fun getNamedArray(name: String, defaultValue: windows.data.json.JsonArray?): windows.data.json.JsonArray? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonObjectWithDefaultValues_9(query(this@JsonObject.ptr, guidOf(0xd960d2a2u, 0xb7f0u, 0x4f00u, 0x8e44d82cf415ea13uL)), h0, defaultValue?.ptr, out.ptr))
        out.value?.let { windows.data.json.JsonArray(it) }
    }
    fun getNamedNumber(name: String, defaultValue: Double): Double = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<DoubleVar>()
        checkHresult(abiIJsonObjectWithDefaultValues_10(query(this@JsonObject.ptr, guidOf(0xd960d2a2u, 0xb7f0u, 0x4f00u, 0x8e44d82cf415ea13uL)), h0, defaultValue, out.ptr))
        out.value
    }
    fun getNamedBoolean(name: String, defaultValue: Boolean): Boolean = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<UByteVar>()
        checkHresult(abiIJsonObjectWithDefaultValues_11(query(this@JsonObject.ptr, guidOf(0xd960d2a2u, 0xb7f0u, 0x4f00u, 0x8e44d82cf415ea13uL)), h0, (if (defaultValue) 1 else 0).toUByte(), out.ptr))
        out.value.toInt() != 0
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6(query(this@JsonObject.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64e24ddu, 0x29c2u, 0x4f83u, 0x9ac19ee11578beb3uL)
        fun parse(input: String): windows.data.json.JsonObject? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJsonObjectStatics_6(factory("Windows.Data.Json.JsonObject", guidOf(0x2289f159u, 0x54deu, 0x45d8u, 0xabcc22603fa066a0uL)), h0, out.ptr))
            out.value?.let { windows.data.json.JsonObject(it) }
        }
    
    }
}

private fun abiIJsonValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIJsonValueStatics_8(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIJsonValueStatics_9(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIJsonValueStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIJsonValueStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class JsonValue(ptr: COpaquePointer) : Inspectable(ptr) {
    val valueType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIJsonValue_6(ptr, out.ptr))
        out.value
    }
    fun stringify(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getNumber(): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIJsonValue_9(ptr, out.ptr))
        out.value
    }
    fun getBoolean(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIJsonValue_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getArray(): windows.data.json.JsonArray? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_11(ptr, out.ptr))
        out.value?.let { windows.data.json.JsonArray(it) }
    }
    fun getObject(): windows.data.json.JsonObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJsonValue_12(ptr, out.ptr))
        out.value?.let { windows.data.json.JsonObject(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6(query(this@JsonValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3219ecbu, 0xf0b3u, 0x4dcdu, 0xbeee19d48cd3ed1euL)
        fun parse(input: String): windows.data.json.JsonValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJsonValueStatics_6(factory("Windows.Data.Json.JsonValue", guidOf(0x5f6b544au, 0x2f53u, 0x48e1u, 0x91a3f78b50a6345cuL)), h0, out.ptr))
            out.value?.let { windows.data.json.JsonValue(it) }
        }
    
        fun createBooleanValue(input: Boolean): windows.data.json.JsonValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJsonValueStatics_8(factory("Windows.Data.Json.JsonValue", guidOf(0x5f6b544au, 0x2f53u, 0x48e1u, 0x91a3f78b50a6345cuL)), (if (input) 1 else 0).toUByte(), out.ptr))
            out.value?.let { windows.data.json.JsonValue(it) }
        }
    
        fun createNumberValue(input: Double): windows.data.json.JsonValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJsonValueStatics_9(factory("Windows.Data.Json.JsonValue", guidOf(0x5f6b544au, 0x2f53u, 0x48e1u, 0x91a3f78b50a6345cuL)), input, out.ptr))
            out.value?.let { windows.data.json.JsonValue(it) }
        }
    
        fun createStringValue(input: String): windows.data.json.JsonValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJsonValueStatics_10(factory("Windows.Data.Json.JsonValue", guidOf(0x5f6b544au, 0x2f53u, 0x48e1u, 0x91a3f78b50a6345cuL)), h0, out.ptr))
            out.value?.let { windows.data.json.JsonValue(it) }
        }
    
        fun createNullValue(): windows.data.json.JsonValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJsonValueStatics2_6(factory("Windows.Data.Json.JsonValue", guidOf(0x1d9ecbe4u, 0x3fe8u, 0x4335u, 0x839293d8e36865f0uL)), out.ptr))
            out.value?.let { windows.data.json.JsonValue(it) }
        }
    
    }
}

object JsonValueType {
    const val Null: Int = 0
    const val Boolean: Int = 1
    const val Number: Int = 2
    const val String: Int = 3
    const val Array: Int = 4
    const val Object: Int = 5
}

