@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.authentication.web.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIWebAccountProviderBaseReportOperation_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebAccountProviderBaseReportOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebAccountProviderBaseReportOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun reportCompleted(): Unit = memScoped {
        checkHresult(abiIWebAccountProviderBaseReportOperation_6(ptr))
        Unit
    }
    fun reportError(value0: windows.security.authentication.web.core.WebProviderError?): Unit = memScoped {
        checkHresult(abiIWebAccountProviderBaseReportOperation_7(ptr, value0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbba4acbbu, 0x993bu, 0x4d57u, 0xbbe41421e3668b4cuL)
    }
}

private fun abiIWebAccountProviderOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebAccountProviderOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAccountProviderOperation_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d5d2426u, 0x10b1u, 0x419au, 0xa44ef9c5161574e6uL)
    }
}

private fun abiIWebAccountProviderSilentReportOperation_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebAccountProviderSilentReportOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebAccountProviderSilentReportOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun reportUserInteractionRequired(): Unit = memScoped {
        checkHresult(abiIWebAccountProviderSilentReportOperation_6(ptr))
        Unit
    }
    fun reportUserInteractionRequired(value0: windows.security.authentication.web.core.WebProviderError?): Unit = memScoped {
        checkHresult(abiIWebAccountProviderSilentReportOperation_7(ptr, value0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0b545f8u, 0x3b0fu, 0x44dau, 0x924c7b18baaa62a9uL)
    }
}

private fun abiIWebAccountProviderTokenObjects_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebAccountProviderTokenObjects(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: windows.security.authentication.web.provider.IWebAccountProviderOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderTokenObjects_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.IWebAccountProviderOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x408f284bu, 0x1328u, 0x42dbu, 0x89a40bce7a717d8euL)
    }
}

private fun abiIWebAccountProviderTokenObjects2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebAccountProviderTokenObjects2(ptr: COpaquePointer) : Inspectable(ptr) {
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderTokenObjects2_6(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1020b893u, 0x5ca5u, 0x4fffu, 0x95fbb820273fc395uL)
    }
}

private fun abiIWebAccountProviderTokenOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_WebProviderTokenResponse: CValue<GUID> get() = guidOf(0x4e7ad5cfu, 0x390fu, 0x5ecdu, 0xb7143c654b84cbbauL)

