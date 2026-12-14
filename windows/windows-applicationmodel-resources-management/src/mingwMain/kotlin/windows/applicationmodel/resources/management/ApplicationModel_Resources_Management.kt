@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.resources.management

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIIndexedResourceCandidate_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIndexedResourceCandidate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_3523(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_3524(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_3525(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_3523(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_3524(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_3525(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIIndexedResourceCandidate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IndexedResourceQualifier: CValue<GUID> get() = guidOf(0x239ded48u, 0xce04u, 0x51f2u, 0xb2c9a5e5ab671b8duL)

private fun abiIVectorView_1_6_3527(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_3528(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IndexedResourceQualifier(ptr: COpaquePointer) : ComVector<windows.applicationmodel.resources.management.IndexedResourceQualifier?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.resources.management.IndexedResourceQualifier? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3527(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.resources.management.IndexedResourceQualifier(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3528(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x239ded48u, 0xce04u, 0x51f2u, 0xb2c9a5e5ab671b8duL)
    }
}

private fun abiIIndexedResourceCandidate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIndexedResourceCandidate_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIndexedResourceCandidate_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IndexedResourceCandidate(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIndexedResourceCandidate_6(ptr, out.ptr))
        out.value
    }
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexedResourceCandidate_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val metadata: windows.applicationmodel.resources.management.IMapView_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexedResourceCandidate_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.management.IMapView_String_String(it) }
    }
    val qualifiers: windows.applicationmodel.resources.management.IVectorView_IndexedResourceQualifier? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexedResourceCandidate_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.management.IVectorView_IndexedResourceQualifier(it) }
    }
    val valueAsString: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexedResourceCandidate_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getQualifierValue(qualifierName: String): String = memScoped {
        val h0 = hstringOf(qualifierName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexedResourceCandidate_11(ptr, h0, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe619ef3u, 0xfaecu, 0x4414u, 0xa9d754acd5953f29uL)
    }
}

private fun abiIIndexedResourceQualifier_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIndexedResourceQualifier_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IndexedResourceQualifier(ptr: COpaquePointer) : Inspectable(ptr) {
    val qualifierName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexedResourceQualifier_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val qualifierValue: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexedResourceQualifier_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdae3bb9bu, 0xd304u, 0x497fu, 0xa168a340042c8adbuL)
    }
}

object IndexedResourceType {
    const val String: Int = 0
    const val Path: Int = 1
    const val EmbeddedData: Int = 2
}

private fun abiIResourceIndexer_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_IndexedResourceCandidate: CValue<GUID> get() = guidOf(0xd2d41b8au, 0x6616u, 0x5de8u, 0xaaf932ae51f67fcbuL)

private fun abiIResourceIndexer_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVectorView_IndexedResourceCandidate(ptr: COpaquePointer) : ComVector<windows.applicationmodel.resources.management.IndexedResourceCandidate?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.resources.management.IndexedResourceCandidate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3527(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.resources.management.IndexedResourceCandidate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3528(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1da243f1u, 0xbb95u, 0x543eu, 0x95c65fd196b34b6fuL)
    }
}

private fun abiIResourceIndexerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIResourceIndexerFactory2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class ResourceIndexer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(projectRoot: windows.foundation.Uri?) : this(newResourceIndexer0(projectRoot))
    constructor(projectRoot: windows.foundation.Uri?, extensionDllPath: windows.foundation.Uri?) : this(newResourceIndexer0(projectRoot, extensionDllPath))
    fun indexFilePath(filePath: windows.foundation.Uri?): windows.applicationmodel.resources.management.IndexedResourceCandidate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceIndexer_6(ptr, filePath?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.resources.management.IndexedResourceCandidate(it) }
    }
    suspend fun indexFileContentsAsync(file: windows.foundation.Uri?): windows.applicationmodel.resources.management.IVectorView_IndexedResourceCandidate? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceIndexer_7(ptr, file?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4f2b3869u, 0xd059u, 0x5739u, 0x906c9eb2729c2fdeuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.resources.management.IVectorView_IndexedResourceCandidate(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d4cf9a5u, 0xe32fu, 0x4ab2u, 0x874896350a016da3uL)
    }
}

private fun newResourceIndexer0(projectRoot: windows.foundation.Uri?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIResourceIndexerFactory_6(factory("Windows.ApplicationModel.Resources.Management.ResourceIndexer", guidOf(0xb8de3f09u, 0x31cdu, 0x4d97u, 0xbd308d39f742bc61uL)), projectRoot?.ptr, out.ptr))
    out.value!!
}

private fun newResourceIndexer0(projectRoot: windows.foundation.Uri?, extensionDllPath: windows.foundation.Uri?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIResourceIndexerFactory2_6(factory("Windows.ApplicationModel.Resources.Management.ResourceIndexer", guidOf(0x6040f18du, 0xd5e5u, 0x4b60u, 0x9201cd279cbcfed9uL)), projectRoot?.ptr, extensionDllPath?.ptr, out.ptr))
    out.value!!
}

