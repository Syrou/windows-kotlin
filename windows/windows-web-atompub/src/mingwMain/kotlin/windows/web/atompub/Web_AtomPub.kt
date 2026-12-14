@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.web.atompub

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IAsyncOperationWithProgress_ServiceDocument_RetrievalProgress: CValue<GUID> get() = guidOf(0xda07abf4u, 0x91fau, 0x5c96u, 0x84cb459ea97b934duL)

private fun abiIAtomPubClient_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperationWithProgress_IInputStream_RetrievalProgress: CValue<GUID> get() = guidOf(0xf71cff65u, 0xe737u, 0x5345u, 0xb38ffd445d2dc7e2uL)

private fun abiIAtomPubClient_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperationWithProgress_SyndicationItem_RetrievalProgress: CValue<GUID> get() = guidOf(0x44fa5a15u, 0x1204u, 0x521cu, 0x85e501259301d527uL)

private fun abiIAtomPubClient_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperationWithProgress_SyndicationItem_TransferProgress: CValue<GUID> get() = guidOf(0xe57d0717u, 0x27c0u, 0x561eu, 0xb4b372aa2b1e3fc9uL)

private fun abiIAtomPubClient_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIAtomPubClient_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

val IID_IAsyncActionWithProgress_TransferProgress: CValue<GUID> get() = guidOf(0xb7eb83f5u, 0xa746u, 0x50f2u, 0xb91f31803161ccc7uL)

private fun abiIAtomPubClient_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIAtomPubClient_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAtomPubClient_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAtomPubClient_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAtomPubClient_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAtomPubClient_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISyndicationClient_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISyndicationClient_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISyndicationClient_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISyndicationClient_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperationWithProgress_SyndicationFeed_RetrievalProgress: CValue<GUID> get() = guidOf(0x92eaf151u, 0x415eu, 0x5f87u, 0x8095781623c88998uL)

