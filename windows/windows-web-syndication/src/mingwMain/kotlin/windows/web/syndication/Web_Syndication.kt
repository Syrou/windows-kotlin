@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.web.syndication

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISyndicationClient_6_32337(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_7_32338(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_8_32339(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_9_32340(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_10_32341(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_11_32342(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISyndicationClient_12_32343(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_13_32344(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISyndicationClient_14_32345(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationClient_15_32346(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISyndicationClient_16_32347(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperationWithProgress_SyndicationFeed_RetrievalProgress: CValue<GUID> get() = guidOf(0x92eaf151u, 0x415eu, 0x5f87u, 0x8095781623c88998uL)

private fun abiISyndicationClient_17_32348(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ISyndicationClient(ptr: COpaquePointer) : Inspectable(ptr) {
    var serverCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationClient_6_32337(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_7_32338(ptr, value?.ptr))
        }
    var proxyCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationClient_8_32339(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_9_32340(ptr, value?.ptr))
        }
    var maxResponseBufferSize: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISyndicationClient_10_32341(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_11_32342(ptr, value))
        }
    var timeout: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISyndicationClient_12_32343(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_13_32344(ptr, value))
        }
    var bypassCacheOnRetrieve: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISyndicationClient_14_32345(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_15_32346(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun setRequestHeader(name: String, value0: String): Unit = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        checkHresult(abiISyndicationClient_16_32347(ptr, h0, h1))
        Unit
    }
    suspend fun retrieveFeedAsync(uri: windows.foundation.Uri?): windows.web.syndication.SyndicationFeed? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISyndicationClient_17_32348(ptr, uri?.ptr, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)
    }
}

private fun abiISyndicationNode_6_32349(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_7_32350(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_8_32351(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_9_32352(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_10_32353(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_11_32354(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_12_32355(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_13_32356(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_14_32357(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_15_32358(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_SyndicationAttribute: CValue<GUID> get() = guidOf(0x2fe84e7bu, 0x2350u, 0x5941u, 0x94b5a64677b585d1uL)

private fun abiIVector_1_6_32359(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_32360(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SyndicationAttribute: CValue<GUID> get() = guidOf(0xc1d6d1ccu, 0x69ceu, 0x5486u, 0x9f35c87e13111387uL)

private fun abiIVectorView_1_6_32361(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_32362(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_SyndicationAttribute(ptr: COpaquePointer) : ComVector<windows.web.syndication.SyndicationAttribute?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.SyndicationAttribute? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32361(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationAttribute(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32362(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1d6d1ccu, 0x69ceu, 0x5486u, 0x9f35c87e13111387uL)
    }
}

private fun abiIVector_1_8_32363(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_32364(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_32365(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_32366(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_32367(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_32368(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_32369(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_SyndicationAttribute(ptr: COpaquePointer) : ComVector<windows.web.syndication.SyndicationAttribute?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.SyndicationAttribute? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32359(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationAttribute(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32360(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.web.syndication.IVectorView_SyndicationAttribute? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32363(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVectorView_SyndicationAttribute(it) }
    }
    operator fun set(index: UInt, value0: windows.web.syndication.SyndicationAttribute?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32364(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.syndication.SyndicationAttribute?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32365(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32366(ptr, index))
        Unit
    }
    fun append(value0: windows.web.syndication.SyndicationAttribute?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32367(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32368(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32369(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2fe84e7bu, 0x2350u, 0x5941u, 0x94b5a64677b585d1uL)
    }
}

private fun abiISyndicationNode_16_32370(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ISyndicationNode: CValue<GUID> get() = guidOf(0xf4508afau, 0x9f02u, 0x5eb8u, 0xa38914bbe5193ac0uL)

val IID_IVectorView_ISyndicationNode: CValue<GUID> get() = guidOf(0x6b4bd4a1u, 0xb4f6u, 0x5433u, 0xafd7bd2e501a1041uL)

class IVectorView_ISyndicationNode(ptr: COpaquePointer) : ComVector<windows.web.syndication.ISyndicationNode?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.ISyndicationNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32361(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.ISyndicationNode(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32362(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b4bd4a1u, 0xb4f6u, 0x5433u, 0xafd7bd2e501a1041uL)
    }
}

class IVector_ISyndicationNode(ptr: COpaquePointer) : ComVector<windows.web.syndication.ISyndicationNode?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.ISyndicationNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32359(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.ISyndicationNode(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32360(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.web.syndication.IVectorView_ISyndicationNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32363(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVectorView_ISyndicationNode(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)) }
        checkHresult(abiIVector_1_10_32364(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)) }
        checkHresult(abiIVector_1_11_32365(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32366(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)) }
        checkHresult(abiIVector_1_13_32367(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32368(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32369(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4508afau, 0x9f02u, 0x5eb8u, 0xa38914bbe5193ac0uL)
    }
}

private fun abiISyndicationNode_17_32371(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationNode_18_32372(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ISyndicationNode(ptr: COpaquePointer) : Inspectable(ptr) {
    var nodeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_6_32349(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_7_32350(ptr, h0))
        }
    var nodeNamespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_8_32351(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_9_32352(ptr, h0))
        }
    var nodeValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_10_32353(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_11_32354(ptr, h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_12_32355(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_13_32356(ptr, h0))
        }
    var baseUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_14_32357(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationNode_15_32358(ptr, value?.ptr))
        }
    val attributeExtensions: windows.web.syndication.IVector_SyndicationAttribute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_16_32370(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationAttribute(it) }
    }
    val elementExtensions: windows.web.syndication.IVector_ISyndicationNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_17_32371(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVector_ISyndicationNode(it) }
    }
    fun getXmlDocument(format: Int): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_18_32372(ptr, format, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)
    }
}

private fun abiISyndicationText_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationText_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationText_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationText_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationText_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationText_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISyndicationText(ptr: COpaquePointer) : Inspectable(ptr) {
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationText_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationText_7(ptr, h0))
        }
    var type: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationText_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationText_9(ptr, h0))
        }
    var xml: windows.data.xml.dom.XmlDocument?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationText_10(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationText_11(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)
    }
}

data class RetrievalProgress(val bytesRetrieved: UInt, val totalBytesToRetrieve: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = bytesRetrieved
        fieldAt<UIntVar>(memory, 4L).value = totalBytesToRetrieve
    }

    companion object {
        fun read(memory: COpaquePointer): RetrievalProgress = RetrievalProgress(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value)
    }
}

private fun abiISyndicationAttribute_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationAttribute_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationAttribute_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationAttribute_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationAttribute_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationAttribute_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationAttributeFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class SyndicationAttribute(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Web.Syndication.SyndicationAttribute"))
    constructor(attributeName: String, attributeNamespace: String, attributeValue: String) : this(newSyndicationAttribute0(attributeName, attributeNamespace, attributeValue))
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationAttribute_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationAttribute_7(ptr, h0))
        }
    var namespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationAttribute_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationAttribute_9(ptr, h0))
        }
    var value: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationAttribute_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationAttribute_11(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71e8f969u, 0x526eu, 0x4001u, 0x9a91e84f83161ab1uL)
    }
}

private fun newSyndicationAttribute0(attributeName: String, attributeNamespace: String, attributeValue: String): COpaquePointer = memScoped {
    val h0 = hstringOf(attributeName)
    val h1 = hstringOf(attributeNamespace)
    val h2 = hstringOf(attributeValue)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationAttributeFactory_6(factory("Windows.Web.Syndication.SyndicationAttribute", guidOf(0x624f1599u, 0xed3eu, 0x420fu, 0xbe86640414886e4buL)), h0, h1, h2, out.ptr))
    out.value!!
}

private fun abiISyndicationCategory_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationCategory_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationCategory_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationCategory_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationCategory_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationCategory_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationCategoryFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyndicationCategoryFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class SyndicationCategory(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Web.Syndication.SyndicationCategory"))
    constructor(term: String) : this(newSyndicationCategory0(term))
    constructor(term: String, scheme: String, label: String) : this(newSyndicationCategory1(term, scheme, label))
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationCategory_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationCategory_7(ptr, h0))
        }
    var scheme: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationCategory_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationCategory_9(ptr, h0))
        }
    var term: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationCategory_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationCategory_11(ptr, h0))
        }
    var nodeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_6_32349(query(this@SyndicationCategory.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_7_32350(query(this@SyndicationCategory.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeNamespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_8_32351(query(this@SyndicationCategory.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_9_32352(query(this@SyndicationCategory.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_10_32353(query(this@SyndicationCategory.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_11_32354(query(this@SyndicationCategory.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_12_32355(query(this@SyndicationCategory.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_13_32356(query(this@SyndicationCategory.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var baseUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_14_32357(query(this@SyndicationCategory.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationNode_15_32358(query(this@SyndicationCategory.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), value?.ptr))
        }
    val attributeExtensions: windows.web.syndication.IVector_SyndicationAttribute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_16_32370(query(this@SyndicationCategory.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationAttribute(it) }
    }
    val elementExtensions: windows.web.syndication.IVector_ISyndicationNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_17_32371(query(this@SyndicationCategory.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_ISyndicationNode(it) }
    }
    fun getXmlDocument(format: Int): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_18_32372(query(this@SyndicationCategory.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), format, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8715626fu, 0xcbau, 0x4a7fu, 0x89ffecb5281423b6uL)
    }
}

private fun newSyndicationCategory0(term: String): COpaquePointer = memScoped {
    val h0 = hstringOf(term)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationCategoryFactory_6(factory("Windows.Web.Syndication.SyndicationCategory", guidOf(0xab42802fu, 0x49e0u, 0x4525u, 0x8ab2ab45c02528ffuL)), h0, out.ptr))
    out.value!!
}

private fun newSyndicationCategory1(term: String, scheme: String, label: String): COpaquePointer = memScoped {
    val h0 = hstringOf(term)
    val h1 = hstringOf(scheme)
    val h2 = hstringOf(label)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationCategoryFactory_7(factory("Windows.Web.Syndication.SyndicationCategory", guidOf(0xab42802fu, 0x49e0u, 0x4525u, 0x8ab2ab45c02528ffuL)), h0, h1, h2, out.ptr))
    out.value!!
}

private fun abiISyndicationClientFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SyndicationClient(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Web.Syndication.SyndicationClient"))
    constructor(serverCredential: windows.security.credentials.PasswordCredential?) : this(newSyndicationClient0(serverCredential))
    var serverCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationClient_6_32337(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_7_32338(ptr, value?.ptr))
        }
    var proxyCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationClient_8_32339(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_9_32340(ptr, value?.ptr))
        }
    var maxResponseBufferSize: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISyndicationClient_10_32341(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_11_32342(ptr, value))
        }
    var timeout: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISyndicationClient_12_32343(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_13_32344(ptr, value))
        }
    var bypassCacheOnRetrieve: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISyndicationClient_14_32345(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationClient_15_32346(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun setRequestHeader(name: String, value0: String): Unit = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        checkHresult(abiISyndicationClient_16_32347(ptr, h0, h1))
        Unit
    }
    suspend fun retrieveFeedAsync(uri: windows.foundation.Uri?): windows.web.syndication.SyndicationFeed? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISyndicationClient_17_32348(ptr, uri?.ptr, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0x9e18a9b7u, 0x7249u, 0x4b45u, 0xb2297df895a5a1f5uL)
    }
}

private fun newSyndicationClient0(serverCredential: windows.security.credentials.PasswordCredential?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationClientFactory_6(factory("Windows.Web.Syndication.SyndicationClient", guidOf(0x2ec4b32cu, 0xa79bu, 0x4114u, 0xb29a05dffbafb9a4uL)), serverCredential?.ptr, out.ptr))
    out.value!!
}

private fun abiISyndicationContent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationContent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationContentFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISyndicationContentFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SyndicationContent(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(text: String, type: Int) : this(newSyndicationContent0(text, type))
    constructor(sourceUri: windows.foundation.Uri?) : this(newSyndicationContent1(sourceUri))
    constructor() : this(activate("Windows.Web.Syndication.SyndicationContent"))
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationText_6(query(this@SyndicationContent.ptr, guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationText_7(query(this@SyndicationContent.ptr, guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)), h0))
        }
    var type: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationText_8(query(this@SyndicationContent.ptr, guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationText_9(query(this@SyndicationContent.ptr, guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)), h0))
        }
    var xml: windows.data.xml.dom.XmlDocument?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationText_10(query(this@SyndicationContent.ptr, guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)), out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationText_11(query(this@SyndicationContent.ptr, guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)), value?.ptr))
        }
    var nodeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_6_32349(query(this@SyndicationContent.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_7_32350(query(this@SyndicationContent.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeNamespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_8_32351(query(this@SyndicationContent.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_9_32352(query(this@SyndicationContent.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_10_32353(query(this@SyndicationContent.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_11_32354(query(this@SyndicationContent.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_12_32355(query(this@SyndicationContent.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_13_32356(query(this@SyndicationContent.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var baseUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_14_32357(query(this@SyndicationContent.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationNode_15_32358(query(this@SyndicationContent.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), value?.ptr))
        }
    val attributeExtensions: windows.web.syndication.IVector_SyndicationAttribute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_16_32370(query(this@SyndicationContent.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationAttribute(it) }
    }
    val elementExtensions: windows.web.syndication.IVector_ISyndicationNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_17_32371(query(this@SyndicationContent.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_ISyndicationNode(it) }
    }
    fun getXmlDocument(format: Int): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_18_32372(query(this@SyndicationContent.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), format, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }
    var sourceUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationContent_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationContent_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4641fefeu, 0xe55u, 0x40d0u, 0xb8d06a2ccba9fc7cuL)
    }
}

private fun newSyndicationContent0(text: String, type: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(text)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationContentFactory_6(factory("Windows.Web.Syndication.SyndicationContent", guidOf(0x3d2fbb93u, 0x9520u, 0x4173u, 0x93887e2df324a8a0uL)), h0, type, out.ptr))
    out.value!!
}

private fun newSyndicationContent1(sourceUri: windows.foundation.Uri?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationContentFactory_7(factory("Windows.Web.Syndication.SyndicationContent", guidOf(0x3d2fbb93u, 0x9520u, 0x4173u, 0x93887e2df324a8a0uL)), sourceUri?.ptr, out.ptr))
    out.value!!
}

private fun abiISyndicationErrorStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class SyndicationError(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getStatus(hresult: Int): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiISyndicationErrorStatics_6(factory("Windows.Web.Syndication.SyndicationError", guidOf(0x1fbb2361u, 0x45c7u, 0x4833u, 0x8aa0be5f3b58a7f4uL)), hresult, out.ptr))
            out.value
        }
    
    }
}

object SyndicationErrorStatus {
    const val Unknown: Int = 0
    const val MissingRequiredElement: Int = 1
    const val MissingRequiredAttribute: Int = 2
    const val InvalidXml: Int = 3
    const val UnexpectedContent: Int = 4
    const val UnsupportedFormat: Int = 5
}

val IID_IVector_SyndicationPerson: CValue<GUID> get() = guidOf(0xab772cd6u, 0x8ce7u, 0x5db9u, 0x83ac0db9e44a1b0cuL)

val IID_IVectorView_SyndicationPerson: CValue<GUID> get() = guidOf(0xe450d3du, 0xe750u, 0x5787u, 0x885b488abc72b5b9uL)

class IVectorView_SyndicationPerson(ptr: COpaquePointer) : ComVector<windows.web.syndication.SyndicationPerson?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.SyndicationPerson? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32361(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationPerson(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32362(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe450d3du, 0xe750u, 0x5787u, 0x885b488abc72b5b9uL)
    }
}

class IVector_SyndicationPerson(ptr: COpaquePointer) : ComVector<windows.web.syndication.SyndicationPerson?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.SyndicationPerson? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32359(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationPerson(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32360(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.web.syndication.IVectorView_SyndicationPerson? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32363(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVectorView_SyndicationPerson(it) }
    }
    operator fun set(index: UInt, value0: windows.web.syndication.SyndicationPerson?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32364(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.syndication.SyndicationPerson?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32365(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32366(ptr, index))
        Unit
    }
    fun append(value0: windows.web.syndication.SyndicationPerson?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32367(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32368(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32369(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab772cd6u, 0x8ce7u, 0x5db9u, 0x83ac0db9e44a1b0cuL)
    }
}

private fun abiISyndicationFeed_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_SyndicationCategory: CValue<GUID> get() = guidOf(0x72e456e4u, 0xe52u, 0x52cbu, 0xb363f3581327f033uL)

val IID_IVectorView_SyndicationCategory: CValue<GUID> get() = guidOf(0xa1ac007cu, 0x9d94u, 0x552eu, 0x840e139f109a9b88uL)

class IVectorView_SyndicationCategory(ptr: COpaquePointer) : ComVector<windows.web.syndication.SyndicationCategory?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.SyndicationCategory? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32361(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationCategory(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32362(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1ac007cu, 0x9d94u, 0x552eu, 0x840e139f109a9b88uL)
    }
}

class IVector_SyndicationCategory(ptr: COpaquePointer) : ComVector<windows.web.syndication.SyndicationCategory?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.SyndicationCategory? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32359(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationCategory(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32360(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.web.syndication.IVectorView_SyndicationCategory? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32363(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVectorView_SyndicationCategory(it) }
    }
    operator fun set(index: UInt, value0: windows.web.syndication.SyndicationCategory?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32364(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.syndication.SyndicationCategory?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32365(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32366(ptr, index))
        Unit
    }
    fun append(value0: windows.web.syndication.SyndicationCategory?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32367(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32368(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32369(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72e456e4u, 0xe52u, 0x52cbu, 0xb363f3581327f033uL)
    }
}

private fun abiISyndicationFeed_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_SyndicationItem: CValue<GUID> get() = guidOf(0xaa01130bu, 0x4631u, 0x5117u, 0x8c48dc21b0295096uL)

val IID_IVectorView_SyndicationItem: CValue<GUID> get() = guidOf(0x9496279bu, 0x567eu, 0x5652u, 0xb942f6fb70c34173uL)

class IVectorView_SyndicationItem(ptr: COpaquePointer) : ComVector<windows.web.syndication.SyndicationItem?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.SyndicationItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32361(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32362(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9496279bu, 0x567eu, 0x5652u, 0xb942f6fb70c34173uL)
    }
}

class IVector_SyndicationItem(ptr: COpaquePointer) : ComVector<windows.web.syndication.SyndicationItem?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.SyndicationItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32359(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32360(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.web.syndication.IVectorView_SyndicationItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32363(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVectorView_SyndicationItem(it) }
    }
    operator fun set(index: UInt, value0: windows.web.syndication.SyndicationItem?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32364(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.syndication.SyndicationItem?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32365(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32366(ptr, index))
        Unit
    }
    fun append(value0: windows.web.syndication.SyndicationItem?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32367(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32368(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32369(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa01130bu, 0x4631u, 0x5117u, 0x8c48dc21b0295096uL)
    }
}

private fun abiISyndicationFeed_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

val IID_IVector_SyndicationLink: CValue<GUID> get() = guidOf(0xb8fb25a5u, 0x1c3u, 0x5207u, 0x814e892b2b5343f7uL)

val IID_IVectorView_SyndicationLink: CValue<GUID> get() = guidOf(0xeb8b7ff6u, 0xfa64u, 0x576au, 0x8be4a055f7a04a73uL)

class IVectorView_SyndicationLink(ptr: COpaquePointer) : ComVector<windows.web.syndication.SyndicationLink?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.SyndicationLink? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32361(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationLink(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32362(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb8b7ff6u, 0xfa64u, 0x576au, 0x8be4a055f7a04a73uL)
    }
}

class IVector_SyndicationLink(ptr: COpaquePointer) : ComVector<windows.web.syndication.SyndicationLink?>(ptr) {
    override operator fun get(index: UInt): windows.web.syndication.SyndicationLink? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32359(ptr, index, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationLink(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32360(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.web.syndication.IVectorView_SyndicationLink? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32363(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVectorView_SyndicationLink(it) }
    }
    operator fun set(index: UInt, value0: windows.web.syndication.SyndicationLink?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32364(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.syndication.SyndicationLink?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32365(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32366(ptr, index))
        Unit
    }
    fun append(value0: windows.web.syndication.SyndicationLink?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32367(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32368(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32369(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8fb25a5u, 0x1c3u, 0x5207u, 0x814e892b2b5343f7uL)
    }
}

private fun abiISyndicationFeed_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeed_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationFeedFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class SyndicationFeed(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(title: String, subtitle: String, uri: windows.foundation.Uri?) : this(newSyndicationFeed0(title, subtitle, uri))
    constructor() : this(activate("Windows.Web.Syndication.SyndicationFeed"))
    val authors: windows.web.syndication.IVector_SyndicationPerson? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_6(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationPerson(it) }
    }
    val categories: windows.web.syndication.IVector_SyndicationCategory? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_7(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationCategory(it) }
    }
    val contributors: windows.web.syndication.IVector_SyndicationPerson? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_8(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationPerson(it) }
    }
    var generator: windows.web.syndication.SyndicationGenerator?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_9(ptr, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationGenerator(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationFeed_10(ptr, value?.ptr))
        }
    var iconUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_11(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationFeed_12(ptr, value?.ptr))
        }
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationFeed_14(ptr, h0))
        }
    val items: windows.web.syndication.IVector_SyndicationItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_15(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationItem(it) }
    }
    var lastUpdatedTime: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISyndicationFeed_16(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISyndicationFeed_17(ptr, byValue(s0, 8L)))
        }
    val links: windows.web.syndication.IVector_SyndicationLink? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_18(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationLink(it) }
    }
    var imageUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_19(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationFeed_20(ptr, value?.ptr))
        }
    var rights: windows.web.syndication.ISyndicationText?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_21(ptr, out.ptr))
        out.value?.let { windows.web.syndication.ISyndicationText(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)) }
            checkHresult(abiISyndicationFeed_22(ptr, q0))
        }
    var subtitle: windows.web.syndication.ISyndicationText?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_23(ptr, out.ptr))
        out.value?.let { windows.web.syndication.ISyndicationText(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)) }
            checkHresult(abiISyndicationFeed_24(ptr, q0))
        }
    var title: windows.web.syndication.ISyndicationText?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_25(ptr, out.ptr))
        out.value?.let { windows.web.syndication.ISyndicationText(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)) }
            checkHresult(abiISyndicationFeed_26(ptr, q0))
        }
    val firstUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_27(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val lastUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_28(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val nextUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_29(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val previousUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationFeed_30(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val sourceFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISyndicationFeed_31(ptr, out.ptr))
        out.value
    }
    fun load(feed: String): Unit = memScoped {
        val h0 = hstringOf(feed)
        checkHresult(abiISyndicationFeed_32(ptr, h0))
        Unit
    }
    fun loadFromXml(feedDocument: windows.data.xml.dom.XmlDocument?): Unit = memScoped {
        checkHresult(abiISyndicationFeed_33(ptr, feedDocument?.ptr))
        Unit
    }
    var nodeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_6_32349(query(this@SyndicationFeed.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_7_32350(query(this@SyndicationFeed.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeNamespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_8_32351(query(this@SyndicationFeed.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_9_32352(query(this@SyndicationFeed.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_10_32353(query(this@SyndicationFeed.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_11_32354(query(this@SyndicationFeed.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_12_32355(query(this@SyndicationFeed.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_13_32356(query(this@SyndicationFeed.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var baseUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_14_32357(query(this@SyndicationFeed.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationNode_15_32358(query(this@SyndicationFeed.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), value?.ptr))
        }
    val attributeExtensions: windows.web.syndication.IVector_SyndicationAttribute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_16_32370(query(this@SyndicationFeed.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationAttribute(it) }
    }
    val elementExtensions: windows.web.syndication.IVector_ISyndicationNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_17_32371(query(this@SyndicationFeed.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_ISyndicationNode(it) }
    }
    fun getXmlDocument(format: Int): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_18_32372(query(this@SyndicationFeed.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), format, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ffe3cd2u, 0x5b66u, 0x4d62u, 0x84031bc10d910d6buL)
    }
}

private fun newSyndicationFeed0(title: String, subtitle: String, uri: windows.foundation.Uri?): COpaquePointer = memScoped {
    val h0 = hstringOf(title)
    val h1 = hstringOf(subtitle)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationFeedFactory_6(factory("Windows.Web.Syndication.SyndicationFeed", guidOf(0x23472232u, 0x8be9u, 0x48b7u, 0x89346205131d9357uL)), h0, h1, uri?.ptr, out.ptr))
    out.value!!
}

object SyndicationFormat {
    const val Atom10: Int = 0
    const val Rss20: Int = 1
    const val Rss10: Int = 2
    const val Rss092: Int = 3
    const val Rss091: Int = 4
    const val Atom03: Int = 5
}

private fun abiISyndicationGenerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationGenerator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationGenerator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationGenerator_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationGenerator_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationGenerator_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationGeneratorFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SyndicationGenerator(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(text: String) : this(newSyndicationGenerator0(text))
    constructor() : this(activate("Windows.Web.Syndication.SyndicationGenerator"))
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationGenerator_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationGenerator_7(ptr, h0))
        }
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationGenerator_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationGenerator_9(ptr, value?.ptr))
        }
    var version: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationGenerator_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationGenerator_11(ptr, h0))
        }
    var nodeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_6_32349(query(this@SyndicationGenerator.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_7_32350(query(this@SyndicationGenerator.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeNamespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_8_32351(query(this@SyndicationGenerator.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_9_32352(query(this@SyndicationGenerator.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_10_32353(query(this@SyndicationGenerator.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_11_32354(query(this@SyndicationGenerator.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_12_32355(query(this@SyndicationGenerator.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_13_32356(query(this@SyndicationGenerator.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var baseUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_14_32357(query(this@SyndicationGenerator.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationNode_15_32358(query(this@SyndicationGenerator.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), value?.ptr))
        }
    val attributeExtensions: windows.web.syndication.IVector_SyndicationAttribute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_16_32370(query(this@SyndicationGenerator.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationAttribute(it) }
    }
    val elementExtensions: windows.web.syndication.IVector_ISyndicationNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_17_32371(query(this@SyndicationGenerator.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_ISyndicationNode(it) }
    }
    fun getXmlDocument(format: Int): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_18_32372(query(this@SyndicationGenerator.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), format, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9768b379u, 0xfb2bu, 0x4f6du, 0xb41c088a5868825cuL)
    }
}

private fun newSyndicationGenerator0(text: String): COpaquePointer = memScoped {
    val h0 = hstringOf(text)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationGeneratorFactory_6(factory("Windows.Web.Syndication.SyndicationGenerator", guidOf(0xa34083e3u, 0x1e26u, 0x4dbcu, 0xba9d1ab84beff97buL)), h0, out.ptr))
    out.value!!
}

private fun abiISyndicationItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_14(self: COpaquePointer?, a0: Long): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISyndicationItem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISyndicationItem_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItem_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationItemFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class SyndicationItem(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Web.Syndication.SyndicationItem"))
    constructor(title: String, content: windows.web.syndication.SyndicationContent?, uri: windows.foundation.Uri?) : this(newSyndicationItem0(title, content, uri))
    val authors: windows.web.syndication.IVector_SyndicationPerson? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_6(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationPerson(it) }
    }
    val categories: windows.web.syndication.IVector_SyndicationCategory? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_7(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationCategory(it) }
    }
    val contributors: windows.web.syndication.IVector_SyndicationPerson? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_8(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationPerson(it) }
    }
    var content: windows.web.syndication.SyndicationContent?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_9(ptr, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationContent(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationItem_10(ptr, value?.ptr))
        }
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationItem_12(ptr, h0))
        }
    var lastUpdatedTime: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISyndicationItem_13(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISyndicationItem_14(ptr, byValue(s0, 8L)))
        }
    val links: windows.web.syndication.IVector_SyndicationLink? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_15(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationLink(it) }
    }
    var publishedDate: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISyndicationItem_16(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISyndicationItem_17(ptr, byValue(s0, 8L)))
        }
    var rights: windows.web.syndication.ISyndicationText?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_18(ptr, out.ptr))
        out.value?.let { windows.web.syndication.ISyndicationText(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)) }
            checkHresult(abiISyndicationItem_19(ptr, q0))
        }
    var source: windows.web.syndication.SyndicationFeed?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_20(ptr, out.ptr))
        out.value?.let { windows.web.syndication.SyndicationFeed(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationItem_21(ptr, value?.ptr))
        }
    var summary: windows.web.syndication.ISyndicationText?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_22(ptr, out.ptr))
        out.value?.let { windows.web.syndication.ISyndicationText(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)) }
            checkHresult(abiISyndicationItem_23(ptr, q0))
        }
    var title: windows.web.syndication.ISyndicationText?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_24(ptr, out.ptr))
        out.value?.let { windows.web.syndication.ISyndicationText(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)) }
            checkHresult(abiISyndicationItem_25(ptr, q0))
        }
    var commentsUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_26(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationItem_27(ptr, value?.ptr))
        }
    val editUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_28(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val editMediaUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_29(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val eTag: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_30(ptr, out.ptr))
        takeHstring(out.value)
    }
    val itemUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationItem_31(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    fun load(item: String): Unit = memScoped {
        val h0 = hstringOf(item)
        checkHresult(abiISyndicationItem_32(ptr, h0))
        Unit
    }
    fun loadFromXml(itemDocument: windows.data.xml.dom.XmlDocument?): Unit = memScoped {
        checkHresult(abiISyndicationItem_33(ptr, itemDocument?.ptr))
        Unit
    }
    var nodeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_6_32349(query(this@SyndicationItem.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_7_32350(query(this@SyndicationItem.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeNamespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_8_32351(query(this@SyndicationItem.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_9_32352(query(this@SyndicationItem.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_10_32353(query(this@SyndicationItem.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_11_32354(query(this@SyndicationItem.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_12_32355(query(this@SyndicationItem.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_13_32356(query(this@SyndicationItem.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var baseUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_14_32357(query(this@SyndicationItem.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationNode_15_32358(query(this@SyndicationItem.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), value?.ptr))
        }
    val attributeExtensions: windows.web.syndication.IVector_SyndicationAttribute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_16_32370(query(this@SyndicationItem.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationAttribute(it) }
    }
    val elementExtensions: windows.web.syndication.IVector_ISyndicationNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_17_32371(query(this@SyndicationItem.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_ISyndicationNode(it) }
    }
    fun getXmlDocument(format: Int): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_18_32372(query(this@SyndicationItem.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), format, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548db883u, 0xc384u, 0x45c1u, 0x8ae8a378c4ec486cuL)
    }
}

private fun newSyndicationItem0(title: String, content: windows.web.syndication.SyndicationContent?, uri: windows.foundation.Uri?): COpaquePointer = memScoped {
    val h0 = hstringOf(title)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationItemFactory_6(factory("Windows.Web.Syndication.SyndicationItem", guidOf(0x251d434fu, 0x7db8u, 0x487au, 0x85e410d191e66ebbuL)), h0, content?.ptr, uri?.ptr, out.ptr))
    out.value!!
}

private fun abiISyndicationLink_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationLink_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISyndicationLink_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationLink_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationLink_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationLink_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationLink_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationLink_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationLink_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationLink_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationLink_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationLink_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationLinkFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyndicationLinkFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5))

class SyndicationLink(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(uri: windows.foundation.Uri?) : this(newSyndicationLink0(uri))
    constructor(uri: windows.foundation.Uri?, relationship: String, title: String, mediaType: String, length: UInt) : this(newSyndicationLink1(uri, relationship, title, mediaType, length))
    constructor() : this(activate("Windows.Web.Syndication.SyndicationLink"))
    var length: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISyndicationLink_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationLink_7(ptr, value))
        }
    var mediaType: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationLink_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationLink_9(ptr, h0))
        }
    var relationship: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationLink_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationLink_11(ptr, h0))
        }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationLink_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationLink_13(ptr, h0))
        }
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationLink_14(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationLink_15(ptr, value?.ptr))
        }
    var resourceLanguage: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationLink_16(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationLink_17(ptr, h0))
        }
    var nodeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_6_32349(query(this@SyndicationLink.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_7_32350(query(this@SyndicationLink.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeNamespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_8_32351(query(this@SyndicationLink.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_9_32352(query(this@SyndicationLink.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_10_32353(query(this@SyndicationLink.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_11_32354(query(this@SyndicationLink.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_12_32355(query(this@SyndicationLink.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_13_32356(query(this@SyndicationLink.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var baseUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_14_32357(query(this@SyndicationLink.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationNode_15_32358(query(this@SyndicationLink.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), value?.ptr))
        }
    val attributeExtensions: windows.web.syndication.IVector_SyndicationAttribute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_16_32370(query(this@SyndicationLink.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationAttribute(it) }
    }
    val elementExtensions: windows.web.syndication.IVector_ISyndicationNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_17_32371(query(this@SyndicationLink.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_ISyndicationNode(it) }
    }
    fun getXmlDocument(format: Int): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_18_32372(query(this@SyndicationLink.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), format, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27553abdu, 0xa10eu, 0x41b5u, 0x86bd9759086eb0c5uL)
    }
}

private fun newSyndicationLink0(uri: windows.foundation.Uri?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationLinkFactory_6(factory("Windows.Web.Syndication.SyndicationLink", guidOf(0x5ed863d4u, 0x5535u, 0x48acu, 0x98d4c190995080b3uL)), uri?.ptr, out.ptr))
    out.value!!
}

private fun newSyndicationLink1(uri: windows.foundation.Uri?, relationship: String, title: String, mediaType: String, length: UInt): COpaquePointer = memScoped {
    val h1 = hstringOf(relationship)
    val h2 = hstringOf(title)
    val h3 = hstringOf(mediaType)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationLinkFactory_7(factory("Windows.Web.Syndication.SyndicationLink", guidOf(0x5ed863d4u, 0x5535u, 0x48acu, 0x98d4c190995080b3uL)), uri?.ptr, h1, h2, h3, length, out.ptr))
    out.value!!
}

private fun abiISyndicationNodeFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class SyndicationNode(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Web.Syndication.SyndicationNode"))
    constructor(nodeName: String, nodeNamespace: String, nodeValue: String) : this(newSyndicationNode0(nodeName, nodeNamespace, nodeValue))
    var nodeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_6_32349(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_7_32350(ptr, h0))
        }
    var nodeNamespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_8_32351(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_9_32352(ptr, h0))
        }
    var nodeValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_10_32353(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_11_32354(ptr, h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_12_32355(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_13_32356(ptr, h0))
        }
    var baseUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_14_32357(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationNode_15_32358(ptr, value?.ptr))
        }
    val attributeExtensions: windows.web.syndication.IVector_SyndicationAttribute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_16_32370(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationAttribute(it) }
    }
    val elementExtensions: windows.web.syndication.IVector_ISyndicationNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_17_32371(ptr, out.ptr))
        out.value?.let { windows.web.syndication.IVector_ISyndicationNode(it) }
    }
    fun getXmlDocument(format: Int): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_18_32372(ptr, format, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)
    }
}

private fun newSyndicationNode0(nodeName: String, nodeNamespace: String, nodeValue: String): COpaquePointer = memScoped {
    val h0 = hstringOf(nodeName)
    val h1 = hstringOf(nodeNamespace)
    val h2 = hstringOf(nodeValue)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationNodeFactory_6(factory("Windows.Web.Syndication.SyndicationNode", guidOf(0x12902188u, 0x4acbu, 0x49a8u, 0xb777a5eb92e18a79uL)), h0, h1, h2, out.ptr))
    out.value!!
}

private fun abiISyndicationPerson_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationPerson_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationPerson_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationPerson_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationPerson_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationPerson_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyndicationPersonFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyndicationPersonFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class SyndicationPerson(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Web.Syndication.SyndicationPerson"))
    constructor(name: String) : this(newSyndicationPerson0(name))
    constructor(name: String, email: String, uri: windows.foundation.Uri?) : this(newSyndicationPerson1(name, email, uri))
    var email: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationPerson_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationPerson_7(ptr, h0))
        }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationPerson_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationPerson_9(ptr, h0))
        }
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationPerson_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationPerson_11(ptr, value?.ptr))
        }
    var nodeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_6_32349(query(this@SyndicationPerson.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_7_32350(query(this@SyndicationPerson.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeNamespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_8_32351(query(this@SyndicationPerson.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_9_32352(query(this@SyndicationPerson.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_10_32353(query(this@SyndicationPerson.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_11_32354(query(this@SyndicationPerson.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_12_32355(query(this@SyndicationPerson.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_13_32356(query(this@SyndicationPerson.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var baseUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_14_32357(query(this@SyndicationPerson.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationNode_15_32358(query(this@SyndicationPerson.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), value?.ptr))
        }
    val attributeExtensions: windows.web.syndication.IVector_SyndicationAttribute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_16_32370(query(this@SyndicationPerson.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationAttribute(it) }
    }
    val elementExtensions: windows.web.syndication.IVector_ISyndicationNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_17_32371(query(this@SyndicationPerson.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_ISyndicationNode(it) }
    }
    fun getXmlDocument(format: Int): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_18_32372(query(this@SyndicationPerson.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), format, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa1ee5dau, 0xa7c6u, 0x4517u, 0xa0960143faf29327uL)
    }
}

private fun newSyndicationPerson0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationPersonFactory_6(factory("Windows.Web.Syndication.SyndicationPerson", guidOf(0xdcf4886du, 0x229du, 0x4b58u, 0xa49bf3d2f0f5c99fuL)), h0, out.ptr))
    out.value!!
}

private fun newSyndicationPerson1(name: String, email: String, uri: windows.foundation.Uri?): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val h1 = hstringOf(email)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationPersonFactory_7(factory("Windows.Web.Syndication.SyndicationPerson", guidOf(0xdcf4886du, 0x229du, 0x4b58u, 0xa49bf3d2f0f5c99fuL)), h0, h1, uri?.ptr, out.ptr))
    out.value!!
}

private fun abiISyndicationTextFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyndicationTextFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class SyndicationText(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(text: String) : this(newSyndicationText0(text))
    constructor(text: String, type: Int) : this(newSyndicationText1(text, type))
    constructor() : this(activate("Windows.Web.Syndication.SyndicationText"))
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationText_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationText_7(ptr, h0))
        }
    var type: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationText_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationText_9(ptr, h0))
        }
    var xml: windows.data.xml.dom.XmlDocument?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationText_10(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationText_11(ptr, value?.ptr))
        }
    var nodeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_6_32349(query(this@SyndicationText.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_7_32350(query(this@SyndicationText.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeNamespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_8_32351(query(this@SyndicationText.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_9_32352(query(this@SyndicationText.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var nodeValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_10_32353(query(this@SyndicationText.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_11_32354(query(this@SyndicationText.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_12_32355(query(this@SyndicationText.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISyndicationNode_13_32356(query(this@SyndicationText.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), h0))
        }
    var baseUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_14_32357(query(this@SyndicationText.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISyndicationNode_15_32358(query(this@SyndicationText.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), value?.ptr))
        }
    val attributeExtensions: windows.web.syndication.IVector_SyndicationAttribute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_16_32370(query(this@SyndicationText.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_SyndicationAttribute(it) }
    }
    val elementExtensions: windows.web.syndication.IVector_ISyndicationNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_17_32371(query(this@SyndicationText.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), out.ptr))
        out.value?.let { windows.web.syndication.IVector_ISyndicationNode(it) }
    }
    fun getXmlDocument(format: Int): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISyndicationNode_18_32372(query(this@SyndicationText.ptr, guidOf(0x753cef78u, 0x51f8u, 0x45c0u, 0xa9f5f1719dec3fb2uL)), format, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9cc5e80u, 0x313au, 0x4091u, 0xa2a6243e0ee923f9uL)
    }
}

private fun newSyndicationText0(text: String): COpaquePointer = memScoped {
    val h0 = hstringOf(text)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationTextFactory_6(factory("Windows.Web.Syndication.SyndicationText", guidOf(0xee7342f7u, 0x11c6u, 0x4b25u, 0xab62e596bd162946uL)), h0, out.ptr))
    out.value!!
}

private fun newSyndicationText1(text: String, type: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(text)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISyndicationTextFactory_7(factory("Windows.Web.Syndication.SyndicationText", guidOf(0xee7342f7u, 0x11c6u, 0x4b25u, 0xab62e596bd162946uL)), h0, type, out.ptr))
    out.value!!
}

object SyndicationTextType {
    const val Text: Int = 0
    const val Html: Int = 1
    const val Xhtml: Int = 2
}

data class TransferProgress(val bytesSent: UInt, val totalBytesToSend: UInt, val bytesRetrieved: UInt, val totalBytesToRetrieve: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = bytesSent
        fieldAt<UIntVar>(memory, 4L).value = totalBytesToSend
        fieldAt<UIntVar>(memory, 8L).value = bytesRetrieved
        fieldAt<UIntVar>(memory, 12L).value = totalBytesToRetrieve
    }

    companion object {
        fun read(memory: COpaquePointer): TransferProgress = TransferProgress(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value, fieldAt<UIntVar>(memory, 8L).value, fieldAt<UIntVar>(memory, 12L).value)
    }
}

