@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.web

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IAsyncOperation_IInputStream: CValue<GUID> get() = guidOf(0xa8fe0732u, 0x556du, 0x5841u, 0xb7eeb3450fb52666uL)

private fun abiIUriToStreamResolver_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IUriToStreamResolver(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun uriToStreamAsync(uri: windows.foundation.Uri?): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUriToStreamResolver_6(ptr, uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd0bd0125u, 0x9049u, 0x57a3u, 0xbd66e2525d98c814uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IInputStream(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0aba86au, 0x9aebu, 0x4d3au, 0x9590003e3ca7e290uL)
    }
}

private fun abiIWebErrorStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class WebError(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getStatus(hresult: Int): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIWebErrorStatics_6(factory("Windows.Web.WebError", guidOf(0xfe616766u, 0xbf27u, 0x4064u, 0x87b76563bb11ce2euL)), hresult, out.ptr))
            out.value
        }
    
    }
}

object WebErrorStatus {
    const val Unknown: Int = 0
    const val CertificateCommonNameIsIncorrect: Int = 1
    const val CertificateExpired: Int = 2
    const val CertificateContainsErrors: Int = 3
    const val CertificateRevoked: Int = 4
    const val CertificateIsInvalid: Int = 5
    const val ServerUnreachable: Int = 6
    const val Timeout: Int = 7
    const val ErrorHttpInvalidServerResponse: Int = 8
    const val ConnectionAborted: Int = 9
    const val ConnectionReset: Int = 10
    const val Disconnected: Int = 11
    const val HttpToHttpsOnRedirection: Int = 12
    const val HttpsToHttpOnRedirection: Int = 13
    const val CannotConnect: Int = 14
    const val HostNameNotResolved: Int = 15
    const val OperationCanceled: Int = 16
    const val RedirectFailed: Int = 17
    const val UnexpectedStatusCode: Int = 18
    const val UnexpectedRedirection: Int = 19
    const val UnexpectedClientError: Int = 20
    const val UnexpectedServerError: Int = 21
    const val InsufficientRangeSupport: Int = 22
    const val MissingContentLengthSupport: Int = 23
    const val MultipleChoices: Int = 300
    const val MovedPermanently: Int = 301
    const val Found: Int = 302
    const val SeeOther: Int = 303
    const val NotModified: Int = 304
    const val UseProxy: Int = 305
    const val TemporaryRedirect: Int = 307
    const val BadRequest: Int = 400
    const val Unauthorized: Int = 401
    const val PaymentRequired: Int = 402
    const val Forbidden: Int = 403
    const val NotFound: Int = 404
    const val MethodNotAllowed: Int = 405
    const val NotAcceptable: Int = 406
    const val ProxyAuthenticationRequired: Int = 407
    const val RequestTimeout: Int = 408
    const val Conflict: Int = 409
    const val Gone: Int = 410
    const val LengthRequired: Int = 411
    const val PreconditionFailed: Int = 412
    const val RequestEntityTooLarge: Int = 413
    const val RequestUriTooLong: Int = 414
    const val UnsupportedMediaType: Int = 415
    const val RequestedRangeNotSatisfiable: Int = 416
    const val ExpectationFailed: Int = 417
    const val InternalServerError: Int = 500
    const val NotImplemented: Int = 501
    const val BadGateway: Int = 502
    const val ServiceUnavailable: Int = 503
    const val GatewayTimeout: Int = 504
    const val HttpVersionNotSupported: Int = 505
}

