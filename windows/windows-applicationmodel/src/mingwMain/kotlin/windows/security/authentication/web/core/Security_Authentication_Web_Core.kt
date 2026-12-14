@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.authentication.web.core

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IVectorView_WebAccount: CValue<GUID> get() = guidOf(0xe0798d3du, 0x2b4au, 0x589au, 0xab1202dccc158afcuL)

private fun abiIVectorView_1_6_17105(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_17106(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_WebAccount(ptr: COpaquePointer) : ComVector<windows.security.credentials.WebAccount?>(ptr) {
    override operator fun get(index: UInt): windows.security.credentials.WebAccount? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17105(ptr, index, out.ptr))
        out.value?.let { windows.security.credentials.WebAccount(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17106(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0798d3du, 0x2b4au, 0x589au, 0xab1202dccc158afcuL)
    }
}

private fun abiIFindAllAccountsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindAllAccountsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindAllAccountsResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FindAllAccountsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val accounts: windows.security.authentication.web.core.IVectorView_WebAccount? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFindAllAccountsResult_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.IVectorView_WebAccount(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFindAllAccountsResult_7(ptr, out.ptr))
        out.value
    }
    val providerError: windows.security.authentication.web.core.WebProviderError? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFindAllAccountsResult_8(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.WebProviderError(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5812b5du, 0xb72eu, 0x420cu, 0x86abaac0d7b7261fuL)
    }
}

object FindAllWebAccountsStatus {
    const val Success: Int = 0
    const val NotAllowedByProvider: Int = 1
    const val NotSupportedByProvider: Int = 2
    const val ProviderError: Int = 3
}

private fun abiIWebAccountEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebAccountEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val account: windows.security.credentials.WebAccount? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccount(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fb7037du, 0x424eu, 0x44ecu, 0x977cef2415462a5auL)
    }
}