private fun abiISyndicationClient_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAtomPubClientFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AtomPubClient(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(serverCredential: windows.security.credentials.PasswordCredential?) : this(newAtomPubClient0(serverCredential))
    constructor() : this(activate("Windows.Web.AtomPub.AtomPubClient"))
    suspend fun retrieveServiceDocumentAsync(uri: windows.foundation.Uri?): windows.web.atompub.ServiceDocument? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAtomPubClient_6(ptr, uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x5f03b1d3u, 0x470du, 0x5be7u, 0x81761c9a46010900uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.atompub.ServiceDocument(it) }
            }
        }
    }
    suspend fun retrieveMediaResourceAsync(uri: windows.foundation.Uri?): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAtomPubClient_7(ptr, uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x76772ec1u, 0xc26fu, 0x5f6eu, 0x8d3b8314107cefebuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IInputStream(it) }
            }
        }
    }
    suspend fun retrieveResourceAsync(uri: windows.foundation.Uri?): windows.web.syndication.SyndicationItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAtomPubClient_8(ptr, uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x9de7422bu, 0x4bc3u, 0x5546u, 0x87b82eebfd60be48uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.syndication.SyndicationItem(it) }
            }
        }
    }
    suspend fun createResourceAsync(uri: windows.foundation.Uri?, description: String, item: windows.web.syndication.SyndicationItem?): windows.web.syndication.SyndicationItem? {
        val operation = memScoped {
            val h1 = hstringOf(description)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAtomPubClient_9(ptr, uri?.ptr, h1, item?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x8a796ea9u, 0xff95u, 0x50efu, 0x93ea711bf7946473uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.syndication.SyndicationItem(it) }
            }
        }
    }
    suspend fun createMediaResourceAsync(uri: windows.foundation.Uri?, mediaType: String, description: String, mediaStream: Inspectable?): windows.web.syndication.SyndicationItem? {
        val operation = memScoped {
            val h1 = hstringOf(mediaType)
            val h2 = hstringOf(description)
            val q3 = mediaStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAtomPubClient_10(ptr, uri?.ptr, h1, h2, q3, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x8a796ea9u, 0xff95u, 0x50efu, 0x93ea711bf7946473uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.syndication.SyndicationItem(it) }
            }
        }
    }
    suspend fun updateMediaResourceAsync(uri: windows.foundation.Uri?, mediaType: String, mediaStream: Inspectable?): Unit {
        val operation = memScoped {
            val h1 = hstringOf(mediaType)
            val q2 = mediaStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAtomPubClient_11(ptr, uri?.ptr, h1, q2, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xf1c031c8u, 0x90bfu, 0x5caeu, 0xadf6155b4aedfb60uL)) { op ->
            results(op, 10)
        }
    }
    suspend fun updateResourceAsync(uri: windows.foundation.Uri?, item: windows.web.syndication.SyndicationItem?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAtomPubClient_12(ptr, uri?.ptr, item?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xf1c031c8u, 0x90bfu, 0x5caeu, 0xadf6155b4aedfb60uL)) { op ->
            results(op, 10)
        }
    }
    suspend fun updateResourceItemAsync(item: windows.web.syndication.SyndicationItem?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAtomPubClient_13(ptr, item?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xf1c031c8u, 0x90bfu, 0x5caeu, 0xadf6155b4aedfb60uL)) { op ->
            results(op, 10)
        }
    }
    suspend fun deleteResourceAsync(uri: windows.foundation.Uri?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAtomPubClient_14(ptr, uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xf1c031c8u, 0x90bfu, 0x5caeu, 0xadf6155b4aedfb60uL)) { op ->
            results(op, 10)
        }
    }
    suspend fun deleteResourceItemAsync(item: windows.web.syndication.SyndicationItem?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAtomPubClient_15(ptr, item?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xf1c031c8u, 0x90bfu, 0x5caeu, 0xadf6155b4aedfb60uL)) { op ->
            results(op, 10)
        }
    }
    fun cancelAsyncOperations(): Unit = memScoped {
        checkHresult(abiIAtomPubClient_16(ptr))
        Unit
    }
    var serverCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationClient_6(query(this@AtomPubClient.ptr, guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)), out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_7(query(this@AtomPubClient.ptr, guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)), value?.ptr))
        }
    var proxyCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationClient_8(query(this@AtomPubClient.ptr, guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)), out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_9(query(this@AtomPubClient.ptr, guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)), value?.ptr))
        }
    var maxResponseBufferSize: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISyndicationClient_10(query(this@AtomPubClient.ptr, guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_11(query(this@AtomPubClient.ptr, guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)), value))
        }
    var timeout: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISyndicationClient_12(query(this@AtomPubClient.ptr, guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_13(query(this@AtomPubClient.ptr, guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)), value))
        }
    var bypassCacheOnRetrieve: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISyndicationClient_14(query(this@AtomPubClient.ptr, guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_15(query(this@AtomPubClient.ptr, guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)), (if (value) 1 else 0).toUByte()))
        }
    fun setRequestHeader(name: String, value0: String): Unit = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        checkHresult(abiISyndicationClient_16(query(this@AtomPubClient.ptr, guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)), h0, h1))
        Unit
    }
    suspend fun retrieveFeedAsync(uri: windows.foundation.Uri?): windows.web.syndication.SyndicationFeed? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISyndicationClient_17(query(this@AtomPubClient.ptr, guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)), uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xe3d7f70u, 0x4e8cu, 0x5260u, 0xa7e5786e05bded99uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.syndication.SyndicationFeed(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35392c38u, 0xcdedu, 0x4d4cu, 0x963705f15c1c9406uL)
    }
}

private fun newAtomPubClient0(serverCredential: windows.security.credentials.PasswordCredential?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAtomPubClientFactory_6(factory("Windows.Web.AtomPub.AtomPubClient", guidOf(0x49d55012u, 0x57cbu, 0x4bdeu, 0xab9f2610b172777buL)), serverCredential?.ptr, out.ptr))
    out.value!!
}

private fun abiIResourceCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SyndicationCategory: CValue<GUID> get() = guidOf(0xa1ac007cu, 0x9d94u, 0x552eu, 0x840e139f109a9b88uL)

