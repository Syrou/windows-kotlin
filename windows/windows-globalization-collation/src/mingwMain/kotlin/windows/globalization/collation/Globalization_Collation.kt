@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.globalization.collation

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICharacterGrouping_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICharacterGrouping_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CharacterGrouping(ptr: COpaquePointer) : Inspectable(ptr) {
    val first: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICharacterGrouping_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val label: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICharacterGrouping_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfae761bbu, 0x805du, 0x4bb0u, 0x95bbc1f7c3e8eb8euL)
    }
}

private fun abiICharacterGroupings_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVectorView_1_6_9843(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_9844(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterator_CharacterGrouping: CValue<GUID> get() = guidOf(0x57e89bbcu, 0x9220u, 0x5df2u, 0x844bddfe6605db5fuL)

private fun abiIIterator_1_6_9845(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_9846(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_9847(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_CharacterGrouping(ptr: COpaquePointer) : ComIterator<windows.globalization.collation.CharacterGrouping?>(ptr) {
    override val current: windows.globalization.collation.CharacterGrouping? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_9845(ptr, out.ptr))
        out.value?.let { windows.globalization.collation.CharacterGrouping(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_9846(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_9847(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57e89bbcu, 0x9220u, 0x5df2u, 0x844bddfe6605db5fuL)
    }
}

private fun abiIIterable_1_6_9848(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICharacterGroupingsFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CharacterGroupings(ptr: COpaquePointer) : ComVector<windows.globalization.collation.CharacterGrouping?>(ptr) {
    constructor() : this(activate("Windows.Globalization.Collation.CharacterGroupings"))
    constructor(language: String) : this(newCharacterGroupings0(language))
    fun lookup(text: String): String = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICharacterGroupings_6(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    override operator fun get(index: UInt): windows.globalization.collation.CharacterGrouping? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9843(query(this@CharacterGroupings.ptr, guidOf(0xf7cf5a4au, 0x2b7au, 0x5bc9u, 0xa0c49dce07ff61c9uL)), index, out.ptr))
        out.value?.let { windows.globalization.collation.CharacterGrouping(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9844(query(this@CharacterGroupings.ptr, guidOf(0xf7cf5a4au, 0x2b7au, 0x5bc9u, 0xa0c49dce07ff61c9uL)), out.ptr))
        out.value
    }
    fun first(): windows.globalization.collation.IIterator_CharacterGrouping? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_9848(query(this@CharacterGroupings.ptr, guidOf(0x82e3abf0u, 0x6e3u, 0x5609u, 0xba39c51eb2f5fae6uL)), out.ptr))
        out.value?.let { windows.globalization.collation.IIterator_CharacterGrouping(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8d20a75u, 0xd4cfu, 0x4055u, 0x80e5ce169c226496uL)
    }
}

private fun newCharacterGroupings0(language: String): COpaquePointer = memScoped {
    val h0 = hstringOf(language)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICharacterGroupingsFactory_6(factory("Windows.Globalization.Collation.CharacterGroupings", guidOf(0x99ea9fd9u, 0x886du, 0x4401u, 0x9f9869c82d4c2f78uL)), h0, out.ptr))
    out.value!!
}

