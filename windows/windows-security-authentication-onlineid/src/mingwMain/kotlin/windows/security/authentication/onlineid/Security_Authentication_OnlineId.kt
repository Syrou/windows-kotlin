@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.authentication.onlineid

import kotlinx.cinterop.*
import windows.runtime.*

object CredentialPromptType {
    const val PromptIfNeeded: Int = 0
    const val RetypeCredentials: Int = 1
    const val DoNotPrompt: Int = 2
}

private fun abiIOnlineIdAuthenticator_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_OnlineIdServiceTicketRequest: CValue<GUID> get() = guidOf(0xcb72d686u, 0x9516u, 0x520du, 0xa274fa4cd1762cb2uL)

val IID_IIterator_OnlineIdServiceTicketRequest: CValue<GUID> get() = guidOf(0xb6a5c8e4u, 0x6e3cu, 0x5c37u, 0x92cfcf9f1c383335uL)

private fun abiIIterator_1_6_17052(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_17053(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_17054(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_OnlineIdServiceTicketRequest(ptr: COpaquePointer) : ComIterator<windows.security.authentication.onlineid.OnlineIdServiceTicketRequest?>(ptr) {
    override val current: windows.security.authentication.onlineid.OnlineIdServiceTicketRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_17052(ptr, out.ptr))
        out.value?.let { windows.security.authentication.onlineid.OnlineIdServiceTicketRequest(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_17053(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_17054(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6a5c8e4u, 0x6e3cu, 0x5c37u, 0x92cfcf9f1c383335uL)
    }
}

private fun abiIIterable_1_6_17055(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_OnlineIdServiceTicketRequest(ptr: COpaquePointer) : ComIterable<windows.security.authentication.onlineid.OnlineIdServiceTicketRequest?>(ptr) {
    override fun first(): windows.security.authentication.onlineid.IIterator_OnlineIdServiceTicketRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_17055(ptr, out.ptr))
        out.value?.let { windows.security.authentication.onlineid.IIterator_OnlineIdServiceTicketRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb72d686u, 0x9516u, 0x520du, 0xa274fa4cd1762cb2uL)
    }
}

private fun abiIOnlineIdAuthenticator_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIOnlineIdAuthenticator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOnlineIdAuthenticator_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOnlineIdAuthenticator_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OnlineIdAuthenticator(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Authentication.OnlineId.OnlineIdAuthenticator"))
    fun authenticateUserAsync(request: windows.security.authentication.onlineid.OnlineIdServiceTicketRequest?): windows.security.authentication.onlineid.UserAuthenticationOperation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOnlineIdAuthenticator_6(ptr, request?.ptr, out.ptr))
        out.value?.let { windows.security.authentication.onlineid.UserAuthenticationOperation(it) }
    }
    fun authenticateUserAsync(requests: Inspectable?, credentialPromptType: Int): windows.security.authentication.onlineid.UserAuthenticationOperation? = memScoped {
        val q0 = requests?.let { query(it.ptr, guidOf(0xcb72d686u, 0x9516u, 0x520du, 0xa274fa4cd1762cb2uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOnlineIdAuthenticator_7(ptr, q0, credentialPromptType, out.ptr))
        out.value?.let { windows.security.authentication.onlineid.UserAuthenticationOperation(it) }
    }
    fun signOutUserAsync(): windows.security.authentication.onlineid.SignOutUserOperation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOnlineIdAuthenticator_8(ptr, out.ptr))
        out.value?.let { windows.security.authentication.onlineid.SignOutUserOperation(it) }
    }
    val canSignOut: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIOnlineIdAuthenticator_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val authenticatedSafeCustomerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOnlineIdAuthenticator_12(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa003f58au, 0x29abu, 0x4817u, 0xb884d7516dad18b9uL)
    }
}

private fun abiIOnlineIdServiceTicket_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOnlineIdServiceTicket_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOnlineIdServiceTicket_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OnlineIdServiceTicket(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOnlineIdServiceTicket_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val request: windows.security.authentication.onlineid.OnlineIdServiceTicketRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOnlineIdServiceTicket_7(ptr, out.ptr))
        out.value?.let { windows.security.authentication.onlineid.OnlineIdServiceTicketRequest(it) }
    }
    val errorCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIOnlineIdServiceTicket_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc95c547fu, 0xd781u, 0x4a94u, 0xacb8c59874238c26uL)
    }
}

private fun abiIOnlineIdServiceTicketRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOnlineIdServiceTicketRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOnlineIdServiceTicketRequestFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIOnlineIdServiceTicketRequestFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class OnlineIdServiceTicketRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(service: String, policy: String) : this(newOnlineIdServiceTicketRequest0(service, policy))
    constructor(service: String) : this(newOnlineIdServiceTicketRequest1(service))
    val service: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOnlineIdServiceTicketRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val policy: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOnlineIdServiceTicketRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x297445d3u, 0xfb63u, 0x4135u, 0x89094e354c061466uL)
    }
}

private fun newOnlineIdServiceTicketRequest0(service: String, policy: String): COpaquePointer = memScoped {
    val h0 = hstringOf(service)
    val h1 = hstringOf(policy)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIOnlineIdServiceTicketRequestFactory_6(factory("Windows.Security.Authentication.OnlineId.OnlineIdServiceTicketRequest", guidOf(0xbebb0a08u, 0x9e73u, 0x4077u, 0x961408614c0bc245uL)), h0, h1, out.ptr))
    out.value!!
}

private fun newOnlineIdServiceTicketRequest1(service: String): COpaquePointer = memScoped {
    val h0 = hstringOf(service)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIOnlineIdServiceTicketRequestFactory_7(factory("Windows.Security.Authentication.OnlineId.OnlineIdServiceTicketRequest", guidOf(0xbebb0a08u, 0x9e73u, 0x4077u, 0x961408614c0bc245uL)), h0, out.ptr))
    out.value!!
}

private fun abiIOnlineIdSystemAuthenticatorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOnlineIdSystemAuthenticatorStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class OnlineIdSystemAuthenticator(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val default: windows.security.authentication.onlineid.OnlineIdSystemAuthenticatorForUser? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOnlineIdSystemAuthenticatorStatics_6(factory("Windows.Security.Authentication.OnlineId.OnlineIdSystemAuthenticator", guidOf(0x85047792u, 0xf634u, 0x41e3u, 0x96a45164e902c740uL)), out.ptr))
            out.value?.let { windows.security.authentication.onlineid.OnlineIdSystemAuthenticatorForUser(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.security.authentication.onlineid.OnlineIdSystemAuthenticatorForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOnlineIdSystemAuthenticatorStatics_7(factory("Windows.Security.Authentication.OnlineId.OnlineIdSystemAuthenticator", guidOf(0x85047792u, 0xf634u, 0x41e3u, 0x96a45164e902c740uL)), user?.ptr, out.ptr))
            out.value?.let { windows.security.authentication.onlineid.OnlineIdSystemAuthenticatorForUser(it) }
        }
    
    }
}

val IID_IAsyncOperation_OnlineIdSystemTicketResult: CValue<GUID> get() = guidOf(0x162f5870u, 0x5a4au, 0x503cu, 0x987fa05a1312d8e4uL)

private fun abiIOnlineIdSystemAuthenticatorForUser_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOnlineIdSystemAuthenticatorForUser_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OnlineIdSystemAuthenticatorForUser(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getTicketAsync(request: windows.security.authentication.onlineid.OnlineIdServiceTicketRequest?): windows.security.authentication.onlineid.OnlineIdSystemTicketResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOnlineIdSystemAuthenticatorForUser_6(ptr, request?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x5f9f2ecu, 0x5950u, 0x56f8u, 0xb7f822e20b984679uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.authentication.onlineid.OnlineIdSystemTicketResult(it) }
            }
        }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOnlineIdSystemAuthenticatorForUser_9(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5798befbu, 0x1de4u, 0x4186u, 0xa2e6b563f86aaf44uL)
    }
}

private fun abiIOnlineIdSystemIdentity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOnlineIdSystemIdentity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OnlineIdSystemIdentity(ptr: COpaquePointer) : Inspectable(ptr) {
    val ticket: windows.security.authentication.onlineid.OnlineIdServiceTicket? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOnlineIdSystemIdentity_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.onlineid.OnlineIdServiceTicket(it) }
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOnlineIdSystemIdentity_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x743cd20du, 0xb6cau, 0x434du, 0x812453ea12685307uL)
    }
}

private fun abiIOnlineIdSystemTicketResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOnlineIdSystemTicketResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOnlineIdSystemTicketResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OnlineIdSystemTicketResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val identity: windows.security.authentication.onlineid.OnlineIdSystemIdentity? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOnlineIdSystemTicketResult_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.onlineid.OnlineIdSystemIdentity(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIOnlineIdSystemTicketResult_7(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIOnlineIdSystemTicketResult_8(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb0a5ff8u, 0xb098u, 0x4acdu, 0x9d139e640652b5b6uL)
    }
}

object OnlineIdSystemTicketStatus {
    const val Success: Int = 0
    const val Error: Int = 1
    const val ServiceConnectionError: Int = 2
}

private fun abiIAsyncAction_8_17076(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAsyncInfo_6_17077(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncInfo_7_17078(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncInfo_8_17079(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncInfo_9_17080(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAsyncInfo_10_17081(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SignOutUserOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getResults(): Unit = memScoped {
        checkHresult(abiIAsyncAction_8_17076(ptr))
        Unit
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAsyncInfo_6_17077(query(this@SignOutUserOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAsyncInfo_7_17078(query(this@SignOutUserOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAsyncInfo_8_17079(query(this@SignOutUserOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out))
        windows.foundation.HResult.read(out)
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_9_17080(query(this@SignOutUserOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_10_17081(query(this@SignOutUserOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a648006u, 0x843au, 0x4da9u, 0x865b9d26e5dfad7buL)
    }
}

val IID_AsyncOperationCompletedHandler_UserIdentity: CValue<GUID> get() = guidOf(0xcded76fdu, 0x7841u, 0x52a0u, 0xa77176cd751d13cduL)

private fun abiIAsyncOperation_1_7_17082(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncOperation_1_8_17083(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserAuthenticationOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val completed: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsyncOperation_1_7_17082(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getResults(): windows.security.authentication.onlineid.UserIdentity? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsyncOperation_1_8_17083(ptr, out.ptr))
        out.value?.let { windows.security.authentication.onlineid.UserIdentity(it) }
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAsyncInfo_6_17077(query(this@UserAuthenticationOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAsyncInfo_7_17078(query(this@UserAuthenticationOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAsyncInfo_8_17079(query(this@UserAuthenticationOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out))
        windows.foundation.HResult.read(out)
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_9_17080(query(this@UserAuthenticationOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_10_17081(query(this@UserAuthenticationOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8cc25e1u, 0x409fu, 0x57f4u, 0xbbe43b95b74b86c8uL)
    }
}

val IID_IVectorView_OnlineIdServiceTicket: CValue<GUID> get() = guidOf(0x45f03233u, 0xe7a8u, 0x5adeu, 0x9ff30b8a1c6ba76buL)

private fun abiIVectorView_1_6_17084(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_17085(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_OnlineIdServiceTicket(ptr: COpaquePointer) : ComVector<windows.security.authentication.onlineid.OnlineIdServiceTicket?>(ptr) {
    override operator fun get(index: UInt): windows.security.authentication.onlineid.OnlineIdServiceTicket? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17084(ptr, index, out.ptr))
        out.value?.let { windows.security.authentication.onlineid.OnlineIdServiceTicket(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17085(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45f03233u, 0xe7a8u, 0x5adeu, 0x9ff30b8a1c6ba76buL)
    }
}

private fun abiIUserIdentity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserIdentity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserIdentity_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserIdentity_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserIdentity_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserIdentity_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserIdentity_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserIdentity_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserIdentity(ptr: COpaquePointer) : Inspectable(ptr) {
    val tickets: windows.security.authentication.onlineid.IVectorView_OnlineIdServiceTicket? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserIdentity_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.onlineid.IVectorView_OnlineIdServiceTicket(it) }
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserIdentity_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val safeCustomerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserIdentity_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val signInName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserIdentity_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val firstName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserIdentity_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val lastName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserIdentity_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isBetaAccount: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUserIdentity_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isConfirmedPC: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUserIdentity_13(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2146d9cdu, 0x742u, 0x4be3u, 0x8a1c7c7ae679aa88uL)
    }
}