class WebAccountMonitor(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onUpdated(handler: (windows.security.authentication.web.core.WebAccountMonitor?, windows.security.authentication.web.core.WebAccountEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xfa704f04u, 0x87b6u, 0x516bu, 0x9596cd7cc092169buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.security.authentication.web.core.WebAccountMonitor(it) }
            val p1 = lent(a1) { windows.security.authentication.web.core.WebAccountEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoved(handler: (windows.security.authentication.web.core.WebAccountMonitor?, windows.security.authentication.web.core.WebAccountEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xfa704f04u, 0x87b6u, 0x516bu, 0x9596cd7cc092169buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.security.authentication.web.core.WebAccountMonitor(it) }
            val p1 = lent(a1) { windows.security.authentication.web.core.WebAccountEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDefaultSignInAccountChanged(handler: (windows.security.authentication.web.core.WebAccountMonitor?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xc8cb498du, 0xe0dau, 0x52a1u, 0xabf97198c7f5cb42uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.security.authentication.web.core.WebAccountMonitor(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAccountPictureUpdated(handler: (windows.security.authentication.web.core.WebAccountMonitor?, windows.security.authentication.web.core.WebAccountEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebAccountMonitor.ptr, guidOf(0xa7adc1f8u, 0x24b8u, 0x4f01u, 0x9ae524545e71233auL)), 6, 7, delegate2(guidOf(0xfa704f04u, 0x87b6u, 0x516bu, 0x9596cd7cc092169buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.security.authentication.web.core.WebAccountMonitor(it) }
            val p1 = lent(a1) { windows.security.authentication.web.core.WebAccountEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7445f5fdu, 0xaa9du, 0x4619u, 0x8d5dc138a4ede3e5uL)
    }
}

private fun abiIWebAuthenticationAddAccountResponse_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_String: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)

private fun abiIMap_2_6_17112(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_17113(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_17114(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_17115(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_17116(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_17117(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_17115(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_17116(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_17117(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMap_2_9_17118(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_17119(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_17120(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_17121(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_17112(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_17113(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_17114(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.security.authentication.web.core.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_17118(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_17119(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_17120(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_17121(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

private fun abiIWebAuthenticationAddAccountResponse_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAuthenticationAddAccountResponseFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WebAuthenticationAddAccountResponse(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(webAccount: windows.security.credentials.WebAccount?) : this(newWebAuthenticationAddAccountResponse0(webAccount))
    val webAccount: windows.security.credentials.WebAccount? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAuthenticationAddAccountResponse_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccount(it) }
    }
    val properties: windows.security.authentication.web.core.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAuthenticationAddAccountResponse_7(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.IMap_String_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fb013e8u, 0xbd8u, 0x542bu, 0xb4868323163a4b85uL)
    }
}

private fun newWebAuthenticationAddAccountResponse0(webAccount: windows.security.credentials.WebAccount?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebAuthenticationAddAccountResponseFactory_6(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationAddAccountResponse", guidOf(0x325f903eu, 0x77beu, 0x5365u, 0x81d90321cdd82195uL)), webAccount?.ptr, out.ptr))
    out.value!!
}

private fun abiIWebAuthenticationAddAccountResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAuthenticationAddAccountResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAuthenticationAddAccountResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebAuthenticationAddAccountResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val responseData: windows.security.authentication.web.core.WebAuthenticationAddAccountResponse? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAuthenticationAddAccountResult_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.WebAuthenticationAddAccountResponse(it) }
    }
    val responseStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAuthenticationAddAccountResult_7(ptr, out.ptr))
        out.value
    }
    val responseError: windows.security.authentication.web.core.WebProviderError? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAuthenticationAddAccountResult_8(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.WebProviderError(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88fad03cu, 0x901du, 0x5ffau, 0x9259701d3ca08ef2uL)
    }
}

object WebAuthenticationAddAccountStatus {
    const val Success: Int = 0
    const val Error: Int = 1
    const val NotSupportedByProvider: Int = 2
    const val ServiceConnectionError: Int = 3
    const val ProviderError: Int = 4
}

val IID_IAsyncOperation_FindAllAccountsResult: CValue<GUID> get() = guidOf(0x9affb572u, 0x58c3u, 0x5c6cu, 0x93972b7704aa35c3uL)

private fun abiIWebAuthenticationCoreManagerStatics4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebAuthenticationCoreManagerStatics4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_WebAccountProvider: CValue<GUID> get() = guidOf(0x88c66009u, 0x12f7u, 0x58e2u, 0x8dbe6efc620c85bauL)

private fun abiIWebAuthenticationCoreManagerStatics4_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebAuthenticationCoreManagerStatics4_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebAuthenticationCoreManagerStatics4_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IAsyncOperation_WebTokenRequestResult: CValue<GUID> get() = guidOf(0xa815852u, 0x7c44u, 0x5674u, 0xb3d2fa2e4c1e46c9uL)

private fun abiIWebAuthenticationCoreManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebAuthenticationCoreManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebAuthenticationCoreManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebAuthenticationCoreManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_WebAccount: CValue<GUID> get() = guidOf(0xacd76b54u, 0x297fu, 0x5a18u, 0x914320a309e2dfd3uL)

private fun abiIWebAuthenticationCoreManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebAuthenticationCoreManagerStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebAuthenticationCoreManagerStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IIterable_WebAccount: CValue<GUID> get() = guidOf(0xcb15d439u, 0xa910u, 0x542au, 0x89ed7cfe67848a83uL)

val IID_IIterator_WebAccount: CValue<GUID> get() = guidOf(0xbfb82ccau, 0xaebcu, 0x567cu, 0x95d9eba25c365faauL)

private fun abiIIterator_1_6_17139(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_17140(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_17141(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_WebAccount(ptr: COpaquePointer) : ComIterator<windows.security.credentials.WebAccount?>(ptr) {
    override val current: windows.security.credentials.WebAccount? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_17139(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccount(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_17140(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_17141(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfb82ccau, 0xaebcu, 0x567cu, 0x95d9eba25c365faauL)
    }
}

private fun abiIIterable_1_6_17142(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_WebAccount(ptr: COpaquePointer) : ComIterable<windows.security.credentials.WebAccount?>(ptr) {
    override fun first(): windows.security.authentication.web.core.IIterator_WebAccount? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_17142(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.IIterator_WebAccount(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb15d439u, 0xa910u, 0x542au, 0x89ed7cfe67848a83uL)
    }
}

private fun abiIWebAuthenticationCoreManagerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebAuthenticationCoreManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IAsyncOperation_WebAuthenticationAddAccountResult: CValue<GUID> get() = guidOf(0x63824a59u, 0xb4fau, 0x5e89u, 0xba3cd44e532a29d8uL)

private fun abiIWebAuthenticationCoreManagerStatics5_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WebAuthenticationCoreManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun findAllAccountsAsync(provider: windows.security.credentials.WebAccountProvider?): windows.security.authentication.web.core.FindAllAccountsResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics4_6(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0x54e633feu, 0x96e0u, 0x41e8u, 0x98321298897c2aafuL)), provider?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5de9ba5eu, 0xadeu, 0x5344u, 0x9fe4987f1d387ef7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.core.FindAllAccountsResult(it) }
                }
            }
        }
    
        suspend fun findAllAccountsAsync(provider: windows.security.credentials.WebAccountProvider?, clientId: String): windows.security.authentication.web.core.FindAllAccountsResult? {
            val operation = memScoped {
                val h1 = hstringOf(clientId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics4_7(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0x54e633feu, 0x96e0u, 0x41e8u, 0x98321298897c2aafuL)), provider?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5de9ba5eu, 0xadeu, 0x5344u, 0x9fe4987f1d387ef7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.core.FindAllAccountsResult(it) }
                }
            }
        }
    
        suspend fun findSystemAccountProviderAsync(webAccountProviderId: String): windows.security.credentials.WebAccountProvider? {
            val operation = memScoped {
                val h0 = hstringOf(webAccountProviderId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics4_8(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0x54e633feu, 0x96e0u, 0x41e8u, 0x98321298897c2aafuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9477622bu, 0x1340u, 0x5574u, 0x81fc5013581f57c9uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.WebAccountProvider(it) }
                }
            }
        }
    
        suspend fun findSystemAccountProviderAsync(webAccountProviderId: String, authority: String): windows.security.credentials.WebAccountProvider? {
            val operation = memScoped {
                val h0 = hstringOf(webAccountProviderId)
                val h1 = hstringOf(authority)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics4_9(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0x54e633feu, 0x96e0u, 0x41e8u, 0x98321298897c2aafuL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9477622bu, 0x1340u, 0x5574u, 0x81fc5013581f57c9uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.WebAccountProvider(it) }
                }
            }
        }
    
        suspend fun findSystemAccountProviderAsync(webAccountProviderId: String, authority: String, user: windows.system.User?): windows.security.credentials.WebAccountProvider? {
            val operation = memScoped {
                val h0 = hstringOf(webAccountProviderId)
                val h1 = hstringOf(authority)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics4_10(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0x54e633feu, 0x96e0u, 0x41e8u, 0x98321298897c2aafuL)), h0, h1, user?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9477622bu, 0x1340u, 0x5574u, 0x81fc5013581f57c9uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.WebAccountProvider(it) }
                }
            }
        }
    
        suspend fun getTokenSilentlyAsync(request: windows.security.authentication.web.core.WebTokenRequest?): windows.security.authentication.web.core.WebTokenRequestResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics_6(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0x6aca7c92u, 0xa581u, 0x4479u, 0x9c10752eff44fd34uL)), request?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdeb54b22u, 0x70f2u, 0x55abu, 0x97c06cbdc5ddb6f0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.core.WebTokenRequestResult(it) }
                }
            }
        }
    
        suspend fun getTokenSilentlyAsync(request: windows.security.authentication.web.core.WebTokenRequest?, webAccount: windows.security.credentials.WebAccount?): windows.security.authentication.web.core.WebTokenRequestResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics_7(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0x6aca7c92u, 0xa581u, 0x4479u, 0x9c10752eff44fd34uL)), request?.ptr, webAccount?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdeb54b22u, 0x70f2u, 0x55abu, 0x97c06cbdc5ddb6f0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.core.WebTokenRequestResult(it) }
                }
            }
        }
    
        suspend fun requestTokenAsync(request: windows.security.authentication.web.core.WebTokenRequest?): windows.security.authentication.web.core.WebTokenRequestResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics_8(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0x6aca7c92u, 0xa581u, 0x4479u, 0x9c10752eff44fd34uL)), request?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdeb54b22u, 0x70f2u, 0x55abu, 0x97c06cbdc5ddb6f0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.core.WebTokenRequestResult(it) }
                }
            }
        }
    
        suspend fun requestTokenAsync(request: windows.security.authentication.web.core.WebTokenRequest?, webAccount: windows.security.credentials.WebAccount?): windows.security.authentication.web.core.WebTokenRequestResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics_9(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0x6aca7c92u, 0xa581u, 0x4479u, 0x9c10752eff44fd34uL)), request?.ptr, webAccount?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdeb54b22u, 0x70f2u, 0x55abu, 0x97c06cbdc5ddb6f0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.core.WebTokenRequestResult(it) }
                }
            }
        }
    
        suspend fun findAccountAsync(provider: windows.security.credentials.WebAccountProvider?, webAccountId: String): windows.security.credentials.WebAccount? {
            val operation = memScoped {
                val h1 = hstringOf(webAccountId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics_10(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0x6aca7c92u, 0xa581u, 0x4479u, 0x9c10752eff44fd34uL)), provider?.ptr, h1, out.ptr))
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
    
        suspend fun findAccountProviderAsync(webAccountProviderId: String): windows.security.credentials.WebAccountProvider? {
            val operation = memScoped {
                val h0 = hstringOf(webAccountProviderId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics_11(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0x6aca7c92u, 0xa581u, 0x4479u, 0x9c10752eff44fd34uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9477622bu, 0x1340u, 0x5574u, 0x81fc5013581f57c9uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.WebAccountProvider(it) }
                }
            }
        }
    
        suspend fun findAccountProviderAsync(webAccountProviderId: String, authority: String): windows.security.credentials.WebAccountProvider? {
            val operation = memScoped {
                val h0 = hstringOf(webAccountProviderId)
                val h1 = hstringOf(authority)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics_12(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0x6aca7c92u, 0xa581u, 0x4479u, 0x9c10752eff44fd34uL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9477622bu, 0x1340u, 0x5574u, 0x81fc5013581f57c9uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.WebAccountProvider(it) }
                }
            }
        }
    
        fun createWebAccountMonitor(webAccounts: Inspectable?): windows.security.authentication.web.core.WebAccountMonitor? = memScoped {
            val q0 = webAccounts?.let { query(it.ptr, guidOf(0xcb15d439u, 0xa910u, 0x542au, 0x89ed7cfe67848a83uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebAuthenticationCoreManagerStatics3_6(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0x2404eeb2u, 0x8924u, 0x4d93u, 0xab3a99688b419d56uL)), q0, out.ptr))
            out.value?.let { windows.security.authentication.web.core.WebAccountMonitor(it) }
        }
    
        suspend fun findAccountProviderAsync(webAccountProviderId: String, authority: String, user: windows.system.User?): windows.security.credentials.WebAccountProvider? {
            val operation = memScoped {
                val h0 = hstringOf(webAccountProviderId)
                val h1 = hstringOf(authority)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics2_6(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0xf584184au, 0x8b57u, 0x4820u, 0xb6a470a5b6fcf44auL)), h0, h1, user?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9477622bu, 0x1340u, 0x5574u, 0x81fc5013581f57c9uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.WebAccountProvider(it) }
                }
            }
        }
    
        suspend fun addAccountWithTransferTokenAsync(request: windows.security.authentication.web.core.WebAuthenticationTransferTokenRequest?): windows.security.authentication.web.core.WebAuthenticationAddAccountResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerStatics5_6(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationCoreManager", guidOf(0xd07c1dedu, 0x270fu, 0x4554u, 0x996627b7df05b965uL)), request?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfe15f0e6u, 0x6520u, 0x5b5eu, 0xae26b52a506b980duL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.core.WebAuthenticationAddAccountResult(it) }
                }
            }
        }
    
    }
}

private fun abiIWebAuthenticationTransferTokenRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAuthenticationTransferTokenRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAuthenticationTransferTokenRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAuthenticationTransferTokenRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAuthenticationTransferTokenRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAuthenticationTransferTokenRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAuthenticationTransferTokenRequestFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebAuthenticationTransferTokenRequestFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class WebAuthenticationTransferTokenRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(provider: windows.security.credentials.WebAccountProvider?, transferToken: String) : this(newWebAuthenticationTransferTokenRequest0(provider, transferToken))
    constructor(provider: windows.security.credentials.WebAccountProvider?, transferToken: String, correlationId: String) : this(newWebAuthenticationTransferTokenRequest1(provider, transferToken, correlationId))
    val webAccountProvider: windows.security.credentials.WebAccountProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAuthenticationTransferTokenRequest_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccountProvider(it) }
    }
    var transferToken: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAuthenticationTransferTokenRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWebAuthenticationTransferTokenRequest_8(ptr, h0))
        }
    val properties: windows.security.authentication.web.core.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAuthenticationTransferTokenRequest_9(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.IMap_String_String(it) }
    }
    var correlationId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAuthenticationTransferTokenRequest_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWebAuthenticationTransferTokenRequest_11(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7acfa5b6u, 0x529du, 0x5e76u, 0x9846f3fd999304d0uL)
    }
}

