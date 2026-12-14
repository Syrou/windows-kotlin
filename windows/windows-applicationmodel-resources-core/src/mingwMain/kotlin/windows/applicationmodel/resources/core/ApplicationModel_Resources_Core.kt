@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.resources.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiINamedResource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ResourceCandidate: CValue<GUID> get() = guidOf(0xe28e92f0u, 0x9ffbu, 0x5ea7u, 0x9fc9a73bda471886uL)

private fun abiIVectorView_1_6_3454(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_3455(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ResourceCandidate(ptr: COpaquePointer) : ComVector<windows.applicationmodel.resources.core.ResourceCandidate?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.resources.core.ResourceCandidate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3454(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceCandidate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3455(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe28e92f0u, 0x9ffbu, 0x5ea7u, 0x9fc9a73bda471886uL)
    }
}

private fun abiINamedResource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedResource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedResource_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINamedResource_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedResource_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class NamedResource(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINamedResource_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val candidates: windows.applicationmodel.resources.core.IVectorView_ResourceCandidate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINamedResource_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IVectorView_ResourceCandidate(it) }
    }
    fun resolve(): windows.applicationmodel.resources.core.ResourceCandidate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINamedResource_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceCandidate(it) }
    }
    fun resolve(resourceContext: windows.applicationmodel.resources.core.ResourceContext?): windows.applicationmodel.resources.core.ResourceCandidate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINamedResource_9(ptr, resourceContext?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceCandidate(it) }
    }
    fun resolveAll(): windows.applicationmodel.resources.core.IVectorView_ResourceCandidate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINamedResource_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IVectorView_ResourceCandidate(it) }
    }
    fun resolveAll(resourceContext: windows.applicationmodel.resources.core.ResourceContext?): windows.applicationmodel.resources.core.IVectorView_ResourceCandidate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINamedResource_11(ptr, resourceContext?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IVectorView_ResourceCandidate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c98c219u, 0xb13u, 0x4240u, 0x89a5d495dc189a00uL)
    }
}

val IID_IVectorView_ResourceQualifier: CValue<GUID> get() = guidOf(0xb82c58dcu, 0x1cc0u, 0x53f0u, 0xb0f466ef39a81cd6uL)

class IVectorView_ResourceQualifier(ptr: COpaquePointer) : ComVector<windows.applicationmodel.resources.core.ResourceQualifier?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.resources.core.ResourceQualifier? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3454(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceQualifier(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3455(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb82c58dcu, 0x1cc0u, 0x53f0u, 0xb0f466ef39a81cd6uL)
    }
}

private fun abiIResourceCandidate_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceCandidate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceCandidate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceCandidate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceCandidate_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StorageFile: CValue<GUID> get() = guidOf(0x5e52f8ceu, 0xacedu, 0x5a42u, 0x95b4f674dd84885euL)

private fun abiIResourceCandidate_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceCandidate_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IRandomAccessStream: CValue<GUID> get() = guidOf(0x430ececeu, 0x1418u, 0x5d19u, 0x81b25ddb381603ccuL)

