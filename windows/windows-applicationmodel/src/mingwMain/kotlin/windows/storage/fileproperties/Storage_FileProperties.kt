@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.storage.fileproperties

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIBasicProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBasicProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBasicProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_19032(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_19033(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_19034(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_19032(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_19033(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_19034(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_19035(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.storage.fileproperties.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_19035(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_IMap_String_Object: CValue<GUID> get() = guidOf(0x127e39c7u, 0x7c1u, 0x58e5u, 0xb48e3a4729839fecuL)

private fun abiIStorageItemExtraProperties_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_6_19037(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_19038(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_19039(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_19040(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_19041(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_19042(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_19040(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_19041(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_19042(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIMap_2_9_19043(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_19044(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_19045(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_19046(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_19037(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_19038(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_19039(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.storage.fileproperties.IMapView_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_19043(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IMapView_String_Object(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_19044(ptr, h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_19045(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_19046(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)
    }
}

val IID_IIterable_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)

val IID_IIterator_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)

val IID_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)

private fun abiIKeyValuePair_2_6_19047(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_19048(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_19047(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_19048(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)
    }
}

class IIterator_IKeyValuePair_String_Object(ptr: COpaquePointer) : ComIterator<windows.storage.fileproperties.IKeyValuePair_String_Object?>(ptr) {
    override val current: windows.storage.fileproperties.IKeyValuePair_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_19032(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IKeyValuePair_String_Object(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_19033(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_19034(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)
    }
}

class IIterable_IKeyValuePair_String_Object(ptr: COpaquePointer) : ComIterable<windows.storage.fileproperties.IKeyValuePair_String_Object?>(ptr) {
    override fun first(): windows.storage.fileproperties.IIterator_IKeyValuePair_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_19035(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IIterator_IKeyValuePair_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)
    }
}

private fun abiIStorageItemExtraProperties_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageItemExtraProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BasicProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIBasicProperties_6(ptr, out.ptr))
        out.value
    }
    val dateModified: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBasicProperties_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val itemDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBasicProperties_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    suspend fun retrievePropertiesAsync(propertiesToRetrieve: Inspectable?): windows.storage.fileproperties.IMap_String_Object? {
        val operation = memScoped {
            val q0 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_6(query(this@BasicProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7344f356u, 0x8399u, 0x5756u, 0xa2f8abd50c4146ffuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.IMap_String_Object(it) }
            }
        }
    }
    suspend fun savePropertiesAsync(propertiesToSave: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = propertiesToSave?.let { query(it.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_7(query(this@BasicProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun savePropertiesAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_8(query(this@BasicProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd05d55dbu, 0x785eu, 0x4a66u, 0xbe029beec58aea81uL)
    }
}

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_19051(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_19052(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_19053(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_19054(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19053(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19054(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_19055(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_19056(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_19057(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_19058(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_19059(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_19060(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_19061(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19051(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19052(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.storage.fileproperties.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19055(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_19056(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_19057(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19058(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_19059(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19060(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19061(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIDocumentProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDocumentProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDocumentProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDocumentProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDocumentProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDocumentProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DocumentProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val author: windows.storage.fileproperties.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDocumentProperties_6(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVector_String(it) }
    }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDocumentProperties_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDocumentProperties_8(ptr, h0))
        }
    val keywords: windows.storage.fileproperties.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDocumentProperties_9(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVector_String(it) }
    }
    var comment: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDocumentProperties_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDocumentProperties_11(ptr, h0))
        }
    suspend fun retrievePropertiesAsync(propertiesToRetrieve: Inspectable?): windows.storage.fileproperties.IMap_String_Object? {
        val operation = memScoped {
            val q0 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_6(query(this@DocumentProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7344f356u, 0x8399u, 0x5756u, 0xa2f8abd50c4146ffuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.IMap_String_Object(it) }
            }
        }
    }
    suspend fun savePropertiesAsync(propertiesToSave: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = propertiesToSave?.let { query(it.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_7(query(this@DocumentProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun savePropertiesAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_8(query(this@DocumentProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7eab19bcu, 0x1821u, 0x4923u, 0xb4a90aea404d0070uL)
    }
}

val IID_IAsyncOperation_Geopoint: CValue<GUID> get() = guidOf(0x3723e070u, 0xc2aeu, 0x538fu, 0x846e0f9d280310c0uL)

private fun abiIGeotagHelperStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGeotagHelperStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIGeotagHelperStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class GeotagHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun getGeotagAsync(file: Inspectable?): windows.devices.geolocation.Geopoint? {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGeotagHelperStatics_6(factory("Windows.Storage.FileProperties.GeotagHelper", guidOf(0x41493244u, 0x2524u, 0x4655u, 0x86a6ed16f5fc716buL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4b5f2f60u, 0x19b1u, 0x5566u, 0x9df692a42235cbf9uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.geolocation.Geopoint(it) }
                }
            }
        }
    
        suspend fun setGeotagFromGeolocatorAsync(file: Inspectable?, geolocator: windows.devices.geolocation.Geolocator?): Unit {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGeotagHelperStatics_7(factory("Windows.Storage.FileProperties.GeotagHelper", guidOf(0x41493244u, 0x2524u, 0x4655u, 0x86a6ed16f5fc716buL)), q0, geolocator?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun setGeotagAsync(file: Inspectable?, geopoint: windows.devices.geolocation.Geopoint?): Unit {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGeotagHelperStatics_8(factory("Windows.Storage.FileProperties.GeotagHelper", guidOf(0x41493244u, 0x2524u, 0x4655u, 0x86a6ed16f5fc716buL)), q0, geopoint?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

class IStorageItemExtraProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun retrievePropertiesAsync(propertiesToRetrieve: Inspectable?): windows.storage.fileproperties.IMap_String_Object? {
        val operation = memScoped {
            val q0 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_6(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7344f356u, 0x8399u, 0x5756u, 0xa2f8abd50c4146ffuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.IMap_String_Object(it) }
            }
        }
    }
    suspend fun savePropertiesAsync(propertiesToSave: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = propertiesToSave?.let { query(it.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_7(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun savePropertiesAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)
    }
}

private fun abiIImageProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageProperties_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIImageProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageProperties_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIImageProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageProperties_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

private fun abiIReference_1_6_19080(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_19080(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiIImageProperties_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageProperties_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageProperties_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageProperties_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageProperties_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageProperties_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageProperties_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageProperties_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ImageProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    var rating: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageProperties_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageProperties_7(ptr, value))
        }
    val keywords: windows.storage.fileproperties.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageProperties_8(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVector_String(it) }
    }
    var dateTaken: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageProperties_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIImageProperties_10(ptr, byValue(s0, 8L)))
        }
    val width: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageProperties_11(ptr, out.ptr))
        out.value
    }
    val height: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageProperties_12(ptr, out.ptr))
        out.value
    }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageProperties_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIImageProperties_14(ptr, h0))
        }
    val latitude: windows.storage.fileproperties.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageProperties_15(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IReference_Double(it) }
    }
    val longitude: windows.storage.fileproperties.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageProperties_16(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IReference_Double(it) }
    }
    var cameraManufacturer: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageProperties_17(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIImageProperties_18(ptr, h0))
        }
    var cameraModel: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageProperties_19(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIImageProperties_20(ptr, h0))
        }
    val orientation: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageProperties_21(ptr, out.ptr))
        out.value
    }
    val peopleNames: windows.storage.fileproperties.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageProperties_22(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVectorView_String(it) }
    }
    suspend fun retrievePropertiesAsync(propertiesToRetrieve: Inspectable?): windows.storage.fileproperties.IMap_String_Object? {
        val operation = memScoped {
            val q0 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_6(query(this@ImageProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7344f356u, 0x8399u, 0x5756u, 0xa2f8abd50c4146ffuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.IMap_String_Object(it) }
            }
        }
    }
    suspend fun savePropertiesAsync(propertiesToSave: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = propertiesToSave?.let { query(it.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_7(query(this@ImageProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun savePropertiesAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_8(query(this@ImageProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x523c9424u, 0xfcffu, 0x4275u, 0xafeeecdb9ab47973uL)
    }
}

private fun abiIMusicProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMusicProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMusicProperties_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicProperties_30(self: COpaquePointer?, a0: UInt): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class MusicProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    var album: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMusicProperties_7(ptr, h0))
        }
    var artist: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicProperties_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMusicProperties_9(ptr, h0))
        }
    val genre: windows.storage.fileproperties.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicProperties_10(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVector_String(it) }
    }
    var trackNumber: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMusicProperties_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMusicProperties_12(ptr, value))
        }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicProperties_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMusicProperties_14(ptr, h0))
        }
    var rating: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMusicProperties_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMusicProperties_16(ptr, value))
        }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMusicProperties_17(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val bitrate: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMusicProperties_18(ptr, out.ptr))
        out.value
    }
    var albumArtist: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicProperties_19(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMusicProperties_20(ptr, h0))
        }
    val composers: windows.storage.fileproperties.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicProperties_21(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVector_String(it) }
    }
    val conductors: windows.storage.fileproperties.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicProperties_22(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVector_String(it) }
    }
    var subtitle: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicProperties_23(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMusicProperties_24(ptr, h0))
        }
    val producers: windows.storage.fileproperties.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicProperties_25(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVector_String(it) }
    }
    var publisher: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicProperties_26(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMusicProperties_27(ptr, h0))
        }
    val writers: windows.storage.fileproperties.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicProperties_28(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVector_String(it) }
    }
    var year: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMusicProperties_29(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMusicProperties_30(ptr, value))
        }
    suspend fun retrievePropertiesAsync(propertiesToRetrieve: Inspectable?): windows.storage.fileproperties.IMap_String_Object? {
        val operation = memScoped {
            val q0 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_6(query(this@MusicProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7344f356u, 0x8399u, 0x5756u, 0xa2f8abd50c4146ffuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.IMap_String_Object(it) }
            }
        }
    }
    suspend fun savePropertiesAsync(propertiesToSave: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = propertiesToSave?.let { query(it.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_7(query(this@MusicProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun savePropertiesAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_8(query(this@MusicProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc8aab62u, 0x66ecu, 0x419au, 0xbc5dca65a4cb46dauL)
    }
}

object PhotoOrientation {
    const val Unspecified: Int = 0
    const val Normal: Int = 1
    const val FlipHorizontal: Int = 2
    const val Rotate180: Int = 3
    const val FlipVertical: Int = 4
    const val Transpose: Int = 5
    const val Rotate270: Int = 6
    const val Transverse: Int = 7
    const val Rotate90: Int = 8
}

object PropertyPrefetchOptions {
    const val None: Int = 0
    const val MusicProperties: Int = 1
    const val VideoProperties: Int = 2
    const val ImageProperties: Int = 4
    const val DocumentProperties: Int = 8
    const val BasicProperties: Int = 16
}

val IID_IAsyncOperation_MusicProperties: CValue<GUID> get() = guidOf(0xd023b76u, 0x20a7u, 0x56f3u, 0x84abce31e6544b71uL)

private fun abiIStorageItemContentProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_VideoProperties: CValue<GUID> get() = guidOf(0x447d4590u, 0xd3f9u, 0x58bfu, 0xac586f9a50839efeuL)

private fun abiIStorageItemContentProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ImageProperties: CValue<GUID> get() = guidOf(0xfcd07511u, 0xe7f8u, 0x5bdau, 0x8c04795a639dae8fuL)

private fun abiIStorageItemContentProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DocumentProperties: CValue<GUID> get() = guidOf(0x6c86e97cu, 0x5699u, 0x5700u, 0x8d35d350ad3e4df2uL)

private fun abiIStorageItemContentProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageItemContentProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getMusicPropertiesAsync(): windows.storage.fileproperties.MusicProperties? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemContentProperties_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd84e1312u, 0xd661u, 0x5b7fu, 0x95667421bdedc1eauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.MusicProperties(it) }
            }
        }
    }
    suspend fun getVideoPropertiesAsync(): windows.storage.fileproperties.VideoProperties? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemContentProperties_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x43401d34u, 0x61abu, 0x5cf2u, 0x921f55b616631d1duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.VideoProperties(it) }
            }
        }
    }
    suspend fun getImagePropertiesAsync(): windows.storage.fileproperties.ImageProperties? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemContentProperties_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc63729bcu, 0xe4c3u, 0x564cu, 0xb1372cb4f5966a83uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.ImageProperties(it) }
            }
        }
    }
    suspend fun getDocumentPropertiesAsync(): windows.storage.fileproperties.DocumentProperties? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemContentProperties_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4452ed4cu, 0x642bu, 0x501bu, 0x96177d68b4ac3c66uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.DocumentProperties(it) }
            }
        }
    }
    suspend fun retrievePropertiesAsync(propertiesToRetrieve: Inspectable?): windows.storage.fileproperties.IMap_String_Object? {
        val operation = memScoped {
            val q0 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_6(query(this@StorageItemContentProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7344f356u, 0x8399u, 0x5756u, 0xa2f8abd50c4146ffuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.IMap_String_Object(it) }
            }
        }
    }
    suspend fun savePropertiesAsync(propertiesToSave: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = propertiesToSave?.let { query(it.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_7(query(this@StorageItemContentProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun savePropertiesAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_8(query(this@StorageItemContentProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5294badu, 0xbc38u, 0x48bfu, 0x85d7770e0e2ae0bauL)
    }
}

private fun abiIContentTypeProvider_6_19118(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_6_19119(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_7_19120(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIRandomAccessStream_8_19121(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIRandomAccessStream_9_19122(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIRandomAccessStream_10_19123(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_11_19124(self: COpaquePointer?, a0: ULong): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIRandomAccessStream_12_19125(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_13_19126(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_14_19127(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_UInt32_UInt32: CValue<GUID> get() = guidOf(0xeccb574au, 0xc684u, 0x5572u, 0xa6796b0842cfb57fuL)

private fun abiIOutputStream_6_19128(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIOutputStream_7_19129(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_19130(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperationWithProgress_IBuffer_UInt32: CValue<GUID> get() = guidOf(0xd26b2819u, 0x897fu, 0x5c7du, 0x84d656d796561431uL)

private fun abiIInputStream_6_19131(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIThumbnailProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIThumbnailProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIThumbnailProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIThumbnailProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageItemThumbnail(ptr: COpaquePointer) : Inspectable(ptr) {
    val contentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentTypeProvider_6_19118(query(this@StorageItemThumbnail.ptr, guidOf(0x97d098a5u, 0x3b99u, 0x4de9u, 0x88a5e11d2f50c795uL)), out.ptr))
        takeHstring(out.value)
    }
    var size: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_6_19119(query(this@StorageItemThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRandomAccessStream_7_19120(query(this@StorageItemThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), value))
        }
    fun getInputStreamAt(position: ULong): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_8_19121(query(this@StorageItemThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun getOutputStreamAt(position: ULong): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_9_19122(query(this@StorageItemThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    val position: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_10_19123(query(this@StorageItemThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value
    }
    fun seek(position: ULong): Unit = memScoped {
        checkHresult(abiIRandomAccessStream_11_19124(query(this@StorageItemThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position))
        Unit
    }
    fun cloneStream(): windows.storage.streams.IRandomAccessStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_12_19125(query(this@StorageItemThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    val canRead: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_13_19126(query(this@StorageItemThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value.toInt() != 0
    }
    val canWrite: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_14_19127(query(this@StorageItemThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun writeAsync(buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_6_19128(query(this@StorageItemThumbnail.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, out.ptr))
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
            checkHresult(abiIOutputStream_7_19129(query(this@StorageItemThumbnail.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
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
        checkHresult(abiIClosable_6_19130(query(this@StorageItemThumbnail.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    suspend fun readAsync(buffer: Inspectable?, count: UInt, options: UInt): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStream_6_19131(query(this@StorageItemThumbnail.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, count, options, out.ptr))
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
    val originalWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIThumbnailProperties_6(query(this@StorageItemThumbnail.ptr, guidOf(0x693dd42fu, 0xdbe7u, 0x49b5u, 0xb3b32893ac5d3423uL)), out.ptr))
        out.value
    }
    val originalHeight: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIThumbnailProperties_7(query(this@StorageItemThumbnail.ptr, guidOf(0x693dd42fu, 0xdbe7u, 0x49b5u, 0xb3b32893ac5d3423uL)), out.ptr))
        out.value
    }
    val returnedSmallerCachedSize: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIThumbnailProperties_8(query(this@StorageItemThumbnail.ptr, guidOf(0x693dd42fu, 0xdbe7u, 0x49b5u, 0xb3b32893ac5d3423uL)), out.ptr))
        out.value.toInt() != 0
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIThumbnailProperties_9(query(this@StorageItemThumbnail.ptr, guidOf(0x693dd42fu, 0xdbe7u, 0x49b5u, 0xb3b32893ac5d3423uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc254827u, 0x4b3du, 0x438fu, 0x923210c76bc7e038uL)
    }
}

object ThumbnailMode {
    const val PicturesView: Int = 0
    const val VideosView: Int = 1
    const val MusicView: Int = 2
    const val DocumentsView: Int = 3
    const val ListView: Int = 4
    const val SingleItem: Int = 5
}

object ThumbnailOptions {
    const val None: Int = 0
    const val ReturnOnlyIfCached: Int = 1
    const val ResizeThumbnail: Int = 2
    const val UseCurrentScale: Int = 4
}

object ThumbnailType {
    const val Image: Int = 0
    const val Icon: Int = 1
}

object VideoOrientation {
    const val Normal: Int = 0
    const val Rotate90: Int = 90
    const val Rotate180: Int = 180
    const val Rotate270: Int = 270
}

private fun abiIVideoProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVideoProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_23(self: COpaquePointer?, a0: UInt): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVideoProperties_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoProperties_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VideoProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    var rating: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVideoProperties_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVideoProperties_7(ptr, value))
        }
    val keywords: windows.storage.fileproperties.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoProperties_8(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVector_String(it) }
    }
    val width: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVideoProperties_9(ptr, out.ptr))
        out.value
    }
    val height: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVideoProperties_10(ptr, out.ptr))
        out.value
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVideoProperties_11(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val latitude: windows.storage.fileproperties.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoProperties_12(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IReference_Double(it) }
    }
    val longitude: windows.storage.fileproperties.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoProperties_13(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IReference_Double(it) }
    }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoProperties_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVideoProperties_15(ptr, h0))
        }
    var subtitle: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoProperties_16(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVideoProperties_17(ptr, h0))
        }
    val producers: windows.storage.fileproperties.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoProperties_18(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVector_String(it) }
    }
    var publisher: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoProperties_19(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVideoProperties_20(ptr, h0))
        }
    val writers: windows.storage.fileproperties.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoProperties_21(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVector_String(it) }
    }
    var year: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVideoProperties_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVideoProperties_23(ptr, value))
        }
    val bitrate: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVideoProperties_24(ptr, out.ptr))
        out.value
    }
    val directors: windows.storage.fileproperties.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoProperties_25(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.IVector_String(it) }
    }
    val orientation: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVideoProperties_26(ptr, out.ptr))
        out.value
    }
    suspend fun retrievePropertiesAsync(propertiesToRetrieve: Inspectable?): windows.storage.fileproperties.IMap_String_Object? {
        val operation = memScoped {
            val q0 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_6(query(this@VideoProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7344f356u, 0x8399u, 0x5756u, 0xa2f8abd50c4146ffuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.IMap_String_Object(it) }
            }
        }
    }
    suspend fun savePropertiesAsync(propertiesToSave: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = propertiesToSave?.let { query(it.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_7(query(this@VideoProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun savePropertiesAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemExtraProperties_8(query(this@VideoProperties.ptr, guidOf(0xc54361b2u, 0x54cdu, 0x432bu, 0xbdbc4b19c4b470d7uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x719ae507u, 0x68deu, 0x4db8u, 0x97de49998c059f2fuL)
    }
}