private fun newWebAuthenticationTransferTokenRequest0(provider: windows.security.credentials.WebAccountProvider?, transferToken: String): COpaquePointer = memScoped {
    val h1 = hstringOf(transferToken)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebAuthenticationTransferTokenRequestFactory_6(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationTransferTokenRequest", guidOf(0x5f16b627u, 0x4c4u, 0x5f0bu, 0x86838bab58965656uL)), provider?.ptr, h1, out.ptr))
    out.value!!
}

private fun newWebAuthenticationTransferTokenRequest1(provider: windows.security.credentials.WebAccountProvider?, transferToken: String, correlationId: String): COpaquePointer = memScoped {
    val h1 = hstringOf(transferToken)
    val h2 = hstringOf(correlationId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebAuthenticationTransferTokenRequestFactory_7(factory("Windows.Security.Authentication.Web.Core.WebAuthenticationTransferTokenRequest", guidOf(0x5f16b627u, 0x4c4u, 0x5f0bu, 0x86838bab58965656uL)), provider?.ptr, h1, h2, out.ptr))
    out.value!!
}

private fun abiIWebProviderError_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProviderError_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProviderError_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProviderErrorFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

class WebProviderError(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(errorCode: UInt, errorMessage: String) : this(newWebProviderError0(errorCode, errorMessage))
    val errorCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWebProviderError_6(ptr, out.ptr))
        out.value
    }
    val errorMessage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebProviderError_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.security.authentication.web.core.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebProviderError_8(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.IMap_String_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb191bb1u, 0x50c5u, 0x4809u, 0x8dca09c99410245cuL)
    }
}

