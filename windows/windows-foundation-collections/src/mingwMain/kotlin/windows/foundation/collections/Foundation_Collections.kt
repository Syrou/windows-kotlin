@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.foundation.collections

import kotlinx.cinterop.*
import windows.runtime.*

object CollectionChange {
    const val Reset: Int = 0
    const val ItemInserted: Int = 1
    const val ItemRemoved: Int = 2
    const val ItemChanged: Int = 3
}

class IPropertySet(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)
    }
}

private fun abiIVectorChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val collectionChange: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val index: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x575933dfu, 0x34feu, 0x4480u, 0xaf1507691f3d5d9buL)
    }
}

private fun abiIMapChangedEventArgs_1_6_9071(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapChangedEventArgs_1_7_9072(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMapChangedEventArgs_String(ptr: COpaquePointer) : Inspectable(ptr) {
    val collectionChange: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapChangedEventArgs_1_6_9071(ptr, out.ptr))
        out.value
    }
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapChangedEventArgs_1_7_9072(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60141efbu, 0xf2f9u, 0x5377u, 0x96fdf8c60d9558b5uL)
    }
}

class IObservableMap_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onMapChanged(handler: (windows.foundation.collections.IObservableMap_String_Object?, windows.foundation.collections.IMapChangedEventArgs_String?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x24f981e5u, 0xddcau, 0x538du, 0xaadaa59906084cf1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.foundation.collections.IObservableMap_String_Object(it) }
            val p1 = lent(a1) { windows.foundation.collections.IMapChangedEventArgs_String(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x236aac9du, 0xfb12u, 0x5c4du, 0xa41c9e445fb4d7ecuL)
    }
}

private fun abiIMap_2_6_9073(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_9074(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_9075(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_9076(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_9077(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_9078(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_9076(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_9077(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_9078(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIMap_2_9_9079(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_9080(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_9081(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_9082(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)

val IID_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)

private fun abiIKeyValuePair_2_6_9083(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_9084(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_9083(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_9084(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)
    }
}

private fun abiIIterator_1_6_9085(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_9086(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_9087(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IKeyValuePair_String_Object(ptr: COpaquePointer) : ComIterator<windows.foundation.collections.IKeyValuePair_String_Object?>(ptr) {
    override val current: windows.foundation.collections.IKeyValuePair_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_9085(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IKeyValuePair_String_Object(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_9086(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_9087(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)
    }
}

private fun abiIIterable_1_6_9088(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PropertySet(ptr: COpaquePointer) : ComIterable<windows.foundation.collections.IKeyValuePair_String_Object?>(ptr) {
    constructor() : this(activate("Windows.Foundation.Collections.PropertySet"))
    fun onMapChanged(handler: (windows.foundation.collections.IObservableMap_String_Object?, windows.foundation.collections.IMapChangedEventArgs_String?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@PropertySet.ptr, guidOf(0x236aac9du, 0xfb12u, 0x5c4du, 0xa41c9e445fb4d7ecuL)), 6, 7, delegate2(guidOf(0x24f981e5u, 0xddcau, 0x538du, 0xaadaa59906084cf1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.foundation.collections.IObservableMap_String_Object(it) }
            val p1 = lent(a1) { windows.foundation.collections.IMapChangedEventArgs_String(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_9073(query(this@PropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_9074(query(this@PropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_9075(query(this@PropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.foundation.collections.IMapView_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_9079(query(this@PropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), out.ptr))
        out.value?.let { windows.foundation.collections.IMapView_String_Object(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_9080(query(this@PropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_9081(query(this@PropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_9082(query(this@PropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL))))
        Unit
    }
    override fun first(): windows.foundation.collections.IIterator_IKeyValuePair_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_9088(query(this@PropertySet.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)), out.ptr))
        out.value?.let { windows.foundation.collections.IIterator_IKeyValuePair_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)
    }
}

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_9076(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_9077(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_9078(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

val IID_IIterator_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)

val IID_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)

class IKeyValuePair_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_9083(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_9084(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)
    }
}

class IIterator_IKeyValuePair_String_String(ptr: COpaquePointer) : ComIterator<windows.foundation.collections.IKeyValuePair_String_String?>(ptr) {
    override val current: windows.foundation.collections.IKeyValuePair_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_9085(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IKeyValuePair_String_String(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_9086(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_9087(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)
    }
}

class IObservableMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onMapChanged(handler: (windows.foundation.collections.IObservableMap_String_String?, windows.foundation.collections.IMapChangedEventArgs_String?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xe2663f37u, 0x2e1bu, 0x500cu, 0xad68c3ed7a8f74c8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.foundation.collections.IObservableMap_String_String(it) }
            val p1 = lent(a1) { windows.foundation.collections.IMapChangedEventArgs_String(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e036276u, 0x2f60u, 0x55f6u, 0xb7f3f86079e6900buL)
    }
}

class StringMap(ptr: COpaquePointer) : ComIterable<windows.foundation.collections.IKeyValuePair_String_String?>(ptr) {
    constructor() : this(activate("Windows.Foundation.Collections.StringMap"))
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_9073(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_9074(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_9075(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.foundation.collections.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_9079(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_9080(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_9081(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_9082(ptr))
        Unit
    }
    override fun first(): windows.foundation.collections.IIterator_IKeyValuePair_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_9088(query(this@StringMap.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)), out.ptr))
        out.value?.let { windows.foundation.collections.IIterator_IKeyValuePair_String_String(it) }
    }
    fun onMapChanged(handler: (windows.foundation.collections.IObservableMap_String_String?, windows.foundation.collections.IMapChangedEventArgs_String?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@StringMap.ptr, guidOf(0x1e036276u, 0x2f60u, 0x55f6u, 0xb7f3f86079e6900buL)), 6, 7, delegate2(guidOf(0xe2663f37u, 0x2e1bu, 0x500cu, 0xad68c3ed7a8f74c8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.foundation.collections.IObservableMap_String_String(it) }
            val p1 = lent(a1) { windows.foundation.collections.IMapChangedEventArgs_String(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

class ValueSet(ptr: COpaquePointer) : ComIterable<windows.foundation.collections.IKeyValuePair_String_Object?>(ptr) {
    constructor() : this(activate("Windows.Foundation.Collections.ValueSet"))
    fun onMapChanged(handler: (windows.foundation.collections.IObservableMap_String_Object?, windows.foundation.collections.IMapChangedEventArgs_String?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ValueSet.ptr, guidOf(0x236aac9du, 0xfb12u, 0x5c4du, 0xa41c9e445fb4d7ecuL)), 6, 7, delegate2(guidOf(0x24f981e5u, 0xddcau, 0x538du, 0xaadaa59906084cf1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.foundation.collections.IObservableMap_String_Object(it) }
            val p1 = lent(a1) { windows.foundation.collections.IMapChangedEventArgs_String(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_9073(query(this@ValueSet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_9074(query(this@ValueSet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_9075(query(this@ValueSet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.foundation.collections.IMapView_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_9079(query(this@ValueSet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), out.ptr))
        out.value?.let { windows.foundation.collections.IMapView_String_Object(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_9080(query(this@ValueSet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_9081(query(this@ValueSet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_9082(query(this@ValueSet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL))))
        Unit
    }
    override fun first(): windows.foundation.collections.IIterator_IKeyValuePair_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_9088(query(this@ValueSet.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)), out.ptr))
        out.value?.let { windows.foundation.collections.IIterator_IKeyValuePair_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)
    }
}