private fun abiIVector_1_6_17189(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_17190(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WebProviderTokenResponse: CValue<GUID> get() = guidOf(0x1ae644b7u, 0x9839u, 0x585bu, 0x8792ecd5050b88bbuL)

private fun abiIVectorView_1_6_17191(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_17192(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_WebProviderTokenResponse(ptr: COpaquePointer) : ComVector<windows.security.authentication.web.provider.WebProviderTokenResponse?>(ptr) {
    override operator fun get(index: UInt): windows.security.authentication.web.provider.WebProviderTokenResponse? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17191(ptr, index, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.WebProviderTokenResponse(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17192(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ae644b7u, 0x9839u, 0x585bu, 0x8792ecd5050b88bbuL)
    }
}

private fun abiIVector_1_8_17193(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_17194(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_17195(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_17196(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_17197(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_17198(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_17199(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_WebProviderTokenResponse(ptr: COpaquePointer) : ComVector<windows.security.authentication.web.provider.WebProviderTokenResponse?>(ptr) {
    override operator fun get(index: UInt): windows.security.authentication.web.provider.WebProviderTokenResponse? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_17189(ptr, index, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.WebProviderTokenResponse(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_17190(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.security.authentication.web.provider.IVectorView_WebProviderTokenResponse? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_17193(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.IVectorView_WebProviderTokenResponse(it) }
    }
    operator fun set(index: UInt, value0: windows.security.authentication.web.provider.WebProviderTokenResponse?): Unit = memScoped {
        checkHresult(abiIVector_1_10_17194(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.security.authentication.web.provider.WebProviderTokenResponse?): Unit = memScoped {
        checkHresult(abiIVector_1_11_17195(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_17196(ptr, index))
        Unit
    }
    fun append(value0: windows.security.authentication.web.provider.WebProviderTokenResponse?): Unit = memScoped {
        checkHresult(abiIVector_1_13_17197(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_17198(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_17199(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e7ad5cfu, 0x390fu, 0x5ecdu, 0xb7143c654b84cbbauL)
    }
}

private fun abiIWebAccountProviderTokenOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProviderTokenOperation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProviderTokenOperation_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class IWebAccountProviderTokenOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val providerRequest: windows.security.authentication.web.provider.WebProviderTokenRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderTokenOperation_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.WebProviderTokenRequest(it) }
    }
    val providerResponses: windows.security.authentication.web.provider.IVector_WebProviderTokenResponse? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderTokenOperation_7(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.IVector_WebProviderTokenResponse(it) }
    }
    var cacheExpirationTime: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWebAccountProviderTokenOperation_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIWebAccountProviderTokenOperation_8(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95c613beu, 0x2034u, 0x4c38u, 0x9434d26c14b2b4b2uL)
    }
}

private fun abiIWebAccountProviderUIReportOperation_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IWebAccountProviderUIReportOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun reportUserCanceled(): Unit = memScoped {
        checkHresult(abiIWebAccountProviderUIReportOperation_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28ff92d3u, 0x8f80u, 0x42fbu, 0x944fb2107bbd42e6uL)
    }
}

private fun abiIWebAccountClientView_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountClientView_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountClientView_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountClientViewFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWebAccountClientViewFactory_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

class WebAccountClientView(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(viewType: Int, applicationCallbackUri: windows.foundation.Uri?) : this(newWebAccountClientView0(viewType, applicationCallbackUri))
    constructor(viewType: Int, applicationCallbackUri: windows.foundation.Uri?, accountPairwiseId: String) : this(newWebAccountClientView1(viewType, applicationCallbackUri, accountPairwiseId))
    val applicationCallbackUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountClientView_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAccountClientView_7(ptr, out.ptr))
        out.value
    }
    val accountPairwiseId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountClientView_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7bd66bau, 0xbc7u, 0x4c66u, 0xbfd465d3082cbca8uL)
    }
}

private fun newWebAccountClientView0(viewType: Int, applicationCallbackUri: windows.foundation.Uri?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebAccountClientViewFactory_6(factory("Windows.Security.Authentication.Web.Provider.WebAccountClientView", guidOf(0x616d16a4u, 0xde22u, 0x4855u, 0xa32606cebf2a3f23uL)), viewType, applicationCallbackUri?.ptr, out.ptr))
    out.value!!
}

private fun newWebAccountClientView1(viewType: Int, applicationCallbackUri: windows.foundation.Uri?, accountPairwiseId: String): COpaquePointer = memScoped {
    val h2 = hstringOf(accountPairwiseId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebAccountClientViewFactory_7(factory("Windows.Security.Authentication.Web.Provider.WebAccountClientView", guidOf(0x616d16a4u, 0xde22u, 0x4855u, 0xa32606cebf2a3f23uL)), viewType, applicationCallbackUri?.ptr, h2, out.ptr))
    out.value!!
}

object WebAccountClientViewType {
    const val IdOnly: Int = 0
    const val IdAndProperties: Int = 1
}

private fun abiIWebAccountManagerStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountManagerStatics4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_17211(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_17212(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_17213(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_17211(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_17212(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_17213(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

val IID_IAsyncOperation_WebAccount: CValue<GUID> get() = guidOf(0xacd76b54u, 0x297fu, 0x5a18u, 0x914320a309e2dfd3uL)

private fun abiIWebAccountMapManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4), address(a5))

private fun abiIWebAccountMapManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebAccountMapManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebAccountMapManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebAccountManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebAccountManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWebAccountManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWebAccountManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_WebAccount: CValue<GUID> get() = guidOf(0x66b59040u, 0x7c93u, 0x5f96u, 0xb52f2c098d1557d0uL)

private fun abiIWebAccountManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_WebAccount(ptr: COpaquePointer) : ComVector<windows.security.credentials.WebAccount?>(ptr) {
    override operator fun get(index: UInt): windows.security.credentials.WebAccount? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17191(ptr, index, out.ptr))
        out.value?.let { windows.security.credentials.WebAccount(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17192(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0798d3du, 0x2b4au, 0x589au, 0xab1202dccc158afcuL)
    }
}

val IID_IVectorView_HttpCookie: CValue<GUID> get() = guidOf(0x64c4f6u, 0x3fcau, 0x5823u, 0x9d9286c40b28adbcuL)

class IVectorView_HttpCookie(ptr: COpaquePointer) : ComVector<windows.web.http.HttpCookie?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.HttpCookie? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17191(ptr, index, out.ptr))
        out.value?.let { windows.web.http.HttpCookie(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17192(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64c4f6u, 0x3fcau, 0x5823u, 0x9d9286c40b28adbcuL)
    }
}

private fun abiIWebAccountManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebAccountManagerStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebAccountManagerStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_IVectorView_WebAccountClientView: CValue<GUID> get() = guidOf(0x116827c1u, 0x187eu, 0x5095u, 0xa14bdf4111c638c2uL)

private fun abiIWebAccountManagerStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVectorView_WebAccountClientView(ptr: COpaquePointer) : ComVector<windows.security.authentication.web.provider.WebAccountClientView?>(ptr) {
    override operator fun get(index: UInt): windows.security.authentication.web.provider.WebAccountClientView? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17191(ptr, index, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.WebAccountClientView(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17192(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3dfd5effu, 0x8fa4u, 0x5e9du, 0x8d1c0f18d542be35uL)
    }
}

private fun abiIWebAccountManagerStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebAccountManagerStatics_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebAccountManagerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebAccountManagerStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIWebAccountManagerStatics3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, address(a5))

private fun abiIWebAccountManagerStatics3_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, address(a5), address(a6))

private fun abiIWebAccountScopeManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiIWebAccountScopeManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIWebAccountScopeManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WebAccountManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun invalidateAppCacheForAllAccountsAsync(): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics4_6(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0x59ebc2d2u, 0xf7dbu, 0x412fu, 0xbc3ff2fea04430b4uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun invalidateAppCacheForAccountAsync(webAccount: windows.security.credentials.WebAccount?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics4_7(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0x59ebc2d2u, 0xf7dbu, 0x412fu, 0xbc3ff2fea04430b4uL)), webAccount?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun addWebAccountAsync(webAccountId: String, webAccountUserName: String, props: Inspectable?, scope: Int, perUserWebAccountId: String): windows.security.credentials.WebAccount? {
            val operation = memScoped {
                val h0 = hstringOf(webAccountId)
                val h1 = hstringOf(webAccountUserName)
                val q2 = props?.let { query(it.ptr, guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)) }
                val h4 = hstringOf(perUserWebAccountId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountMapManagerStatics_6(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xe8fa446fu, 0x3a1bu, 0x48a4u, 0x8e901e59ca6f54dbuL)), h0, h1, q2, scope, h4, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4bd6f1e5u, 0xca89u, 0x5240u, 0x8f3d7f1b54ae90a7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.WebAccount(it) }
                }
            }
        }
    
        suspend fun setPerAppToPerUserAccountAsync(perAppAccount: windows.security.credentials.WebAccount?, perUserWebAccountId: String): Unit {
            val operation = memScoped {
                val h1 = hstringOf(perUserWebAccountId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountMapManagerStatics_7(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xe8fa446fu, 0x3a1bu, 0x48a4u, 0x8e901e59ca6f54dbuL)), perAppAccount?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun getPerUserFromPerAppAccountAsync(perAppAccount: windows.security.credentials.WebAccount?): windows.security.credentials.WebAccount? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountMapManagerStatics_8(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xe8fa446fu, 0x3a1bu, 0x48a4u, 0x8e901e59ca6f54dbuL)), perAppAccount?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4bd6f1e5u, 0xca89u, 0x5240u, 0x8f3d7f1b54ae90a7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.WebAccount(it) }
                }
            }
        }
    
        suspend fun clearPerUserFromPerAppAccountAsync(perAppAccount: windows.security.credentials.WebAccount?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountMapManagerStatics_9(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xe8fa446fu, 0x3a1bu, 0x48a4u, 0x8e901e59ca6f54dbuL)), perAppAccount?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun pullCookiesAsync(uriString: String, callerPFN: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(uriString)
                val h1 = hstringOf(callerPFN)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics2_6(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0x68a7a829u, 0x2d5fu, 0x4653u, 0x8bb0bd2fa6bd2d87uL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun updateWebAccountPropertiesAsync(webAccount: windows.security.credentials.WebAccount?, webAccountUserName: String, additionalProperties: Inspectable?): Unit {
            val operation = memScoped {
                val h1 = hstringOf(webAccountUserName)
                val q2 = additionalProperties?.let { query(it.ptr, guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics_6(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xb2e8e1a6u, 0xd49au, 0x4032u, 0x84bf1a2847747bf1uL)), webAccount?.ptr, h1, q2, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun addWebAccountAsync(webAccountId: String, webAccountUserName: String, props: Inspectable?): windows.security.credentials.WebAccount? {
            val operation = memScoped {
                val h0 = hstringOf(webAccountId)
                val h1 = hstringOf(webAccountUserName)
                val q2 = props?.let { query(it.ptr, guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics_7(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xb2e8e1a6u, 0xd49au, 0x4032u, 0x84bf1a2847747bf1uL)), h0, h1, q2, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4bd6f1e5u, 0xca89u, 0x5240u, 0x8f3d7f1b54ae90a7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.WebAccount(it) }
                }
            }
        }
    
        suspend fun deleteWebAccountAsync(webAccount: windows.security.credentials.WebAccount?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics_8(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xb2e8e1a6u, 0xd49au, 0x4032u, 0x84bf1a2847747bf1uL)), webAccount?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun findAllProviderWebAccountsAsync(): windows.security.authentication.web.provider.IVectorView_WebAccount? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics_9(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xb2e8e1a6u, 0xd49au, 0x4032u, 0x84bf1a2847747bf1uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc2090d8cu, 0x37d8u, 0x5c47u, 0x95810f17b91a0cd3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.provider.IVectorView_WebAccount(it) }
                }
            }
        }
    
        suspend fun pushCookiesAsync(uri: windows.foundation.Uri?, cookies: Inspectable?): Unit {
            val operation = memScoped {
                val q1 = cookies?.let { query(it.ptr, guidOf(0x64c4f6u, 0x3fcau, 0x5823u, 0x9d9286c40b28adbcuL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics_10(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xb2e8e1a6u, 0xd49au, 0x4032u, 0x84bf1a2847747bf1uL)), uri?.ptr, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun setViewAsync(webAccount: windows.security.credentials.WebAccount?, view: windows.security.authentication.web.provider.WebAccountClientView?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics_11(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xb2e8e1a6u, 0xd49au, 0x4032u, 0x84bf1a2847747bf1uL)), webAccount?.ptr, view?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun clearViewAsync(webAccount: windows.security.credentials.WebAccount?, applicationCallbackUri: windows.foundation.Uri?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics_12(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xb2e8e1a6u, 0xd49au, 0x4032u, 0x84bf1a2847747bf1uL)), webAccount?.ptr, applicationCallbackUri?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun getViewsAsync(webAccount: windows.security.credentials.WebAccount?): windows.security.authentication.web.provider.IVectorView_WebAccountClientView? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics_13(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xb2e8e1a6u, 0xd49au, 0x4032u, 0x84bf1a2847747bf1uL)), webAccount?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3fa6536fu, 0x7e7au, 0x5bc9u, 0xb20fd866cacaf81cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.provider.IVectorView_WebAccountClientView(it) }
                }
            }
        }
    
        suspend fun setWebAccountPictureAsync(webAccount: windows.security.credentials.WebAccount?, webAccountPicture: Inspectable?): Unit {
            val operation = memScoped {
                val q1 = webAccountPicture?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics_14(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xb2e8e1a6u, 0xd49au, 0x4032u, 0x84bf1a2847747bf1uL)), webAccount?.ptr, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun clearWebAccountPictureAsync(webAccount: windows.security.credentials.WebAccount?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics_15(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xb2e8e1a6u, 0xd49au, 0x4032u, 0x84bf1a2847747bf1uL)), webAccount?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun findAllProviderWebAccountsForUserAsync(user: windows.system.User?): windows.security.authentication.web.provider.IVectorView_WebAccount? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics3_6(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xdd4523a6u, 0x8a4fu, 0x4aa2u, 0xb15e03f550af1359uL)), user?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc2090d8cu, 0x37d8u, 0x5c47u, 0x95810f17b91a0cd3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.provider.IVectorView_WebAccount(it) }
                }
            }
        }
    
        suspend fun addWebAccountForUserAsync(user: windows.system.User?, webAccountId: String, webAccountUserName: String, props: Inspectable?): windows.security.credentials.WebAccount? {
            val operation = memScoped {
                val h1 = hstringOf(webAccountId)
                val h2 = hstringOf(webAccountUserName)
                val q3 = props?.let { query(it.ptr, guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics3_7(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xdd4523a6u, 0x8a4fu, 0x4aa2u, 0xb15e03f550af1359uL)), user?.ptr, h1, h2, q3, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4bd6f1e5u, 0xca89u, 0x5240u, 0x8f3d7f1b54ae90a7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.WebAccount(it) }
                }
            }
        }
    
        suspend fun addWebAccountForUserAsync(user: windows.system.User?, webAccountId: String, webAccountUserName: String, props: Inspectable?, scope: Int): windows.security.credentials.WebAccount? {
            val operation = memScoped {
                val h1 = hstringOf(webAccountId)
                val h2 = hstringOf(webAccountUserName)
                val q3 = props?.let { query(it.ptr, guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics3_8(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xdd4523a6u, 0x8a4fu, 0x4aa2u, 0xb15e03f550af1359uL)), user?.ptr, h1, h2, q3, scope, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4bd6f1e5u, 0xca89u, 0x5240u, 0x8f3d7f1b54ae90a7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.WebAccount(it) }
                }
            }
        }
    
        suspend fun addWebAccountForUserAsync(user: windows.system.User?, webAccountId: String, webAccountUserName: String, props: Inspectable?, scope: Int, perUserWebAccountId: String): windows.security.credentials.WebAccount? {
            val operation = memScoped {
                val h1 = hstringOf(webAccountId)
                val h2 = hstringOf(webAccountUserName)
                val q3 = props?.let { query(it.ptr, guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)) }
                val h5 = hstringOf(perUserWebAccountId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountManagerStatics3_9(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0xdd4523a6u, 0x8a4fu, 0x4aa2u, 0xb15e03f550af1359uL)), user?.ptr, h1, h2, q3, scope, h5, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4bd6f1e5u, 0xca89u, 0x5240u, 0x8f3d7f1b54ae90a7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.WebAccount(it) }
                }
            }
        }
    
        suspend fun addWebAccountAsync(webAccountId: String, webAccountUserName: String, props: Inspectable?, scope: Int): windows.security.credentials.WebAccount? {
            val operation = memScoped {
                val h0 = hstringOf(webAccountId)
                val h1 = hstringOf(webAccountUserName)
                val q2 = props?.let { query(it.ptr, guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountScopeManagerStatics_6(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0x5c6ce37cu, 0x12b2u, 0x423au, 0xbf3d85b8d7e53656uL)), h0, h1, q2, scope, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4bd6f1e5u, 0xca89u, 0x5240u, 0x8f3d7f1b54ae90a7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.WebAccount(it) }
                }
            }
        }
    
        suspend fun setScopeAsync(webAccount: windows.security.credentials.WebAccount?, scope: Int): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAccountScopeManagerStatics_7(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0x5c6ce37cu, 0x12b2u, 0x423au, 0xbf3d85b8d7e53656uL)), webAccount?.ptr, scope, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        fun getScope(webAccount: windows.security.credentials.WebAccount?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIWebAccountScopeManagerStatics_8(factory("Windows.Security.Authentication.Web.Provider.WebAccountManager", guidOf(0x5c6ce37cu, 0x12b2u, 0x423au, 0xbf3d85b8d7e53656uL)), webAccount?.ptr, out.ptr))
            out.value
        }
    
    }
}