private fun newWebProviderError0(errorCode: UInt, errorMessage: String): COpaquePointer = memScoped {
    val h1 = hstringOf(errorMessage)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebProviderErrorFactory_6(factory("Windows.Security.Authentication.Web.Core.WebProviderError", guidOf(0xe3c40a2du, 0x89efu, 0x4e37u, 0x847fa8b9d5a32910uL)), errorCode, h1, out.ptr))
    out.value!!
}

private fun abiIWebTokenRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenRequest2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenRequest3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenRequest3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenRequestFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWebTokenRequestFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiIWebTokenRequestFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebTokenRequestFactory_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class WebTokenRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(provider: windows.security.credentials.WebAccountProvider?, scope: String, clientId: String) : this(newWebTokenRequest0(provider, scope, clientId))
    constructor(provider: windows.security.credentials.WebAccountProvider?, scope: String, clientId: String, promptType: Int) : this(newWebTokenRequest1(provider, scope, clientId, promptType))
    constructor(provider: windows.security.credentials.WebAccountProvider?) : this(newWebTokenRequest2(provider))
    constructor(provider: windows.security.credentials.WebAccountProvider?, scope: String) : this(newWebTokenRequest3(provider, scope))
    val webAccountProvider: windows.security.credentials.WebAccountProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebTokenRequest_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccountProvider(it) }
    }
    val scope: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebTokenRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val clientId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebTokenRequest_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val promptType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebTokenRequest_9(ptr, out.ptr))
        out.value
    }
    val properties: windows.security.authentication.web.core.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebTokenRequest_10(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.IMap_String_String(it) }
    }
    val appProperties: windows.security.authentication.web.core.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebTokenRequest2_6(query(this@WebTokenRequest.ptr, guidOf(0xd700c079u, 0x30c8u, 0x4397u, 0x9654961c3be8b855uL)), out.ptr))
        out.value?.let { windows.security.authentication.web.core.IMap_String_String(it) }
    }
    var correlationId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebTokenRequest3_6(query(this@WebTokenRequest.ptr, guidOf(0x5a755b51u, 0x3bb1u, 0x41a5u, 0xa63d90bc32c7db9auL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWebTokenRequest3_7(query(this@WebTokenRequest.ptr, guidOf(0x5a755b51u, 0x3bb1u, 0x41a5u, 0xa63d90bc32c7db9auL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb77b4d68u, 0xadcbu, 0x4673u, 0xb3640cf7b35caf97uL)
    }
}

private fun newWebTokenRequest0(provider: windows.security.credentials.WebAccountProvider?, scope: String, clientId: String): COpaquePointer = memScoped {
    val h1 = hstringOf(scope)
    val h2 = hstringOf(clientId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebTokenRequestFactory_6(factory("Windows.Security.Authentication.Web.Core.WebTokenRequest", guidOf(0x6cf2141cu, 0xff0u, 0x4c67u, 0xb84f99ddbe4a72c9uL)), provider?.ptr, h1, h2, out.ptr))
    out.value!!
}

private fun newWebTokenRequest1(provider: windows.security.credentials.WebAccountProvider?, scope: String, clientId: String, promptType: Int): COpaquePointer = memScoped {
    val h1 = hstringOf(scope)
    val h2 = hstringOf(clientId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebTokenRequestFactory_7(factory("Windows.Security.Authentication.Web.Core.WebTokenRequest", guidOf(0x6cf2141cu, 0xff0u, 0x4c67u, 0xb84f99ddbe4a72c9uL)), provider?.ptr, h1, h2, promptType, out.ptr))
    out.value!!
}

private fun newWebTokenRequest2(provider: windows.security.credentials.WebAccountProvider?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebTokenRequestFactory_8(factory("Windows.Security.Authentication.Web.Core.WebTokenRequest", guidOf(0x6cf2141cu, 0xff0u, 0x4c67u, 0xb84f99ddbe4a72c9uL)), provider?.ptr, out.ptr))
    out.value!!
}

private fun newWebTokenRequest3(provider: windows.security.credentials.WebAccountProvider?, scope: String): COpaquePointer = memScoped {
    val h1 = hstringOf(scope)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebTokenRequestFactory_9(factory("Windows.Security.Authentication.Web.Core.WebTokenRequest", guidOf(0x6cf2141cu, 0xff0u, 0x4c67u, 0xb84f99ddbe4a72c9uL)), provider?.ptr, h1, out.ptr))
    out.value!!
}

object WebTokenRequestPromptType {
    const val Default: Int = 0
    const val ForceAuthentication: Int = 1
}

val IID_IVectorView_WebTokenResponse: CValue<GUID> get() = guidOf(0x199e065cu, 0x8195u, 0x55dau, 0x9c108aeaf9ac1062uL)

class IVectorView_WebTokenResponse(ptr: COpaquePointer) : ComVector<windows.security.authentication.web.core.WebTokenResponse?>(ptr) {
    override operator fun get(index: UInt): windows.security.authentication.web.core.WebTokenResponse? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17105(ptr, index, out.ptr))
        out.value?.let { windows.security.authentication.web.core.WebTokenResponse(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17106(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x199e065cu, 0x8195u, 0x55dau, 0x9c108aeaf9ac1062uL)
    }
}

private fun abiIWebTokenRequestResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenRequestResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenRequestResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenRequestResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebTokenRequestResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val responseData: windows.security.authentication.web.core.IVectorView_WebTokenResponse? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebTokenRequestResult_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.IVectorView_WebTokenResponse(it) }
    }
    val responseStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebTokenRequestResult_7(ptr, out.ptr))
        out.value
    }
    val responseError: windows.security.authentication.web.core.WebProviderError? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebTokenRequestResult_8(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.WebProviderError(it) }
    }
    suspend fun invalidateCacheAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebTokenRequestResult_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc12a8305u, 0xd1f8u, 0x4483u, 0x8d5438fe292784ffuL)
    }
}