private fun abiIResourceCandidate2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceCandidate3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ResourceCandidate(ptr: COpaquePointer) : Inspectable(ptr) {
    val qualifiers: windows.applicationmodel.resources.core.IVectorView_ResourceQualifier? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceCandidate_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IVectorView_ResourceQualifier(it) }
    }
    val isMatch: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIResourceCandidate_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isMatchAsDefault: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIResourceCandidate_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDefault: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIResourceCandidate_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val valueAsString: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceCandidate_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun getValueAsFileAsync(): windows.storage.StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceCandidate_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }
    fun getQualifierValue(qualifierName: String): String = memScoped {
        val h0 = hstringOf(qualifierName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceCandidate_12(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    suspend fun getValueAsStreamAsync(): windows.storage.streams.IRandomAccessStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceCandidate2_6(query(this@ResourceCandidate.ptr, guidOf(0x69e5b468u, 0xf6fcu, 0x4013u, 0xaaa2d53f1757d3b5uL)), out.ptr))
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
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIResourceCandidate3_6(query(this@ResourceCandidate.ptr, guidOf(0x8ae97f8u, 0x517au, 0x4674u, 0x958c4a3c7cd2cc6buL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf5207d9u, 0xc433u, 0x4764u, 0xb3fd8fa6bfbcbadcuL)
    }
}

object ResourceCandidateKind {
    const val String: Int = 0
    const val File: Int = 1
    const val EmbeddedData: Int = 2
}

val IID_IIterator_ResourceCandidate: CValue<GUID> get() = guidOf(0xe151bd8cu, 0xa286u, 0x57abu, 0xbcea79b7bc2687a1uL)

private fun abiIIterator_1_6_3470(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_3471(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_3472(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_ResourceCandidate(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.resources.core.ResourceCandidate?>(ptr) {
    override val current: windows.applicationmodel.resources.core.ResourceCandidate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3470(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceCandidate(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3471(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3472(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe151bd8cu, 0xa286u, 0x57abu, 0xbcea79b7bc2687a1uL)
    }
}

private fun abiIIterable_1_6_3473(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ResourceCandidateVectorView(ptr: COpaquePointer) : ComVector<windows.applicationmodel.resources.core.ResourceCandidate?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.resources.core.ResourceCandidate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3454(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceCandidate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3455(ptr, out.ptr))
        out.value
    }
    fun first(): windows.applicationmodel.resources.core.IIterator_ResourceCandidate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3473(query(this@ResourceCandidateVectorView.ptr, guidOf(0xd89c9498u, 0x8869u, 0x57f8u, 0xa8839c2dfeecb6c6uL)), out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IIterator_ResourceCandidate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe28e92f0u, 0x9ffbu, 0x5ea7u, 0x9fc9a73bda471886uL)
    }
}

val IID_IObservableMap_String_String: CValue<GUID> get() = guidOf(0x1e036276u, 0x2f60u, 0x55f6u, 0xb7f3f86079e6900buL)

private fun abiIMapChangedEventArgs_1_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapChangedEventArgs_1_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMapChangedEventArgs_String(ptr: COpaquePointer) : Inspectable(ptr) {
    val collectionChange: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapChangedEventArgs_1_6(ptr, out.ptr))
        out.value
    }
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapChangedEventArgs_1_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60141efbu, 0xf2f9u, 0x5377u, 0x96fdf8c60d9558b5uL)
    }
}

class IObservableMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onMapChanged(handler: (windows.applicationmodel.resources.core.IObservableMap_String_String?, windows.applicationmodel.resources.core.IMapChangedEventArgs_String?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xe2663f37u, 0x2e1bu, 0x500cu, 0xad68c3ed7a8f74c8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.resources.core.IObservableMap_String_String(it) }
            val p1 = lent(a1) { windows.applicationmodel.resources.core.IMapChangedEventArgs_String(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e036276u, 0x2f60u, 0x55f6u, 0xb7f3f86079e6900buL)
    }
}

private fun abiIResourceContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceContext_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3470(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3471(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3472(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.applicationmodel.resources.core.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3473(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIResourceContext_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_ResourceQualifier: CValue<GUID> get() = guidOf(0x2eee68e2u, 0x687cu, 0x5f7au, 0xa14e588c4d3089e1uL)

val IID_IIterator_ResourceQualifier: CValue<GUID> get() = guidOf(0xfedb74dbu, 0xe74fu, 0x597au, 0xb9bf704b0dadca38uL)

class IIterator_ResourceQualifier(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.resources.core.ResourceQualifier?>(ptr) {
    override val current: windows.applicationmodel.resources.core.ResourceQualifier? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3470(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceQualifier(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3471(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3472(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfedb74dbu, 0xe74fu, 0x597au, 0xb9bf704b0dadca38uL)
    }
}

class IIterable_ResourceQualifier(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.resources.core.ResourceQualifier?>(ptr) {
    override fun first(): windows.applicationmodel.resources.core.IIterator_ResourceQualifier? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3473(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IIterator_ResourceQualifier(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2eee68e2u, 0x687cu, 0x5f7au, 0xa14e588c4d3089e1uL)
    }
}

private fun abiIResourceContext_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceContext_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3454(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3455(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIResourceContext_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceContext_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceContextStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIResourceContextStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceContextStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIResourceContextStatics2_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIResourceContextStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceContextStatics2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceContextStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIResourceContextStatics4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ResourceContext(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Resources.Core.ResourceContext"))
    val qualifierValues: windows.applicationmodel.resources.core.IObservableMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceContext_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IObservableMap_String_String(it) }
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIResourceContext_7(ptr))
        Unit
    }
    fun reset(qualifierNames: Inspectable?): Unit = memScoped {
        val q0 = qualifierNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        checkHresult(abiIResourceContext_8(ptr, q0))
        Unit
    }
    fun overrideToMatch(result: Inspectable?): Unit = memScoped {
        val q0 = result?.let { query(it.ptr, guidOf(0x2eee68e2u, 0x687cu, 0x5f7au, 0xa14e588c4d3089e1uL)) }
        checkHresult(abiIResourceContext_9(ptr, q0))
        Unit
    }
    fun clone(): windows.applicationmodel.resources.core.ResourceContext? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceContext_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceContext(it) }
    }
    var languages: windows.applicationmodel.resources.core.IVectorView_String?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceContext_11(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IVectorView_String(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)) }
            checkHresult(abiIResourceContext_12(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2fa22f4bu, 0x707eu, 0x4b27u, 0xad0dd0d8cd468fd2uL)
        fun setGlobalQualifierValue(key: String, value0: String, persistence: Int): Unit = memScoped {
            val h0 = hstringOf(key)
            val h1 = hstringOf(value0)
            checkHresult(abiIResourceContextStatics3_6(factory("Windows.ApplicationModel.Resources.Core.ResourceContext", guidOf(0x20cf492cu, 0xaf0fu, 0x450bu, 0x9da6106dd0c29a39uL)), h0, h1, persistence))
            Unit
        }
    
        fun getForCurrentView(): windows.applicationmodel.resources.core.ResourceContext? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceContextStatics2_6(factory("Windows.ApplicationModel.Resources.Core.ResourceContext", guidOf(0x41f752efu, 0x12afu, 0x41b9u, 0xab36b1eb4b512460uL)), out.ptr))
            out.value?.let { windows.applicationmodel.resources.core.ResourceContext(it) }
        }
    
        fun setGlobalQualifierValue(key: String, value0: String): Unit = memScoped {
            val h0 = hstringOf(key)
            val h1 = hstringOf(value0)
            checkHresult(abiIResourceContextStatics2_7(factory("Windows.ApplicationModel.Resources.Core.ResourceContext", guidOf(0x41f752efu, 0x12afu, 0x41b9u, 0xab36b1eb4b512460uL)), h0, h1))
            Unit
        }
    
        fun resetGlobalQualifierValues(): Unit = memScoped {
            checkHresult(abiIResourceContextStatics2_8(factory("Windows.ApplicationModel.Resources.Core.ResourceContext", guidOf(0x41f752efu, 0x12afu, 0x41b9u, 0xab36b1eb4b512460uL))))
            Unit
        }
    
        fun resetGlobalQualifierValues(qualifierNames: Inspectable?): Unit = memScoped {
            val q0 = qualifierNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            checkHresult(abiIResourceContextStatics2_9(factory("Windows.ApplicationModel.Resources.Core.ResourceContext", guidOf(0x41f752efu, 0x12afu, 0x41b9u, 0xab36b1eb4b512460uL)), q0))
            Unit
        }
    
        fun getForViewIndependentUse(): windows.applicationmodel.resources.core.ResourceContext? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceContextStatics2_10(factory("Windows.ApplicationModel.Resources.Core.ResourceContext", guidOf(0x41f752efu, 0x12afu, 0x41b9u, 0xab36b1eb4b512460uL)), out.ptr))
            out.value?.let { windows.applicationmodel.resources.core.ResourceContext(it) }
        }
    
        fun createMatchingContext(result: Inspectable?): windows.applicationmodel.resources.core.ResourceContext? = memScoped {
            val q0 = result?.let { query(it.ptr, guidOf(0x2eee68e2u, 0x687cu, 0x5f7au, 0xa14e588c4d3089e1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceContextStatics_6(factory("Windows.ApplicationModel.Resources.Core.ResourceContext", guidOf(0x98be9d6cu, 0x6338u, 0x4b31u, 0x99dfb2b442f17149uL)), q0, out.ptr))
            out.value?.let { windows.applicationmodel.resources.core.ResourceContext(it) }
        }
    
        fun getForUIContext(context: windows.ui.UIContext?): windows.applicationmodel.resources.core.ResourceContext? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceContextStatics4_6(factory("Windows.ApplicationModel.Resources.Core.ResourceContext", guidOf(0x22eb9ccdu, 0xfb31u, 0x4bfau, 0xb86bdf9d9d7bdc39uL)), context?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.resources.core.ResourceContext(it) }
        }
    
    }
}

class ResourceContextLanguagesVectorView(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3454(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3455(ptr, out.ptr))
        out.value
    }
    fun first(): windows.applicationmodel.resources.core.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3473(query(this@ResourceContextLanguagesVectorView.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)), out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

data class ResourceLayoutInfo(val majorVersion: UInt, val minorVersion: UInt, val resourceSubtreeCount: UInt, val namedResourceCount: UInt, val checksum: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = majorVersion
        fieldAt<UIntVar>(memory, 4L).value = minorVersion
        fieldAt<UIntVar>(memory, 8L).value = resourceSubtreeCount
        fieldAt<UIntVar>(memory, 12L).value = namedResourceCount
        fieldAt<IntVar>(memory, 16L).value = checksum
    }

    companion object {
        fun read(memory: COpaquePointer): ResourceLayoutInfo = ResourceLayoutInfo(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value, fieldAt<UIntVar>(memory, 8L).value, fieldAt<UIntVar>(memory, 12L).value, fieldAt<IntVar>(memory, 16L).value)
    }
}

private fun abiIResourceManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_ResourceMap: CValue<GUID> get() = guidOf(0xd4349adeu, 0x93b1u, 0x5325u, 0xba5c05f35eeffc55uL)

private fun abiIMapView_2_6_3492(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_3493(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_3494(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_ResourceMap(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.resources.core.ResourceMap? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_3492(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceMap(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_3493(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_3494(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4349adeu, 0x93b1u, 0x5325u, 0xba5c05f35eeffc55uL)
    }
}

private fun abiIResourceManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_IStorageFile: CValue<GUID> get() = guidOf(0x76d43c7eu, 0xfd09u, 0x5908u, 0xa2b9a49b4848294buL)

val IID_IIterator_IStorageFile: CValue<GUID> get() = guidOf(0x314d2318u, 0x74eeu, 0x535cu, 0xb3612144dbc573a0uL)

class IIterator_IStorageFile(ptr: COpaquePointer) : ComIterator<windows.storage.IStorageFile?>(ptr) {
    override val current: windows.storage.IStorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3470(ptr, out.ptr))
        out.value?.let { windows.storage.IStorageFile(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3471(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3472(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x314d2318u, 0x74eeu, 0x535cu, 0xb3612144dbc573a0uL)
    }
}

class IIterable_IStorageFile(ptr: COpaquePointer) : ComIterable<windows.storage.IStorageFile?>(ptr) {
    override fun first(): windows.applicationmodel.resources.core.IIterator_IStorageFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3473(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IIterator_IStorageFile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76d43c7eu, 0xfd09u, 0x5908u, 0xa2b9a49b4848294buL)
    }
}

private fun abiIResourceManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_NamedResource: CValue<GUID> get() = guidOf(0x66c9da16u, 0xd345u, 0x5bdbu, 0xb953d86dd9ea8409uL)

class IVectorView_NamedResource(ptr: COpaquePointer) : ComVector<windows.applicationmodel.resources.core.NamedResource?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.resources.core.NamedResource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3454(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.NamedResource(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3455(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66c9da16u, 0xd345u, 0x5bdbu, 0xb953d86dd9ea8409uL)
    }
}

private fun abiIResourceManager2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

val IID_IVectorView_ResourceMap: CValue<GUID> get() = guidOf(0xf2656ef5u, 0xfc27u, 0x5c24u, 0xa8c21697e0be736fuL)

class IVectorView_ResourceMap(ptr: COpaquePointer) : ComVector<windows.applicationmodel.resources.core.ResourceMap?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.resources.core.ResourceMap? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3454(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceMap(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3455(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2656ef5u, 0xfc27u, 0x5c24u, 0xa8c21697e0be736fuL)
    }
}

private fun abiIResourceManager2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIResourceManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ResourceManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val mainResourceMap: windows.applicationmodel.resources.core.ResourceMap? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceManager_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceMap(it) }
    }
    val allResourceMaps: windows.applicationmodel.resources.core.IMapView_String_ResourceMap? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceManager_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IMapView_String_ResourceMap(it) }
    }
    val defaultContext: windows.applicationmodel.resources.core.ResourceContext? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceManager_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceContext(it) }
    }
    fun loadPriFiles(files: Inspectable?): Unit = memScoped {
        val q0 = files?.let { query(it.ptr, guidOf(0x76d43c7eu, 0xfd09u, 0x5908u, 0xa2b9a49b4848294buL)) }
        checkHresult(abiIResourceManager_9(ptr, q0))
        Unit
    }
    fun unloadPriFiles(files: Inspectable?): Unit = memScoped {
        val q0 = files?.let { query(it.ptr, guidOf(0x76d43c7eu, 0xfd09u, 0x5908u, 0xa2b9a49b4848294buL)) }
        checkHresult(abiIResourceManager_10(ptr, q0))
        Unit
    }
    fun getAllNamedResourcesForPackage(packageName: String, resourceLayoutInfo: windows.applicationmodel.resources.core.ResourceLayoutInfo): windows.applicationmodel.resources.core.IVectorView_NamedResource? = memScoped {
        val h0 = hstringOf(packageName)
        val s1 = allocArray<LongVar>(3)
        resourceLayoutInfo.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceManager2_6(query(this@ResourceManager.ptr, guidOf(0x9d66fe6cu, 0xa4d7u, 0x4c23u, 0x9e85675f304c252duL)), h0, byValue(s1, 20L), out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IVectorView_NamedResource(it) }
    }
    fun getAllSubtreesForPackage(packageName: String, resourceLayoutInfo: windows.applicationmodel.resources.core.ResourceLayoutInfo): windows.applicationmodel.resources.core.IVectorView_ResourceMap? = memScoped {
        val h0 = hstringOf(packageName)
        val s1 = allocArray<LongVar>(3)
        resourceLayoutInfo.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceManager2_7(query(this@ResourceManager.ptr, guidOf(0x9d66fe6cu, 0xa4d7u, 0x4c23u, 0x9e85675f304c252duL)), h0, byValue(s1, 20L), out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IVectorView_ResourceMap(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf744d97bu, 0x9988u, 0x44fbu, 0xabd65378844cfa8buL)
        val current: windows.applicationmodel.resources.core.ResourceManager? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceManagerStatics_6(factory("Windows.ApplicationModel.Resources.Core.ResourceManager", guidOf(0x1cc0fdfcu, 0x69eeu, 0x4e43u, 0x990147f12687baf7uL)), out.ptr))
            out.value?.let { windows.applicationmodel.resources.core.ResourceManager(it) }
        }
    
        fun isResourceReference(resourceReference: String): Boolean = memScoped {
            val h0 = hstringOf(resourceReference)
            val out = alloc<UByteVar>()
            checkHresult(abiIResourceManagerStatics_7(factory("Windows.ApplicationModel.Resources.Core.ResourceManager", guidOf(0x1cc0fdfcu, 0x69eeu, 0x4e43u, 0x990147f12687baf7uL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIResourceMap_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceMap_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIResourceMap_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIResourceMap_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterator_IKeyValuePair_String_NamedResource: CValue<GUID> get() = guidOf(0x7fdcc3d7u, 0xe13eu, 0x5f76u, 0xafc60769c4086399uL)

val IID_IKeyValuePair_String_NamedResource: CValue<GUID> get() = guidOf(0xbd4b0143u, 0x3a22u, 0x5ee2u, 0x92ed7bc3c129e52buL)

private fun abiIKeyValuePair_2_6_3507(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_3508(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_NamedResource(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_3507(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: windows.applicationmodel.resources.core.NamedResource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_3508(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.NamedResource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd4b0143u, 0x3a22u, 0x5ee2u, 0x92ed7bc3c129e52buL)
    }
}

class IIterator_IKeyValuePair_String_NamedResource(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.resources.core.IKeyValuePair_String_NamedResource?>(ptr) {
    override val current: windows.applicationmodel.resources.core.IKeyValuePair_String_NamedResource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3470(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IKeyValuePair_String_NamedResource(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3471(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3472(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fdcc3d7u, 0xe13eu, 0x5f76u, 0xafc60769c4086399uL)
    }
}

class ResourceMap(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.resources.core.IKeyValuePair_String_NamedResource?>(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceMap_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    fun getValue(resource: String): windows.applicationmodel.resources.core.ResourceCandidate? = memScoped {
        val h0 = hstringOf(resource)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceMap_7(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceCandidate(it) }
    }
    fun getValue(resource: String, context: windows.applicationmodel.resources.core.ResourceContext?): windows.applicationmodel.resources.core.ResourceCandidate? = memScoped {
        val h0 = hstringOf(resource)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceMap_8(ptr, h0, context?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceCandidate(it) }
    }
    fun getSubtree(reference: String): windows.applicationmodel.resources.core.ResourceMap? = memScoped {
        val h0 = hstringOf(reference)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceMap_9(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceMap(it) }
    }
    fun lookup(key: String): windows.applicationmodel.resources.core.NamedResource? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_3492(query(this@ResourceMap.ptr, guidOf(0x4825d6c4u, 0x835au, 0x5da1u, 0x9bdd12e97e16fb7auL)), h0, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.NamedResource(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_3493(query(this@ResourceMap.ptr, guidOf(0x4825d6c4u, 0x835au, 0x5da1u, 0x9bdd12e97e16fb7auL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_3494(query(this@ResourceMap.ptr, guidOf(0x4825d6c4u, 0x835au, 0x5da1u, 0x9bdd12e97e16fb7auL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    override fun first(): windows.applicationmodel.resources.core.IIterator_IKeyValuePair_String_NamedResource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3473(query(this@ResourceMap.ptr, guidOf(0xbf16482eu, 0x80edu, 0x51f0u, 0xb9c93a804e2d6403uL)), out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IIterator_IKeyValuePair_String_NamedResource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72284824u, 0xdb8cu, 0x42f8u, 0xb08c53ff357dad82uL)
    }
}

class ResourceMapIterator(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.resources.core.IKeyValuePair_String_NamedResource?>(ptr) {
    override val current: windows.applicationmodel.resources.core.IKeyValuePair_String_NamedResource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3470(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IKeyValuePair_String_NamedResource(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3471(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3472(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fdcc3d7u, 0xe13eu, 0x5f76u, 0xafc60769c4086399uL)
    }
}

val IID_IIterator_IKeyValuePair_String_ResourceMap: CValue<GUID> get() = guidOf(0x28cf8d5eu, 0x69f6u, 0x59f6u, 0x9865bca97d59f74fuL)

val IID_IKeyValuePair_String_ResourceMap: CValue<GUID> get() = guidOf(0x159782bau, 0x798du, 0x5ae6u, 0x85c7c7bb551aae61uL)

class IKeyValuePair_String_ResourceMap(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_3507(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: windows.applicationmodel.resources.core.ResourceMap? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_3508(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceMap(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x159782bau, 0x798du, 0x5ae6u, 0x85c7c7bb551aae61uL)
    }
}

class IIterator_IKeyValuePair_String_ResourceMap(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.resources.core.IKeyValuePair_String_ResourceMap?>(ptr) {
    override val current: windows.applicationmodel.resources.core.IKeyValuePair_String_ResourceMap? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3470(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IKeyValuePair_String_ResourceMap(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3471(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3472(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28cf8d5eu, 0x69f6u, 0x59f6u, 0x9865bca97d59f74fuL)
    }
}

class ResourceMapMapView(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.resources.core.IKeyValuePair_String_ResourceMap?>(ptr) {
    fun lookup(key: String): windows.applicationmodel.resources.core.ResourceMap? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_3492(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceMap(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_3493(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_3494(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override fun first(): windows.applicationmodel.resources.core.IIterator_IKeyValuePair_String_ResourceMap? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3473(query(this@ResourceMapMapView.ptr, guidOf(0x9895431eu, 0xa817u, 0x5509u, 0x91e6d90a933ed830uL)), out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IIterator_IKeyValuePair_String_ResourceMap(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4349adeu, 0x93b1u, 0x5325u, 0xba5c05f35eeffc55uL)
    }
}

class ResourceMapMapViewIterator(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.resources.core.IKeyValuePair_String_ResourceMap?>(ptr) {
    override val current: windows.applicationmodel.resources.core.IKeyValuePair_String_ResourceMap? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3470(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IKeyValuePair_String_ResourceMap(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3471(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3472(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28cf8d5eu, 0x69f6u, 0x59f6u, 0x9865bca97d59f74fuL)
    }
}

private fun abiIResourceQualifier_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceQualifier_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceQualifier_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceQualifier_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceQualifier_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ResourceQualifier(ptr: COpaquePointer) : Inspectable(ptr) {
    val qualifierName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceQualifier_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val qualifierValue: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceQualifier_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isDefault: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIResourceQualifier_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isMatch: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIResourceQualifier_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val score: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIResourceQualifier_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x785da5b2u, 0x4afdu, 0x4376u, 0xa888c5f9a6b7a05cuL)
    }
}

val IID_IIterator_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)

val IID_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)

class IKeyValuePair_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_3507(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_3508(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)
    }
}

class IIterator_IKeyValuePair_String_String(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.resources.core.IKeyValuePair_String_String?>(ptr) {
    override val current: windows.applicationmodel.resources.core.IKeyValuePair_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3470(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IKeyValuePair_String_String(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3471(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3472(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)
    }
}

class ResourceQualifierMapView(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.resources.core.IKeyValuePair_String_String?>(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_3492(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_3493(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_3494(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override fun first(): windows.applicationmodel.resources.core.IIterator_IKeyValuePair_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3473(query(this@ResourceQualifierMapView.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)), out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IIterator_IKeyValuePair_String_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMap_2_6_3514(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_3515(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_3516(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_3492(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_3493(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_3494(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMap_2_9_3517(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_3518(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_3519(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_3520(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ResourceQualifierObservableMap(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.resources.core.IKeyValuePair_String_String?>(ptr) {
    fun onMapChanged(handler: (windows.applicationmodel.resources.core.IObservableMap_String_String?, windows.applicationmodel.resources.core.IMapChangedEventArgs_String?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xe2663f37u, 0x2e1bu, 0x500cu, 0xad68c3ed7a8f74c8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.resources.core.IObservableMap_String_String(it) }
            val p1 = lent(a1) { windows.applicationmodel.resources.core.IMapChangedEventArgs_String(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_3514(query(this@ResourceQualifierObservableMap.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_3515(query(this@ResourceQualifierObservableMap.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_3516(query(this@ResourceQualifierObservableMap.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.applicationmodel.resources.core.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_3517(query(this@ResourceQualifierObservableMap.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_3518(query(this@ResourceQualifierObservableMap.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_3519(query(this@ResourceQualifierObservableMap.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_3520(query(this@ResourceQualifierObservableMap.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL))))
        Unit
    }
    override fun first(): windows.applicationmodel.resources.core.IIterator_IKeyValuePair_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3473(query(this@ResourceQualifierObservableMap.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)), out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IIterator_IKeyValuePair_String_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e036276u, 0x2f60u, 0x55f6u, 0xb7f3f86079e6900buL)
    }
}

object ResourceQualifierPersistence {
    const val None: Int = 0
    const val LocalMachine: Int = 1
}

class ResourceQualifierVectorView(ptr: COpaquePointer) : ComVector<windows.applicationmodel.resources.core.ResourceQualifier?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.resources.core.ResourceQualifier? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3454(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.ResourceQualifier(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3455(ptr, out.ptr))
        out.value
    }
    fun first(): windows.applicationmodel.resources.core.IIterator_ResourceQualifier? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3473(query(this@ResourceQualifierVectorView.ptr, guidOf(0x2eee68e2u, 0x687cu, 0x5f7au, 0xa14e588c4d3089e1uL)), out.ptr))
        out.value?.let { windows.applicationmodel.resources.core.IIterator_ResourceQualifier(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb82c58dcu, 0x1cc0u, 0x53f0u, 0xb0f466ef39a81cd6uL)
    }
}