private fun abiIWebAccountProviderAddAccountOperation_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class WebAccountProviderAddAccountOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun reportCompleted(): Unit = memScoped {
        checkHresult(abiIWebAccountProviderAddAccountOperation_6(ptr))
        Unit
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAccountProviderOperation_6(query(this@WebAccountProviderAddAccountOperation.ptr, guidOf(0x6d5d2426u, 0x10b1u, 0x419au, 0xa44ef9c5161574e6uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73ebdccfu, 0x4378u, 0x4c79u, 0x9335a5d7ab81594euL)
    }
}

private fun abiIWebAccountProviderDeleteAccountOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebAccountProviderDeleteAccountOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val webAccount: windows.security.credentials.WebAccount? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderDeleteAccountOperation_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccount(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAccountProviderOperation_6(query(this@WebAccountProviderDeleteAccountOperation.ptr, guidOf(0x6d5d2426u, 0x10b1u, 0x419au, 0xa44ef9c5161574e6uL)), out.ptr))
        out.value
    }
    fun reportCompleted(): Unit = memScoped {
        checkHresult(abiIWebAccountProviderBaseReportOperation_6(query(this@WebAccountProviderDeleteAccountOperation.ptr, guidOf(0xbba4acbbu, 0x993bu, 0x4d57u, 0xbbe41421e3668b4cuL))))
        Unit
    }
    fun reportError(value0: windows.security.authentication.web.core.WebProviderError?): Unit = memScoped {
        checkHresult(abiIWebAccountProviderBaseReportOperation_7(query(this@WebAccountProviderDeleteAccountOperation.ptr, guidOf(0xbba4acbbu, 0x993bu, 0x4d57u, 0xbbe41421e3668b4cuL)), value0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xabb48b8u, 0x9e01u, 0x49c9u, 0xa3557d48caf7d6cauL)
    }
}

class WebAccountProviderGetTokenSilentOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val providerRequest: windows.security.authentication.web.provider.WebProviderTokenRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderTokenOperation_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.WebProviderTokenRequest(it) }
    }
    val providerResponses: windows.security.authentication.web.provider.IVector_WebProviderTokenResponse? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderTokenOperation_7(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.IVector_WebProviderTokenResponse(it) }
    }
    var cacheExpirationTime: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWebAccountProviderTokenOperation_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIWebAccountProviderTokenOperation_8(ptr, byValue(s0, 8L)))
        }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAccountProviderOperation_6(query(this@WebAccountProviderGetTokenSilentOperation.ptr, guidOf(0x6d5d2426u, 0x10b1u, 0x419au, 0xa44ef9c5161574e6uL)), out.ptr))
        out.value
    }
    fun reportUserInteractionRequired(): Unit = memScoped {
        checkHresult(abiIWebAccountProviderSilentReportOperation_6(query(this@WebAccountProviderGetTokenSilentOperation.ptr, guidOf(0xe0b545f8u, 0x3b0fu, 0x44dau, 0x924c7b18baaa62a9uL))))
        Unit
    }
    fun reportUserInteractionRequired(value0: windows.security.authentication.web.core.WebProviderError?): Unit = memScoped {
        checkHresult(abiIWebAccountProviderSilentReportOperation_7(query(this@WebAccountProviderGetTokenSilentOperation.ptr, guidOf(0xe0b545f8u, 0x3b0fu, 0x44dau, 0x924c7b18baaa62a9uL)), value0?.ptr))
        Unit
    }
    fun reportCompleted(): Unit = memScoped {
        checkHresult(abiIWebAccountProviderBaseReportOperation_6(query(this@WebAccountProviderGetTokenSilentOperation.ptr, guidOf(0xbba4acbbu, 0x993bu, 0x4d57u, 0xbbe41421e3668b4cuL))))
        Unit
    }
    fun reportError(value0: windows.security.authentication.web.core.WebProviderError?): Unit = memScoped {
        checkHresult(abiIWebAccountProviderBaseReportOperation_7(query(this@WebAccountProviderGetTokenSilentOperation.ptr, guidOf(0xbba4acbbu, 0x993bu, 0x4d57u, 0xbbe41421e3668b4cuL)), value0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95c613beu, 0x2034u, 0x4c38u, 0x9434d26c14b2b4b2uL)
    }
}

private fun abiIWebAccountProviderManageAccountOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProviderManageAccountOperation_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class WebAccountProviderManageAccountOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val webAccount: windows.security.credentials.WebAccount? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderManageAccountOperation_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccount(it) }
    }
    fun reportCompleted(): Unit = memScoped {
        checkHresult(abiIWebAccountProviderManageAccountOperation_7(ptr))
        Unit
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAccountProviderOperation_6(query(this@WebAccountProviderManageAccountOperation.ptr, guidOf(0x6d5d2426u, 0x10b1u, 0x419au, 0xa44ef9c5161574e6uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed20dc5cu, 0xd21bu, 0x463eu, 0xa9b7c1fd0edae978uL)
    }
}

object WebAccountProviderOperationKind {
    const val RequestToken: Int = 0
    const val GetTokenSilently: Int = 1
    const val AddAccount: Int = 2
    const val ManageAccount: Int = 3
    const val DeleteAccount: Int = 4
    const val RetrieveCookies: Int = 5
    const val SignOutAccount: Int = 6
}

class WebAccountProviderRequestTokenOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val providerRequest: windows.security.authentication.web.provider.WebProviderTokenRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderTokenOperation_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.WebProviderTokenRequest(it) }
    }
    val providerResponses: windows.security.authentication.web.provider.IVector_WebProviderTokenResponse? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderTokenOperation_7(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.IVector_WebProviderTokenResponse(it) }
    }
    var cacheExpirationTime: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWebAccountProviderTokenOperation_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIWebAccountProviderTokenOperation_8(ptr, byValue(s0, 8L)))
        }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAccountProviderOperation_6(query(this@WebAccountProviderRequestTokenOperation.ptr, guidOf(0x6d5d2426u, 0x10b1u, 0x419au, 0xa44ef9c5161574e6uL)), out.ptr))
        out.value
    }
    fun reportUserCanceled(): Unit = memScoped {
        checkHresult(abiIWebAccountProviderUIReportOperation_6(query(this@WebAccountProviderRequestTokenOperation.ptr, guidOf(0x28ff92d3u, 0x8f80u, 0x42fbu, 0x944fb2107bbd42e6uL))))
        Unit
    }
    fun reportCompleted(): Unit = memScoped {
        checkHresult(abiIWebAccountProviderBaseReportOperation_6(query(this@WebAccountProviderRequestTokenOperation.ptr, guidOf(0xbba4acbbu, 0x993bu, 0x4d57u, 0xbbe41421e3668b4cuL))))
        Unit
    }
    fun reportError(value0: windows.security.authentication.web.core.WebProviderError?): Unit = memScoped {
        checkHresult(abiIWebAccountProviderBaseReportOperation_7(query(this@WebAccountProviderRequestTokenOperation.ptr, guidOf(0xbba4acbbu, 0x993bu, 0x4d57u, 0xbbe41421e3668b4cuL)), value0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95c613beu, 0x2034u, 0x4c38u, 0x9434d26c14b2b4b2uL)
    }
}

