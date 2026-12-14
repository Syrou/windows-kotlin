@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.web.http.filters

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIHttpBaseProtocolFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHttpBaseProtocolFilter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHttpBaseProtocolFilter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHttpBaseProtocolFilter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ChainValidationResult: CValue<GUID> get() = guidOf(0xd7828cf7u, 0x4301u, 0x58d3u, 0xaab506e5eefcf79fuL)

private fun abiIVector_1_6_32066(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_32067(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ChainValidationResult: CValue<GUID> get() = guidOf(0xcb383486u, 0xc2bcu, 0x5756u, 0x912d6a708a07e5bduL)

private fun abiIVectorView_1_6_32068(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_32069(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ChainValidationResult(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_32068(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32069(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb383486u, 0xc2bcu, 0x5756u, 0x912d6a708a07e5bduL)
    }
}

private fun abiIVector_1_8_32070(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_32071(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_32072(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_12_32073(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_32074(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVector_1_14_32075(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_32076(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_ChainValidationResult(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_32066(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32067(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.web.http.filters.IVectorView_ChainValidationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32070(ptr, out.ptr))
        out.value?.let { windows.web.http.filters.IVectorView_ChainValidationResult(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_32071(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_32072(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32073(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_32074(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32075(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32076(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7828cf7u, 0x4301u, 0x58d3u, 0xaab506e5eefcf79fuL)
    }
}

private fun abiIHttpBaseProtocolFilter_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHttpBaseProtocolFilter_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter_24(self: COpaquePointer?, a0: UByte): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHttpBaseProtocolFilter2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHttpBaseProtocolFilter3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBaseProtocolFilter3_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHttpBaseProtocolFilter4_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHttpBaseProtocolFilter5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_HttpResponseMessage_HttpProgress: CValue<GUID> get() = guidOf(0x5d144364u, 0x77d7u, 0x5ecau, 0x8b09936a69446652uL)

private fun abiIHttpFilter_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClosable_6_32093(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHttpBaseProtocolFilterStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpBaseProtocolFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Web.Http.Filters.HttpBaseProtocolFilter"))
    var allowAutoRedirect: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpBaseProtocolFilter_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHttpBaseProtocolFilter_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var allowUI: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpBaseProtocolFilter_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHttpBaseProtocolFilter_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var automaticDecompression: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpBaseProtocolFilter_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHttpBaseProtocolFilter_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    val cacheControl: windows.web.http.filters.HttpCacheControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpBaseProtocolFilter_12(ptr, out.ptr))
        out.value?.let { windows.web.http.filters.HttpCacheControl(it) }
    }
    val cookieManager: windows.web.http.HttpCookieManager? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpBaseProtocolFilter_13(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpCookieManager(it) }
    }
    var clientCertificate: windows.security.cryptography.certificates.Certificate?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpBaseProtocolFilter_14(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpBaseProtocolFilter_15(ptr, value?.ptr))
        }
    val ignorableServerCertificateErrors: windows.web.http.filters.IVector_ChainValidationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpBaseProtocolFilter_16(ptr, out.ptr))
        out.value?.let { windows.web.http.filters.IVector_ChainValidationResult(it) }
    }
    var maxConnectionsPerServer: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHttpBaseProtocolFilter_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHttpBaseProtocolFilter_18(ptr, value))
        }
    var proxyCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpBaseProtocolFilter_19(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpBaseProtocolFilter_20(ptr, value?.ptr))
        }
    var serverCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpBaseProtocolFilter_21(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpBaseProtocolFilter_22(ptr, value?.ptr))
        }
    var useProxy: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpBaseProtocolFilter_23(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHttpBaseProtocolFilter_24(ptr, (if (value) 1 else 0).toUByte()))
        }
    var maxVersion: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHttpBaseProtocolFilter2_6(query(this@HttpBaseProtocolFilter.ptr, guidOf(0x2ec30013u, 0x9427u, 0x4900u, 0xa017fa7da3b5c9aeuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHttpBaseProtocolFilter2_7(query(this@HttpBaseProtocolFilter.ptr, guidOf(0x2ec30013u, 0x9427u, 0x4900u, 0xa017fa7da3b5c9aeuL)), value))
        }
    var cookieUsageBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHttpBaseProtocolFilter3_6(query(this@HttpBaseProtocolFilter.ptr, guidOf(0xd43f4d4cu, 0xbd42u, 0x43aeu, 0x8717ad2c8f4b2937uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHttpBaseProtocolFilter3_7(query(this@HttpBaseProtocolFilter.ptr, guidOf(0xd43f4d4cu, 0xbd42u, 0x43aeu, 0x8717ad2c8f4b2937uL)), value))
        }
    fun onServerCustomValidationRequested(handler: (windows.web.http.filters.HttpBaseProtocolFilter?, windows.web.http.filters.HttpServerCustomValidationRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@HttpBaseProtocolFilter.ptr, guidOf(0x9fe36ccfu, 0x2983u, 0x4893u, 0x941feb518ca8cef9uL)), 6, 7, delegate2(guidOf(0xed0260c6u, 0x41f2u, 0x5a04u, 0x9a8b2930d7ff8a9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.http.filters.HttpBaseProtocolFilter(it) }
            val p1 = lent(a1) { windows.web.http.filters.HttpServerCustomValidationRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun clearAuthenticationCache(): Unit = memScoped {
        checkHresult(abiIHttpBaseProtocolFilter4_8(query(this@HttpBaseProtocolFilter.ptr, guidOf(0x9fe36ccfu, 0x2983u, 0x4893u, 0x941feb518ca8cef9uL))))
        Unit
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpBaseProtocolFilter5_6(query(this@HttpBaseProtocolFilter.ptr, guidOf(0x416e4993u, 0x31e3u, 0x4816u, 0xbf09e018ee8dc1f5uL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    suspend fun sendRequestAsync(request: windows.web.http.HttpRequestMessage?): windows.web.http.HttpResponseMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpFilter_6(query(this@HttpBaseProtocolFilter.ptr, guidOf(0xa4cb6dd5u, 0x902u, 0x439eu, 0xbfd7e12552b165ceuL)), request?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbeadb572u, 0xf9a3u, 0x5e93u, 0xb6cae311b65933fcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpResponseMessage(it) }
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_32093(query(this@HttpBaseProtocolFilter.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71c89b09u, 0xe131u, 0x4b54u, 0xa53ceb43ff37e9bbuL)
        fun createForUser(user: windows.system.User?): windows.web.http.filters.HttpBaseProtocolFilter? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpBaseProtocolFilterStatics_6(factory("Windows.Web.Http.Filters.HttpBaseProtocolFilter", guidOf(0x6d4dee0cu, 0xe908u, 0x494eu, 0xb5a31263c9b8242auL)), user?.ptr, out.ptr))
            out.value?.let { windows.web.http.filters.HttpBaseProtocolFilter(it) }
        }
    
    }
}

private fun abiIHttpCacheControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCacheControl_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHttpCacheControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCacheControl_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class HttpCacheControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var readBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHttpCacheControl_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHttpCacheControl_7(ptr, value))
        }
    var writeBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHttpCacheControl_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHttpCacheControl_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc77e1cb4u, 0x3ceau, 0x4eb5u, 0xac8504e186e63ab7uL)
    }
}

object HttpCacheReadBehavior {
    const val Default: Int = 0
    const val MostRecent: Int = 1
    const val OnlyFromCache: Int = 2
    const val NoCache: Int = 3
}

object HttpCacheWriteBehavior {
    const val Default: Int = 0
    const val NoCache: Int = 1
}

object HttpCookieUsageBehavior {
    const val Default: Int = 0
    const val NoCookies: Int = 1
}

private fun abiIHttpServerCustomValidationRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpServerCustomValidationRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpServerCustomValidationRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpServerCustomValidationRequestedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Certificate: CValue<GUID> get() = guidOf(0x963f7013u, 0x77c2u, 0x51c5u, 0x8038b5bcef633edbuL)

class IVectorView_Certificate(ptr: COpaquePointer) : ComVector<windows.security.cryptography.certificates.Certificate?>(ptr) {
    override operator fun get(index: UInt): windows.security.cryptography.certificates.Certificate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32068(ptr, index, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32069(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x963f7013u, 0x77c2u, 0x51c5u, 0x8038b5bcef633edbuL)
    }
}

private fun abiIHttpServerCustomValidationRequestedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpServerCustomValidationRequestedEventArgs_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHttpServerCustomValidationRequestedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HttpServerCustomValidationRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val requestMessage: windows.web.http.HttpRequestMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpServerCustomValidationRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpRequestMessage(it) }
    }
    val serverCertificate: windows.security.cryptography.certificates.Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpServerCustomValidationRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    val serverCertificateErrorSeverity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHttpServerCustomValidationRequestedEventArgs_8(ptr, out.ptr))
        out.value
    }
    val serverCertificateErrors: windows.web.http.filters.IVectorView_ChainValidationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpServerCustomValidationRequestedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.web.http.filters.IVectorView_ChainValidationResult(it) }
    }
    val serverIntermediateCertificates: windows.web.http.filters.IVectorView_Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpServerCustomValidationRequestedEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.web.http.filters.IVectorView_Certificate(it) }
    }
    fun reject(): Unit = memScoped {
        checkHresult(abiIHttpServerCustomValidationRequestedEventArgs_11(ptr))
        Unit
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpServerCustomValidationRequestedEventArgs_12(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3165fe32u, 0xe7ddu, 0x48b7u, 0xa361939c750e63ccuL)
    }
}

class IHttpFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun sendRequestAsync(request: windows.web.http.HttpRequestMessage?): windows.web.http.HttpResponseMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpFilter_6(ptr, request?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbeadb572u, 0xf9a3u, 0x5e93u, 0xb6cae311b65933fcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpResponseMessage(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4cb6dd5u, 0x902u, 0x439eu, 0xbfd7e12552b165ceuL)
    }
}