object WebTokenRequestStatus {
    const val Success: Int = 0
    const val UserCancel: Int = 1
    const val AccountSwitch: Int = 2
    const val UserInteractionRequired: Int = 3
    const val AccountProviderNotAvailable: Int = 4
    const val ProviderError: Int = 5
}

private fun abiIWebTokenResponse_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenResponse_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenResponse_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenResponse_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebTokenResponseFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebTokenResponseFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebTokenResponseFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class WebTokenResponse(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Authentication.Web.Core.WebTokenResponse"))
    constructor(token: String) : this(newWebTokenResponse0(token))
    constructor(token: String, webAccount: windows.security.credentials.WebAccount?) : this(newWebTokenResponse1(token, webAccount))
    constructor(token: String, webAccount: windows.security.credentials.WebAccount?, error: windows.security.authentication.web.core.WebProviderError?) : this(newWebTokenResponse2(token, webAccount, error))
    val token: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebTokenResponse_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val providerError: windows.security.authentication.web.core.WebProviderError? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebTokenResponse_7(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.WebProviderError(it) }
    }
    val webAccount: windows.security.credentials.WebAccount? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebTokenResponse_8(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccount(it) }
    }
    val properties: windows.security.authentication.web.core.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebTokenResponse_9(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.core.IMap_String_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67a7c5cau, 0x83f6u, 0x44c6u, 0xa3b10eb69e41fa8auL)
    }
}

