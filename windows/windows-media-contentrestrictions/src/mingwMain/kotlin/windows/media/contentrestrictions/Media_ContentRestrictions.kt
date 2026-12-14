@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.contentrestrictions

import kotlinx.cinterop.*
import windows.runtime.*

object ContentAccessRestrictionLevel {
    const val Allow: Int = 0
    const val Warn: Int = 1
    const val Block: Int = 2
    const val Hide: Int = 3
}

private fun abiIContentRestrictionsBrowsePolicy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

private fun abiIReference_1_6_13037(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_13037(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIContentRestrictionsBrowsePolicy_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentRestrictionsBrowsePolicy_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContentRestrictionsBrowsePolicy(ptr: COpaquePointer) : Inspectable(ptr) {
    val geographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentRestrictionsBrowsePolicy_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val maxBrowsableAgeRating: windows.media.contentrestrictions.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentRestrictionsBrowsePolicy_7(ptr, out.ptr))
        out.value?.let { windows.media.contentrestrictions.IReference_UInt32(it) }
    }
    val preferredAgeRating: windows.media.contentrestrictions.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentRestrictionsBrowsePolicy_8(ptr, out.ptr))
        out.value?.let { windows.media.contentrestrictions.IReference_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c0133a4u, 0x442eu, 0x461au, 0x8757fad2f5bd37e4uL)
    }
}

object RatedContentCategory {
    const val General: Int = 0
    const val Application: Int = 1
    const val Game: Int = 2
    const val Movie: Int = 3
    const val Television: Int = 4
    const val Music: Int = 5
}

private fun abiIRatedContentDescription_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRatedContentDescription_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRatedContentDescription_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRatedContentDescription_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRatedContentDescription_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRatedContentDescription_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRatedContentDescription_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRatedContentDescription_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_13048(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_13049(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_13050(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_13051(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13050(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13051(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_13052(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_13053(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_13054(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_13055(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_13056(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_13057(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_13058(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_13048(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_13049(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.contentrestrictions.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_13052(ptr, out.ptr))
        out.value?.let { windows.media.contentrestrictions.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_13053(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_13054(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_13055(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_13056(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_13057(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_13058(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIRatedContentDescription_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRatedContentDescription_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRatedContentDescriptionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

class RatedContentDescription(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(id: String, title: String, category: Int) : this(newRatedContentDescription0(id, title, category))
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRatedContentDescription_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIRatedContentDescription_7(ptr, h0))
        }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRatedContentDescription_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIRatedContentDescription_9(ptr, h0))
        }
    var image: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRatedContentDescription_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIRatedContentDescription_11(ptr, q0))
        }
    var category: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRatedContentDescription_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRatedContentDescription_13(ptr, value))
        }
    var ratings: windows.media.contentrestrictions.IVector_String?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRatedContentDescription_14(ptr, out.ptr))
        out.value?.let { windows.media.contentrestrictions.IVector_String(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)) }
            checkHresult(abiIRatedContentDescription_15(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x694866dfu, 0x66b2u, 0x4dc3u, 0x96b1f090eedee255uL)
    }
}

private fun newRatedContentDescription0(id: String, title: String, category: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(id)
    val h1 = hstringOf(title)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRatedContentDescriptionFactory_6(factory("Windows.Media.ContentRestrictions.RatedContentDescription", guidOf(0x2e38df62u, 0x9b90u, 0x4fa6u, 0x89c14b8d2ffb3573uL)), h0, h1, category, out.ptr))
    out.value!!
}

val IID_IAsyncOperation_ContentRestrictionsBrowsePolicy: CValue<GUID> get() = guidOf(0xae3399b2u, 0xc7d5u, 0x5f1bu, 0x9fb9f8bd81e9f9beuL)

private fun abiIRatedContentRestrictions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ContentAccessRestrictionLevel: CValue<GUID> get() = guidOf(0x860c0179u, 0xbe01u, 0x546du, 0xa9ce5956464c98abuL)

private fun abiIRatedContentRestrictions_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIRatedContentRestrictions_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRatedContentRestrictionsFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class RatedContentRestrictions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(maxAgeRating: UInt) : this(newRatedContentRestrictions0(maxAgeRating))
    constructor() : this(activate("Windows.Media.ContentRestrictions.RatedContentRestrictions"))
    suspend fun getBrowsePolicyAsync(): windows.media.contentrestrictions.ContentRestrictionsBrowsePolicy? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRatedContentRestrictions_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x72ae1a16u, 0xc705u, 0x54e7u, 0xb1c4fc05a0e07a77uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.contentrestrictions.ContentRestrictionsBrowsePolicy(it) }
            }
        }
    }
    suspend fun getRestrictionLevelAsync(RatedContentDescription: windows.media.contentrestrictions.RatedContentDescription?): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRatedContentRestrictions_7(ptr, RatedContentDescription?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcf61be5du, 0x40c3u, 0x5484u, 0x846a3f82b8ba5738uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun requestContentAccessAsync(RatedContentDescription: windows.media.contentrestrictions.RatedContentDescription?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRatedContentRestrictions_8(ptr, RatedContentDescription?.ptr, out.ptr))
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
    fun onRestrictionsChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f7f23cbu, 0xba07u, 0x4401u, 0xa49d8b9222205723uL)
    }
}

private fun newRatedContentRestrictions0(maxAgeRating: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRatedContentRestrictionsFactory_6(factory("Windows.Media.ContentRestrictions.RatedContentRestrictions", guidOf(0xfb4b2996u, 0xc3bdu, 0x4910u, 0x961997cfd0694d56uL)), maxAgeRating, out.ptr))
    out.value!!
}