private fun abiIVectorView_1_6_31854(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_31855(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_SyndicationCategory(ptr: COpaquePointer) : ComVector<windows.web.syndication.SyndicationCategory?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.SyndicationCategory? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31854(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationCategory(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31855(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1ac007cu, 0x9d94u, 0x552eu, 0x840e139f109a9b88uL)
    }
}

private fun abiIResourceCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31854(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31855(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIResourceCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_SyndicationAttribute: CValue<GUID> get() = guidOf(0x2fe84e7bu, 0x2350u, 0x5941u, 0x94b5a64677b585d1uL)

private fun abiIVector_1_6_31868(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_31869(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SyndicationAttribute: CValue<GUID> get() = guidOf(0xc1d6d1ccu, 0x69ceu, 0x5486u, 0x9f35c87e13111387uL)

class IVectorView_SyndicationAttribute(ptr: COpaquePointer) : ComVector<windows.web.syndication.SyndicationAttribute?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.SyndicationAttribute? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31854(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationAttribute(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31855(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1d6d1ccu, 0x69ceu, 0x5486u, 0x9f35c87e13111387uL)
    }
}

private fun abiIVector_1_8_31870(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_31871(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_31872(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_31873(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_31874(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_31875(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_31876(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_SyndicationAttribute(ptr: COpaquePointer) : ComVector<windows.web.syndication.SyndicationAttribute?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.SyndicationAttribute? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_31868(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationAttribute(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_31869(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.web.atompub.IVectorView_SyndicationAttribute? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_31870(ptr, out.ptr))
        out.value?.let { windows.web.atompub.IVectorView_SyndicationAttribute(it) }
    }
    operator fun set(index: UInt, value0: windows.web.syndication.SyndicationAttribute?): Unit = memScoped {
        checkHresult(abiIVector_1_10_31871(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.syndication.SyndicationAttribute?): Unit = memScoped {
        checkHresult(abiIVector_1_11_31872(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_31873(ptr, index))
        Unit
    }
    fun append(value0: windows.web.syndication.SyndicationAttribute?): Unit = memScoped {
        checkHresult(abiIVector_1_13_31874(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_31875(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_31876(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2fe84e7bu, 0x2350u, 0x5941u, 0x94b5a64677b585d1uL)
    }
}

private fun abiISyndicationNode_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ISyndicationNode: CValue<GUID> get() = guidOf(0xf4508afau, 0x9f02u, 0x5eb8u, 0xa38914bbe5193ac0uL)

val IID_IVectorView_ISyndicationNode: CValue<GUID> get() = guidOf(0x6b4bd4a1u, 0xb4f6u, 0x5433u, 0xafd7bd2e501a1041uL)

class IVectorView_ISyndicationNode(ptr: COpaquePointer) : ComVector<windows.web.syndication.ISyndicationNode?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.ISyndicationNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31854(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.ISyndicationNode(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31855(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b4bd4a1u, 0xb4f6u, 0x5433u, 0xafd7bd2e501a1041uL)
    }
}

class IVector_ISyndicationNode(ptr: COpaquePointer) : ComVector<windows.web.syndication.ISyndicationNode?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.ISyndicationNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_31868(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.ISyndicationNode(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_31869(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.web.atompub.IVectorView_ISyndicationNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_31870(ptr, out.ptr))
        out.value?.let { windows.web.atompub.IVectorView_ISyndicationNode(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)) }
        checkHresult(abiIVector_1_10_31871(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)) }
        checkHresult(abiIVector_1_11_31872(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_31873(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)) }
        checkHresult(abiIVector_1_13_31874(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_31875(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_31876(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4508afau, 0x9f02u, 0x5eb8u, 0xa38914bbe5193ac0uL)
    }
}

private fun abiISyndicationNode_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ResourceCollection(ptr: COpaquePointer) : Inspectable(ptr) {
    val title: windows.web.syndication.ISyndicationText? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceCollection_6(ptr, out.ptr))
        out.value?.let { windows.web.syndication.ISyndicationText(it) }
    }
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceCollection_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val categories: windows.web.atompub.IVectorView_SyndicationCategory? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceCollection_8(ptr, out.ptr))
        out.value?.let { windows.web.atompub.IVectorView_SyndicationCategory(it) }
    }
    val accepts: windows.web.atompub.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceCollection_9(ptr, out.ptr))
        out.value?.let { windows.web.atompub.IVectorView_String(it) }
    }
    var nodeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_6(query(this@ResourceCollection.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_7(query(this@ResourceCollection.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeNamespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_8(query(this@ResourceCollection.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_9(query(this@ResourceCollection.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_10(query(this@ResourceCollection.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_11(query(this@ResourceCollection.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_12(query(this@ResourceCollection.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_13(query(this@ResourceCollection.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var baseUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_14(query(this@ResourceCollection.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationNode_15(query(this@ResourceCollection.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), value?.ptr))
        }
    val attributeExtensions: windows.web.atompub.IVector_SyndicationAttribute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_16(query(this@ResourceCollection.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.atompub.IVector_SyndicationAttribute(it) }
    }
    val elementExtensions: windows.web.atompub.IVector_ISyndicationNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_17(query(this@ResourceCollection.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.atompub.IVector_ISyndicationNode(it) }
    }
    fun getXmlDocument(format: Int): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_18(query(this@ResourceCollection.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), format, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f5fd609u, 0xbc88u, 0x41d4u, 0x88fa3de6704d428euL)
    }
}

val IID_IVectorView_Workspace: CValue<GUID> get() = guidOf(0xd0d7b58du, 0xd97eu, 0x5761u, 0xbe6642b85b3d19c8uL)

class IVectorView_Workspace(ptr: COpaquePointer) : ComVector<windows.web.atompub.Workspace?>(ptr) {
    override operator fun get(index: UInt): windows.web.atompub.Workspace? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31854(ptr, index, out.ptr))
        out.value?.let { windows.web.atompub.Workspace(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31855(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0d7b58du, 0xd97eu, 0x5761u, 0xbe6642b85b3d19c8uL)
    }
}

private fun abiIServiceDocument_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ServiceDocument(ptr: COpaquePointer) : Inspectable(ptr) {
    val workspaces: windows.web.atompub.IVectorView_Workspace? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServiceDocument_6(ptr, out.ptr))
        out.value?.let { windows.web.atompub.IVectorView_Workspace(it) }
    }
    var nodeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_6(query(this@ServiceDocument.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_7(query(this@ServiceDocument.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeNamespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_8(query(this@ServiceDocument.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_9(query(this@ServiceDocument.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_10(query(this@ServiceDocument.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_11(query(this@ServiceDocument.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_12(query(this@ServiceDocument.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_13(query(this@ServiceDocument.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var baseUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_14(query(this@ServiceDocument.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationNode_15(query(this@ServiceDocument.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), value?.ptr))
        }
    val attributeExtensions: windows.web.atompub.IVector_SyndicationAttribute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_16(query(this@ServiceDocument.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.atompub.IVector_SyndicationAttribute(it) }
    }
    val elementExtensions: windows.web.atompub.IVector_ISyndicationNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_17(query(this@ServiceDocument.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.atompub.IVector_ISyndicationNode(it) }
    }
    fun getXmlDocument(format: Int): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_18(query(this@ServiceDocument.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), format, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b7ec771u, 0x2ab3u, 0x4dbeu, 0x8bcc778f92b75e51uL)
    }
}

private fun abiIWorkspace_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ResourceCollection: CValue<GUID> get() = guidOf(0x32f021c7u, 0x368bu, 0x5cfau, 0x829c4acf8a36c810uL)

class IVectorView_ResourceCollection(ptr: COpaquePointer) : ComVector<windows.web.atompub.ResourceCollection?>(ptr) {
    override operator fun get(index: UInt): windows.web.atompub.ResourceCollection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31854(ptr, index, out.ptr))
        out.value?.let { windows.web.atompub.ResourceCollection(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31855(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32f021c7u, 0x368bu, 0x5cfau, 0x829c4acf8a36c810uL)
    }
}

private fun abiIWorkspace_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Workspace(ptr: COpaquePointer) : Inspectable(ptr) {
    val title: windows.web.syndication.ISyndicationText? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkspace_6(ptr, out.ptr))
        out.value?.let { windows.web.syndication.ISyndicationText(it) }
    }
    val collections: windows.web.atompub.IVectorView_ResourceCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkspace_7(ptr, out.ptr))
        out.value?.let { windows.web.atompub.IVectorView_ResourceCollection(it) }
    }
    var nodeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_6(query(this@Workspace.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_7(query(this@Workspace.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeNamespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_8(query(this@Workspace.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_9(query(this@Workspace.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_10(query(this@Workspace.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_11(query(this@Workspace.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_12(query(this@Workspace.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_13(query(this@Workspace.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var baseUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_14(query(this@Workspace.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationNode_15(query(this@Workspace.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), value?.ptr))
        }
    val attributeExtensions: windows.web.atompub.IVector_SyndicationAttribute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_16(query(this@Workspace.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.atompub.IVector_SyndicationAttribute(it) }
    }
    val elementExtensions: windows.web.atompub.IVector_ISyndicationNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_17(query(this@Workspace.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.atompub.IVector_ISyndicationNode(it) }
    }
    fun getXmlDocument(format: Int): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_18(query(this@Workspace.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), format, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb41da63bu, 0xa4b8u, 0x4036u, 0x89c583c31266ba49uL)
    }
}