private fun abiIWebAccountProviderRetrieveCookiesOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_HttpCookie: CValue<GUID> get() = guidOf(0x98a6c2feu, 0x469bu, 0x5bddu, 0xa16d7002c3a0853duL)

class IVector_HttpCookie(ptr: COpaquePointer) : ComVector<windows.web.http.HttpCookie?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.HttpCookie? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_17189(ptr, index, out.ptr))
        out.value?.let { windows.web.http.HttpCookie(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_17190(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.security.authentication.web.provider.IVectorView_HttpCookie? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_17193(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.IVectorView_HttpCookie(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.HttpCookie?): Unit = memScoped {
        checkHresult(abiIVector_1_10_17194(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.HttpCookie?): Unit = memScoped {
        checkHresult(abiIVector_1_11_17195(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_17196(ptr, index))
        Unit
    }
    fun append(value0: windows.web.http.HttpCookie?): Unit = memScoped {
        checkHresult(abiIVector_1_13_17197(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_17198(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_17199(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98a6c2feu, 0x469bu, 0x5bddu, 0xa16d7002c3a0853duL)
    }
}

private fun abiIWebAccountProviderRetrieveCookiesOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProviderRetrieveCookiesOperation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProviderRetrieveCookiesOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProviderRetrieveCookiesOperation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebAccountProviderRetrieveCookiesOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val context: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderRetrieveCookiesOperation_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val cookies: windows.security.authentication.web.provider.IVector_HttpCookie? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderRetrieveCookiesOperation_7(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.IVector_HttpCookie(it) }
    }
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderRetrieveCookiesOperation_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWebAccountProviderRetrieveCookiesOperation_8(ptr, value?.ptr))
        }
    val applicationCallbackUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderRetrieveCookiesOperation_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAccountProviderOperation_6(query(this@WebAccountProviderRetrieveCookiesOperation.ptr, guidOf(0x6d5d2426u, 0x10b1u, 0x419au, 0xa44ef9c5161574e6uL)), out.ptr))
        out.value
    }
    fun reportCompleted(): Unit = memScoped {
        checkHresult(abiIWebAccountProviderBaseReportOperation_6(query(this@WebAccountProviderRetrieveCookiesOperation.ptr, guidOf(0xbba4acbbu, 0x993bu, 0x4d57u, 0xbbe41421e3668b4cuL))))
        Unit
    }
    fun reportError(value0: windows.security.authentication.web.core.WebProviderError?): Unit = memScoped {
        checkHresult(abiIWebAccountProviderBaseReportOperation_7(query(this@WebAccountProviderRetrieveCookiesOperation.ptr, guidOf(0xbba4acbbu, 0x993bu, 0x4d57u, 0xbbe41421e3668b4cuL)), value0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a040441u, 0xfa3u, 0x4ab1u, 0xa01c20b110358594uL)
    }
}

private fun abiIWebAccountProviderSignOutAccountOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProviderSignOutAccountOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProviderSignOutAccountOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebAccountProviderSignOutAccountOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val webAccount: windows.security.credentials.WebAccount? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderSignOutAccountOperation_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccount(it) }
    }
    val applicationCallbackUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderSignOutAccountOperation_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val clientId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderSignOutAccountOperation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAccountProviderOperation_6(query(this@WebAccountProviderSignOutAccountOperation.ptr, guidOf(0x6d5d2426u, 0x10b1u, 0x419au, 0xa44ef9c5161574e6uL)), out.ptr))
        out.value
    }
    fun reportCompleted(): Unit = memScoped {
        checkHresult(abiIWebAccountProviderBaseReportOperation_6(query(this@WebAccountProviderSignOutAccountOperation.ptr, guidOf(0xbba4acbbu, 0x993bu, 0x4d57u, 0xbbe41421e3668b4cuL))))
        Unit
    }
    fun reportError(value0: windows.security.authentication.web.core.WebProviderError?): Unit = memScoped {
        checkHresult(abiIWebAccountProviderBaseReportOperation_7(query(this@WebAccountProviderSignOutAccountOperation.ptr, guidOf(0xbba4acbbu, 0x993bu, 0x4d57u, 0xbbe41421e3668b4cuL)), value0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb890e21du, 0xc55u, 0x47bcu, 0x8c7204a6fc7cac07uL)
    }
}

class WebAccountProviderTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: windows.security.authentication.web.provider.IWebAccountProviderOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderTokenObjects_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.IWebAccountProviderOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderTokenObjects2_6(query(this@WebAccountProviderTriggerDetails.ptr, guidOf(0x1020b893u, 0x5ca5u, 0x4fffu, 0x95fbb820273fc395uL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x408f284bu, 0x1328u, 0x42dbu, 0x89a40bce7a717d8euL)
    }
}

object WebAccountScope {
    const val PerUser: Int = 0
    const val PerApplication: Int = 1
}

object WebAccountSelectionOptions {
    const val Default: Int = 0
    const val New: Int = 1
}

private fun abiIWebProviderTokenRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WebAccount: CValue<GUID> get() = guidOf(0xe0798d3du, 0x2b4au, 0x589au, 0xab1202dccc158afcuL)

private fun abiIWebProviderTokenRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProviderTokenRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProviderTokenRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_CryptographicKey: CValue<GUID> get() = guidOf(0x81ca789bu, 0x98dfu, 0x5c6au, 0x9531966238e3e7aeuL)

private fun abiIWebProviderTokenRequest_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

val IID_IAsyncOperation_IBuffer: CValue<GUID> get() = guidOf(0x3bee8834u, 0xb9a7u, 0x5a80u, 0xa7465ef097227878uL)