private fun newWebTokenResponse0(token: String): COpaquePointer = memScoped {
    val h0 = hstringOf(token)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebTokenResponseFactory_6(factory("Windows.Security.Authentication.Web.Core.WebTokenResponse", guidOf(0xab6bf7f8u, 0x5450u, 0x4ef6u, 0x97f7052b0431c0f0uL)), h0, out.ptr))
    out.value!!
}

private fun newWebTokenResponse1(token: String, webAccount: windows.security.credentials.WebAccount?): COpaquePointer = memScoped {
    val h0 = hstringOf(token)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebTokenResponseFactory_7(factory("Windows.Security.Authentication.Web.Core.WebTokenResponse", guidOf(0xab6bf7f8u, 0x5450u, 0x4ef6u, 0x97f7052b0431c0f0uL)), h0, webAccount?.ptr, out.ptr))
    out.value!!
}

private fun newWebTokenResponse2(token: String, webAccount: windows.security.credentials.WebAccount?, error: windows.security.authentication.web.core.WebProviderError?): COpaquePointer = memScoped {
    val h0 = hstringOf(token)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebTokenResponseFactory_8(factory("Windows.Security.Authentication.Web.Core.WebTokenResponse", guidOf(0xab6bf7f8u, 0x5450u, 0x4ef6u, 0x97f7052b0431c0f0uL)), h0, webAccount?.ptr, error?.ptr, out.ptr))
    out.value!!
}

