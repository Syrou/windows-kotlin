@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.authentication.identity.core

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IAsyncOperation_MicrosoftAccountMultiFactorOneTimeCodedInfo: CValue<GUID> get() = guidOf(0xae63588eu, 0x1fc2u, 0x58a3u, 0xaf366f67b8922be7uL)

private fun abiIMicrosoftAccountMultiFactorAuthenticationManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

val IID_IAsyncOperation_MicrosoftAccountMultiFactorServiceResponse: CValue<GUID> get() = guidOf(0x5953b8eu, 0x5adbu, 0x51b9u, 0xa94aad030030b8e3uL)

private fun abiIMicrosoftAccountMultiFactorAuthenticationManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMicrosoftAccountMultiFactorAuthenticationManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMicrosoftAccountMultiFactorAuthenticationManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_16986(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_16987(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_16988(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_16986(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_16987(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_16988(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_16989(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.security.authentication.identity.core.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_16989(ptr, out.ptr))
        out.value?.let { windows.security.authentication.identity.core.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_MicrosoftAccountMultiFactorGetSessionsResult: CValue<GUID> get() = guidOf(0x544cc4e9u, 0xa3dau, 0x5398u, 0xa308e332a58961f6uL)

private fun abiIMicrosoftAccountMultiFactorAuthenticationManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_MicrosoftAccountMultiFactorUnregisteredAccountsAndSessionInfo: CValue<GUID> get() = guidOf(0x989f4c21u, 0xef69u, 0x56adu, 0xba8ce5d25a3c624euL)

private fun abiIMicrosoftAccountMultiFactorAuthenticationManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMicrosoftAccountMultiFactorAuthenticationManager_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIMicrosoftAccountMultiFactorAuthenticationManager_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3, address(a4))

private fun abiIMicrosoftAccountMultiFactorAuthenticationManager_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMicrosoftAccountMultiFactorAuthenticationManager_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIMicrosoftAccountMultiFactorAuthenticatorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MicrosoftAccountMultiFactorAuthenticationManager(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getOneTimePassCodeAsync(userAccountId: String, codeLength: UInt): windows.security.authentication.identity.core.MicrosoftAccountMultiFactorOneTimeCodedInfo? {
        val operation = memScoped {
            val h0 = hstringOf(userAccountId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMicrosoftAccountMultiFactorAuthenticationManager_6(ptr, h0, codeLength, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2e84540u, 0xf4a1u, 0x589fu, 0x9360a0502e6dc9c0uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.authentication.identity.core.MicrosoftAccountMultiFactorOneTimeCodedInfo(it) }
            }
        }
    }
    suspend fun addDeviceAsync(userAccountId: String, authenticationToken: String, wnsChannelId: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(userAccountId)
            val h1 = hstringOf(authenticationToken)
            val h2 = hstringOf(wnsChannelId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMicrosoftAccountMultiFactorAuthenticationManager_7(ptr, h0, h1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8d7f8240u, 0x81cfu, 0x5896u, 0x95fae7b223f769f9uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun removeDeviceAsync(userAccountId: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(userAccountId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMicrosoftAccountMultiFactorAuthenticationManager_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8d7f8240u, 0x81cfu, 0x5896u, 0x95fae7b223f769f9uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun updateWnsChannelAsync(userAccountId: String, channelUri: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(userAccountId)
            val h1 = hstringOf(channelUri)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMicrosoftAccountMultiFactorAuthenticationManager_9(ptr, h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8d7f8240u, 0x81cfu, 0x5896u, 0x95fae7b223f769f9uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun getSessionsAsync(userAccountIdList: Inspectable?): windows.security.authentication.identity.core.MicrosoftAccountMultiFactorGetSessionsResult? {
        val operation = memScoped {
            val q0 = userAccountIdList?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMicrosoftAccountMultiFactorAuthenticationManager_10(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcecbb0cau, 0xa27u, 0x57d4u, 0xa35d4998f199dac9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.authentication.identity.core.MicrosoftAccountMultiFactorGetSessionsResult(it) }
            }
        }
    }
    suspend fun getSessionsAndUnregisteredAccountsAsync(userAccountIdList: Inspectable?): windows.security.authentication.identity.core.MicrosoftAccountMultiFactorUnregisteredAccountsAndSessionInfo? {
        val operation = memScoped {
            val q0 = userAccountIdList?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMicrosoftAccountMultiFactorAuthenticationManager_11(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6cc53e8cu, 0xd0e4u, 0x5dedu, 0x94f47c73b132d2a4uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.authentication.identity.core.MicrosoftAccountMultiFactorUnregisteredAccountsAndSessionInfo(it) }
            }
        }
    }
    suspend fun approveSessionAsync(sessionAuthentictionStatus: Int, authenticationSessionInfo: windows.security.authentication.identity.core.MicrosoftAccountMultiFactorSessionInfo?): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMicrosoftAccountMultiFactorAuthenticationManager_12(ptr, sessionAuthentictionStatus, authenticationSessionInfo?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8d7f8240u, 0x81cfu, 0x5896u, 0x95fae7b223f769f9uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun approveSessionAsync(sessionAuthentictionStatus: Int, userAccountId: String, sessionId: String, sessionAuthenticationType: Int): Int {
        val operation = memScoped {
            val h1 = hstringOf(userAccountId)
            val h2 = hstringOf(sessionId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMicrosoftAccountMultiFactorAuthenticationManager_13(ptr, sessionAuthentictionStatus, h1, h2, sessionAuthenticationType, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8d7f8240u, 0x81cfu, 0x5896u, 0x95fae7b223f769f9uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun denySessionAsync(authenticationSessionInfo: windows.security.authentication.identity.core.MicrosoftAccountMultiFactorSessionInfo?): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMicrosoftAccountMultiFactorAuthenticationManager_14(ptr, authenticationSessionInfo?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8d7f8240u, 0x81cfu, 0x5896u, 0x95fae7b223f769f9uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun denySessionAsync(userAccountId: String, sessionId: String, sessionAuthenticationType: Int): Int {
        val operation = memScoped {
            val h0 = hstringOf(userAccountId)
            val h1 = hstringOf(sessionId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMicrosoftAccountMultiFactorAuthenticationManager_15(ptr, h0, h1, sessionAuthenticationType, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8d7f8240u, 0x81cfu, 0x5896u, 0x95fae7b223f769f9uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd340a5u, 0xf574u, 0x4320u, 0xa08e0a19a82322aauL)
        val current: windows.security.authentication.identity.core.MicrosoftAccountMultiFactorAuthenticationManager? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMicrosoftAccountMultiFactorAuthenticatorStatics_6(factory("Windows.Security.Authentication.Identity.Core.MicrosoftAccountMultiFactorAuthenticationManager", guidOf(0xd964c2e6u, 0xf446u, 0x4c71u, 0x8b796ea4024aa9b8uL)), out.ptr))
            out.value?.let { windows.security.authentication.identity.core.MicrosoftAccountMultiFactorAuthenticationManager(it) }
        }
    
    }
}

object MicrosoftAccountMultiFactorAuthenticationType {
    const val User: Int = 0
    const val Device: Int = 1
}

val IID_IVectorView_MicrosoftAccountMultiFactorSessionInfo: CValue<GUID> get() = guidOf(0x6abe486bu, 0xea5eu, 0x5fdau, 0x912179d8a785c465uL)

private fun abiIVectorView_1_6_16997(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_16998(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_MicrosoftAccountMultiFactorSessionInfo(ptr: COpaquePointer) : ComVector<windows.security.authentication.identity.core.MicrosoftAccountMultiFactorSessionInfo?>(ptr) {
    override operator fun get(index: UInt): windows.security.authentication.identity.core.MicrosoftAccountMultiFactorSessionInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16997(ptr, index, out.ptr))
        out.value?.let { windows.security.authentication.identity.core.MicrosoftAccountMultiFactorSessionInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16998(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6abe486bu, 0xea5eu, 0x5fdau, 0x912179d8a785c465uL)
    }
}

private fun abiIMicrosoftAccountMultiFactorGetSessionsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMicrosoftAccountMultiFactorGetSessionsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MicrosoftAccountMultiFactorGetSessionsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val sessions: windows.security.authentication.identity.core.IVectorView_MicrosoftAccountMultiFactorSessionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMicrosoftAccountMultiFactorGetSessionsResult_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.identity.core.IVectorView_MicrosoftAccountMultiFactorSessionInfo(it) }
    }
    val serviceResponse: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMicrosoftAccountMultiFactorGetSessionsResult_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e23a9a0u, 0xe9fau, 0x497au, 0x95de6d5747bf974cuL)
    }
}

private fun abiIMicrosoftAccountMultiFactorOneTimeCodedInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMicrosoftAccountMultiFactorOneTimeCodedInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMicrosoftAccountMultiFactorOneTimeCodedInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMicrosoftAccountMultiFactorOneTimeCodedInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MicrosoftAccountMultiFactorOneTimeCodedInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val code: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMicrosoftAccountMultiFactorOneTimeCodedInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val timeInterval: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMicrosoftAccountMultiFactorOneTimeCodedInfo_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val timeToLive: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMicrosoftAccountMultiFactorOneTimeCodedInfo_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val serviceResponse: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMicrosoftAccountMultiFactorOneTimeCodedInfo_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82ba264bu, 0xd87cu, 0x4668u, 0xa97640cfae547d08uL)
    }
}

object MicrosoftAccountMultiFactorServiceResponse {
    const val Success: Int = 0
    const val Error: Int = 1
    const val NoNetworkConnection: Int = 2
    const val ServiceUnavailable: Int = 3
    const val TotpSetupDenied: Int = 4
    const val NgcNotSetup: Int = 5
    const val SessionAlreadyDenied: Int = 6
    const val SessionAlreadyApproved: Int = 7
    const val SessionExpired: Int = 8
    const val NgcNonceExpired: Int = 9
    const val InvalidSessionId: Int = 10
    const val InvalidSessionType: Int = 11
    const val InvalidOperation: Int = 12
    const val InvalidStateTransition: Int = 13
    const val DeviceNotFound: Int = 14
    const val FlowDisabled: Int = 15
    const val SessionNotApproved: Int = 16
    const val OperationCanceledByUser: Int = 17
    const val NgcDisabledByServer: Int = 18
    const val NgcKeyNotFoundOnServer: Int = 19
    const val UIRequired: Int = 20
    const val DeviceIdChanged: Int = 21
}

object MicrosoftAccountMultiFactorSessionApprovalStatus {
    const val Pending: Int = 0
    const val Approved: Int = 1
    const val Denied: Int = 2
}

object MicrosoftAccountMultiFactorSessionAuthenticationStatus {
    const val Authenticated: Int = 0
    const val Unauthenticated: Int = 1
}

private fun abiIMicrosoftAccountMultiFactorSessionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMicrosoftAccountMultiFactorSessionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMicrosoftAccountMultiFactorSessionInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMicrosoftAccountMultiFactorSessionInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMicrosoftAccountMultiFactorSessionInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMicrosoftAccountMultiFactorSessionInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMicrosoftAccountMultiFactorSessionInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MicrosoftAccountMultiFactorSessionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val userAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMicrosoftAccountMultiFactorSessionInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sessionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMicrosoftAccountMultiFactorSessionInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displaySessionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMicrosoftAccountMultiFactorSessionInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val approvalStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMicrosoftAccountMultiFactorSessionInfo_9(ptr, out.ptr))
        out.value
    }
    val authenticationType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMicrosoftAccountMultiFactorSessionInfo_10(ptr, out.ptr))
        out.value
    }
    val requestTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMicrosoftAccountMultiFactorSessionInfo_11(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val expirationTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMicrosoftAccountMultiFactorSessionInfo_12(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f7eabb4u, 0xa278u, 0x4635u, 0xb765b494eb260af4uL)
    }
}

private fun abiIMicrosoftAccountMultiFactorUnregisteredAccountsAndSessionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16997(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16998(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIMicrosoftAccountMultiFactorUnregisteredAccountsAndSessionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMicrosoftAccountMultiFactorUnregisteredAccountsAndSessionInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MicrosoftAccountMultiFactorUnregisteredAccountsAndSessionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val sessions: windows.security.authentication.identity.core.IVectorView_MicrosoftAccountMultiFactorSessionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMicrosoftAccountMultiFactorUnregisteredAccountsAndSessionInfo_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.identity.core.IVectorView_MicrosoftAccountMultiFactorSessionInfo(it) }
    }
    val unregisteredAccounts: windows.security.authentication.identity.core.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMicrosoftAccountMultiFactorUnregisteredAccountsAndSessionInfo_7(ptr, out.ptr))
        out.value?.let { windows.security.authentication.identity.core.IVectorView_String(it) }
    }
    val serviceResponse: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMicrosoftAccountMultiFactorUnregisteredAccountsAndSessionInfo_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa7ec5fbu, 0xda3fu, 0x4088u, 0xa20d5618afadb2e5uL)
    }
}

