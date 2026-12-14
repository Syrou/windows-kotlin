@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.authentication.web

import kotlinx.cinterop.*
import windows.runtime.*

object TokenBindingKeyType {
    const val Rsa2048: Int = 0
    const val EcdsaP256: Int = 1
    const val AnyExisting: Int = 2
}

val IID_IAsyncOperation_WebAuthenticationResult: CValue<GUID> get() = guidOf(0xb34952acu, 0x265eu, 0x5947u, 0x8735e9318f4301ffuL)

private fun abiIWebAuthenticationBrokerStatics_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIWebAuthenticationBrokerStatics_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWebAuthenticationBrokerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAuthenticationBrokerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAuthenticationBrokerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebAuthenticationBrokerStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIWebAuthenticationBrokerStatics2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebAuthenticationBrokerStatics2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

class WebAuthenticationBroker(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun authenticateAsync(options: UInt, requestUri: windows.foundation.Uri?, callbackUri: windows.foundation.Uri?): windows.security.authentication.web.WebAuthenticationResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationBrokerStatics_6(factory("Windows.Security.Authentication.Web.WebAuthenticationBroker", guidOf(0x2f149f1au, 0xe673u, 0x40b5u, 0xbc22201a6864a37buL)), options, requestUri?.ptr, callbackUri?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3c1ec44cu, 0xe942u, 0x54e5u, 0xbcd3e329c951f595uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.WebAuthenticationResult(it) }
                }
            }
        }
    
        suspend fun authenticateAsync(options: UInt, requestUri: windows.foundation.Uri?): windows.security.authentication.web.WebAuthenticationResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationBrokerStatics_7(factory("Windows.Security.Authentication.Web.WebAuthenticationBroker", guidOf(0x2f149f1au, 0xe673u, 0x40b5u, 0xbc22201a6864a37buL)), options, requestUri?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3c1ec44cu, 0xe942u, 0x54e5u, 0xbcd3e329c951f595uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.WebAuthenticationResult(it) }
                }
            }
        }
    
        fun getCurrentApplicationCallbackUri(): windows.foundation.Uri? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebAuthenticationBrokerStatics_8(factory("Windows.Security.Authentication.Web.WebAuthenticationBroker", guidOf(0x2f149f1au, 0xe673u, 0x40b5u, 0xbc22201a6864a37buL)), out.ptr))
            out.value?.let { windows.foundation.Uri(it) }
        }
    
        fun authenticateAndContinue(requestUri: windows.foundation.Uri?): Unit = memScoped {
            checkHresult(abiIWebAuthenticationBrokerStatics2_6(factory("Windows.Security.Authentication.Web.WebAuthenticationBroker", guidOf(0x73cdfb9eu, 0x14e7u, 0x41dau, 0xa971aaf4410b621euL)), requestUri?.ptr))
            Unit
        }
    
        fun authenticateAndContinue(requestUri: windows.foundation.Uri?, callbackUri: windows.foundation.Uri?): Unit = memScoped {
            checkHresult(abiIWebAuthenticationBrokerStatics2_7(factory("Windows.Security.Authentication.Web.WebAuthenticationBroker", guidOf(0x73cdfb9eu, 0x14e7u, 0x41dau, 0xa971aaf4410b621euL)), requestUri?.ptr, callbackUri?.ptr))
            Unit
        }
    
        fun authenticateAndContinue(requestUri: windows.foundation.Uri?, callbackUri: windows.foundation.Uri?, continuationData: windows.foundation.collections.ValueSet?, options: UInt): Unit = memScoped {
            checkHresult(abiIWebAuthenticationBrokerStatics2_8(factory("Windows.Security.Authentication.Web.WebAuthenticationBroker", guidOf(0x73cdfb9eu, 0x14e7u, 0x41dau, 0xa971aaf4410b621euL)), requestUri?.ptr, callbackUri?.ptr, continuationData?.ptr, options))
            Unit
        }
    
        suspend fun authenticateSilentlyAsync(requestUri: windows.foundation.Uri?): windows.security.authentication.web.WebAuthenticationResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationBrokerStatics2_9(factory("Windows.Security.Authentication.Web.WebAuthenticationBroker", guidOf(0x73cdfb9eu, 0x14e7u, 0x41dau, 0xa971aaf4410b621euL)), requestUri?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3c1ec44cu, 0xe942u, 0x54e5u, 0xbcd3e329c951f595uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.WebAuthenticationResult(it) }
                }
            }
        }
    
        suspend fun authenticateSilentlyAsync(requestUri: windows.foundation.Uri?, options: UInt): windows.security.authentication.web.WebAuthenticationResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationBrokerStatics2_10(factory("Windows.Security.Authentication.Web.WebAuthenticationBroker", guidOf(0x73cdfb9eu, 0x14e7u, 0x41dau, 0xa971aaf4410b621euL)), requestUri?.ptr, options, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3c1ec44cu, 0xe942u, 0x54e5u, 0xbcd3e329c951f595uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.WebAuthenticationResult(it) }
                }
            }
        }
    
    }
}

object WebAuthenticationOptions {
    const val None: Int = 0
    const val SilentMode: Int = 1
    const val UseTitle: Int = 2
    const val UseHttpPost: Int = 4
    const val UseCorporateNetwork: Int = 8
}

private fun abiIWebAuthenticationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAuthenticationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAuthenticationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebAuthenticationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val responseData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAuthenticationResult_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val responseStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAuthenticationResult_7(ptr, out.ptr))
        out.value
    }
    val responseErrorDetail: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWebAuthenticationResult_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64002b4bu, 0xede9u, 0x470au, 0xa5cd0323faf6e262uL)
    }
}

object WebAuthenticationStatus {
    const val Success: Int = 0
    const val UserCancel: Int = 1
    const val ErrorHttp: Int = 2
}