private fun abiIWebProviderTokenRequest2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWebProviderTokenRequest3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProviderTokenRequest3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIWebProviderTokenRequest3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WebProviderTokenRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val clientRequest: windows.security.authentication.web.core.WebTokenRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebProviderTokenRequest_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.WebTokenRequest(it) }
    }
    val webAccounts: windows.security.authentication.web.provider.IVectorView_WebAccount? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebProviderTokenRequest_7(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.IVectorView_WebAccount(it) }
    }
    val webAccountSelectionOptions: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWebProviderTokenRequest_8(ptr, out.ptr))
        out.value
    }
    val applicationCallbackUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebProviderTokenRequest_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    suspend fun getApplicationTokenBindingKeyAsync(keyType: Int, target: windows.foundation.Uri?): windows.security.cryptography.core.CryptographicKey? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebProviderTokenRequest_10(ptr, keyType, target?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4ca4378u, 0xf594u, 0x5de6u, 0xa555304f62cb4fafuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.cryptography.core.CryptographicKey(it) }
            }
        }
    }
    suspend fun getApplicationTokenBindingKeyIdAsync(keyType: Int, target: windows.foundation.Uri?): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebProviderTokenRequest2_6(query(this@WebProviderTokenRequest.ptr, guidOf(0xb5d72e4cu, 0x10b1u, 0x4aa6u, 0x88b10b6c9e0c1e46uL)), keyType, target?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    val applicationPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebProviderTokenRequest3_6(query(this@WebProviderTokenRequest.ptr, guidOf(0x1b2716aau, 0x4289u, 0x446eu, 0x9256dafb6f66a51euL)), out.ptr))
        takeHstring(out.value)
    }
    val applicationProcessName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebProviderTokenRequest3_7(query(this@WebProviderTokenRequest.ptr, guidOf(0x1b2716aau, 0x4289u, 0x446eu, 0x9256dafb6f66a51euL)), out.ptr))
        takeHstring(out.value)
    }
    suspend fun checkApplicationForCapabilityAsync(capabilityName: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(capabilityName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebProviderTokenRequest3_8(query(this@WebProviderTokenRequest.ptr, guidOf(0x1b2716aau, 0x4289u, 0x446eu, 0x9256dafb6f66a51euL)), h0, out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e18778bu, 0x8805u, 0x454bu, 0x9f11468d2af1095auL)
    }
}

private fun abiIWebProviderTokenResponse_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProviderTokenResponseFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WebProviderTokenResponse(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(webTokenResponse: windows.security.authentication.web.core.WebTokenResponse?) : this(newWebProviderTokenResponse0(webTokenResponse))
    val clientResponse: windows.security.authentication.web.core.WebTokenResponse? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebProviderTokenResponse_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.WebTokenResponse(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef213793u, 0xef55u, 0x4186u, 0xb7ce8cb2e7f9849euL)
    }
}

private fun newWebProviderTokenResponse0(webTokenResponse: windows.security.authentication.web.core.WebTokenResponse?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebProviderTokenResponseFactory_6(factory("Windows.Security.Authentication.Web.Provider.WebProviderTokenResponse", guidOf(0xfa49d99au, 0x25bau, 0x4077u, 0x9cfa9db4dea7b71auL)), webTokenResponse?.ptr, out.ptr))
    out.value!!
}

